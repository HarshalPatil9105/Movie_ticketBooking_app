package com.popcorn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.popcorn.dto.BookingDTO;
import com.popcorn.entity.Booking;
import com.popcorn.entity.BookingStatus;
import com.popcorn.service.BookingService;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	@PostMapping("/createbooking")
	public ResponseEntity<Booking> createBooking(@RequestBody BookingDTO bookingDTO){
		
		return ResponseEntity.ok(bookingService.createBooking(bookingDTO));
	}
	
	@GetMapping("/getuserbookings/{id}")
	public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long id){
		return ResponseEntity.ok(bookingService.getUserBookings(id));
	}
	
	@GetMapping("/getshowbookings/{id}")
	public ResponseEntity<List<Booking>> getShowBookings(@PathVariable Long id){
		return ResponseEntity.ok(bookingService.getUserBookings(id));
	}
	
	@PutMapping("{id}/confirm")
	public ResponseEntity<Booking> confirmBooking(@PathVariable Long id){
		return ResponseEntity.ok(bookingService.confirmBooking(id));
	}
	
	@PutMapping("{id}/cancel")
	public ResponseEntity<Booking> cancelBooking(@PathVariable Long id){
		return ResponseEntity.ok(bookingService.cancelBooking(id));
	}
	
//	@GetMapping("/getbookingsbystatus/{bookingStatus}")
//	public ResponseEntity<List<Booking>> getBookingByStatus(@PathVariable BookingStatus bookingStatus){
//		
//		return ResponseEntity.ok(bookingStatus.getBookingByStatus(bookingStatus));
//	}
	
}
