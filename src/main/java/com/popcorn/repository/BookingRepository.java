package com.popcorn.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.popcorn.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long>{

	List<Booking> findByUserId(Long userId);
	List<Booking> findByShowId(Long userId);
	
	
	
}
