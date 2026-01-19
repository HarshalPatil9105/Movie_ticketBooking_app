package com.popcorn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.popcorn.entity.Show;

public interface ShowRepository extends JpaRepository<Show, Long> {

	Optional<List<Show>> findByMovieId(long movieid);
	Optional<List<Show>> findByTheaterId(Long theaterid);
}
