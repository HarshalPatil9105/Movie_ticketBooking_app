package com.popcorn.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.popcorn.dto.MovieDTO;
import com.popcorn.entity.Movie;
import com.popcorn.repository.MovieRepository;

@Service
public class MovieService {

	@Autowired
	private MovieRepository movieRepository;
	
	public Movie addMovie(MovieDTO movieDTO) {
		
		Movie movie = new Movie();
		movie.setName(movieDTO.getName());
		movie.setDescription(movieDTO.getDescription());
		movie.setGenre(movieDTO.getGenre());
		movie.setReleaseDate(movieDTO.getReleaseDate());
		movie.setDuration(movieDTO.getDuration());
		movie.setLanguage(movieDTO.getLanguage());
		
		return movieRepository.save(movie);
	}
	
	public List<Movie> getAllMovies(){
		return movieRepository.findAll();
	}
	
	public List<Movie> getMoviesByGenre(String genre){
		Optional<List<Movie>> listofMovieBox =  movieRepository.findByGenre(genre);
		
		if(listofMovieBox.isPresent()) {
			return listofMovieBox.get();
		}else throw new RuntimeException("No movies found for genre" + genre);
	}
	
	public List<Movie> getMoviesByLanguage(String language){
		Optional<List<Movie>> listofMovieBox =  movieRepository.findByLanguage(language);
		
		if(listofMovieBox.isPresent()) {
			return listofMovieBox.get();
		}else throw new RuntimeException("No movies found of language" + language);
	}
	
	public Movie getMovieByTitle(String title) {
		
		Optional<Movie> movieBox =  movieRepository.findbyName(title);
	
		if(movieBox.isPresent()) {
			return movieBox.get();
		}else throw new RuntimeException("No Movie found for the title"+ title);
	}
	
	public Movie updateMovie(Long id, MovieDTO movieDTO){
		
		Movie movie = movieRepository.findById(id)
				.orElseThrow(() ->new  RuntimeException("No Movie Found for the id"+ id));
		movie.setName(movieDTO.getName());
		movie.setDescription(movieDTO.getDescription());
		movie.setGenre(movieDTO.getGenre());
		movie.setReleaseDate(movieDTO.getReleaseDate());
		movie.setDuration(movieDTO.getDuration());
		movie.setLanguage(movieDTO.getLanguage());
		
		return movieRepository.save(movie);
	}
	
	public void deleteMovie(Long id) {
		movieRepository.deleteById(id);
	}
}


