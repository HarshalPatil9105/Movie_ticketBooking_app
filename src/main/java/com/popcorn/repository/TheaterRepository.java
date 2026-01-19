package com.popcorn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.popcorn.entity.Theater;
import java.util.List;


public interface TheaterRepository extends JpaRepository<Theater, Long>{

	Optional<List<Theater>> findByLocation(String location);
}
