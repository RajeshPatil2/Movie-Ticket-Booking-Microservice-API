package com.example.booking.serviceImp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.booking.model.MovieDetails;
import com.example.booking.repository.MovieRepository;
import com.example.booking.serviceI.MovieInterfaces;

@Service
public class MovieServiceImpl  implements MovieInterfaces {

	@Autowired
	MovieRepository mr;

	@Override
	public void saveMovieData(MovieDetails md) {
		mr.save(md);
	}

	@Override
	public Iterable<MovieDetails> getAllMovies() {
		Iterable<MovieDetails> all = mr.findAll();
		for (MovieDetails movie : all) {
			System.out.println(movie.getMovieId());
		}
		return all;
	}

	@Override
	public MovieDetails getMovieById(int movieId) {
		Optional<MovieDetails> byId = mr.findById(movieId);
		return byId.orElse(null);
	}

	@Override
	public void updateMovie(int movieId, MovieDetails md) {
		Optional<MovieDetails> existingMovie = mr.findById(movieId);
		if (existingMovie.isPresent()) {
			MovieDetails movieToUpdate = existingMovie.get();
			
			movieToUpdate.setMovieTitle(md.getMovieTitle());
			movieToUpdate.setDirectorName(md.getDirectorName());
			movieToUpdate.setLeadActorName(md.getLeadActorName());
			movieToUpdate.setTicketPrice(md.getTicketPrice());
			// Set other fields as needed
			mr.save(movieToUpdate);
		} else {
			throw new RuntimeException("Movie not found with id: " + movieId);
		}
	}

	@Override
	public void deleteMovie(int movieId) {
		if (mr.existsById(movieId)) {
			mr.deleteById(movieId);
		} else {
			throw new RuntimeException("Movie not found with id: " + movieId);
		}
	}
}
