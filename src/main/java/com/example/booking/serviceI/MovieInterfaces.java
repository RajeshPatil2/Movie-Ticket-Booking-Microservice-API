package com.example.booking.serviceI;

import com.example.booking.model.MovieDetails;

public interface MovieInterfaces {

	void saveMovieData(MovieDetails md);

	Iterable<MovieDetails> getAllMovies();

	MovieDetails getMovieById(int movieId);

	void updateMovie(int movieId, MovieDetails md);

	void deleteMovie(int movieId);
}
