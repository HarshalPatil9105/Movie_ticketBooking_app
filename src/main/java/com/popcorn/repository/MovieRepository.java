package com.popcorn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.popcorn.entity.Movie;
 
public interface MovieRepository extends JpaRepository<Movie, Long>{

	 Optional<List<Movie>> findByGenre(String genre);
	 Optional<List<Movie>> findByLanguage(String language);
	 Optional<Movie> findbyName(String title);
}
