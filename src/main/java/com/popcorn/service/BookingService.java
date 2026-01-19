package com.popcorn.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;

import com.popcorn.dto.BookingDTO;
import com.popcorn.entity.Booking;
import com.popcorn.entity.BookingStatus;
import com.popcorn.entity.Show;
import com.popcorn.entity.User;
import com.popcorn.repository.BookingRepository;
import com.popcorn.repository.ShowRepository;
import com.popcorn.repository.UserRepository;

public class BookingService {
	
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private ShowRepository showRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public Booking createBooking(BookingDTO bookingDTO) {
		Show show = showRepository.findById(bookingDTO.getShowId()).
				orElseThrow(() -> new RuntimeException("show not found"));
		
		if (!isSeatAvailable(show.getId(), bookingDTO.getNumberOfSeats())) {
			
			throw new RuntimeException("Not enough seats are available");
		}
		if(bookingDTO.getSeatNumbers().size() != bookingDTO.getNumberOfSeats()) {
			throw new RuntimeException("seat Numbers and Number of Seats must be equal");
		}
		validateDuplicateSeats(show.getId(), bookingDTO.getSeatNumbers());

		User user = userRepository.findById(bookingDTO.getUserId())
				.orElseThrow(() ->new RuntimeException("User not found"));
		
		Booking booking = new Booking();
		booking.setUser(user);
		booking.setShow(show);
		booking.setNumberOfSeats(bookingDTO.getNumberOfSeats());
		booking.setSeatNumbers(bookingDTO.getSeatNumbers());
		booking.setPrice(calculateTotalAmount(show.getPrice(), bookingDTO.getNumberOfSeats()));
		booking.setBookingTime(LocalDateTime.now());
		booking.setBookingStatus(BookingStatus.PENDING);
		
		return bookingRepository.save(booking);
	}
	
	public List<Booking> getUserBookings(Long userid){
		return bookingRepository.findByUserId(userid);
	}
	
	public List<Booking> getShowBookings(Long showid){
		return bookingRepository.findByShowId(showid);
	}
	
	public Booking confirmBooking(Long bookingid) {
		Booking booking = bookingRepository.findById(bookingid)
				.orElseThrow(() -> new RuntimeException("booking not found"));
		
		if(booking.getBookingStatus() != BookingStatus.PENDING) {
			throw new RuntimeException("booking is not in pending state");
		}
		booking.setBookingStatus(BookingStatus.CONFIRMED);
		return bookingRepository.save(booking);
	}
	
	public Booking cancelBooking(Long bookingId) {
		Booking booking = bookingRepository.findById(bookingId)
				.orElseThrow(()-> new RuntimeException("Booking not found"));
		
		validateCancellation(booking);
		
		booking.setBookingStatus(BookingStatus.CANCELLED);
		return bookingRepository.save(booking);
	}
	
	public void validateCancellation(Booking booking) {
		LocalDateTime showTime = booking.getShow().getShowTime();
		LocalDateTime deadlineTime = showTime.minusHours(2);
		
		if(LocalDateTime.now().isAfter(deadlineTime)) {
			throw new RuntimeException("Cannot cancel the booking");
		}
		if(booking.getBookingStatus() == BookingStatus.CANCELLED) {
			throw new RuntimeException("Booking Already been cancelled");
		}
	}
	
	public boolean isSeatAvailable(Long showid, Integer numberOfSeats) {
		Show show = showRepository.findById(showid).
				orElseThrow(() -> new RuntimeException("show not found"));
		int bookedSeats = show.getBookings().stream()
				.filter(booking -> booking.getBookingStatus() != BookingStatus.CANCELLED)
				.mapToInt(Booking :: getNumberOfSeats).sum();
		return (show.getTheater().getTheaterCapacity() - bookedSeats) >= numberOfSeats;
	}
	
	public void validateDuplicateSeats(Long showId, List<String> seatNumbers) {
		Show show = showRepository.findById(showId).
				orElseThrow(() -> new RuntimeException("show not found"));
		
		Set<String> occupiedSeats = show.getBookings().stream()
			    .filter(b -> b.getBookingStatus() != BookingStatus.CANCELLED)
			    .flatMap(b -> b.getSeatNumbers().stream())
			    .collect(Collectors.toSet());
		
		List<String> duplicateSeat = seatNumbers.stream()
				.filter(occupiedSeats::contains)
				.collect(Collectors.toList());
		
		if(!duplicateSeat.isEmpty()) {
			throw new RuntimeException("Seats are allrady booked");
		}
	}
	
	public Double calculateTotalAmount(Double price, Integer numberOfSeats) {
		return price * numberOfSeats;
	}
}
