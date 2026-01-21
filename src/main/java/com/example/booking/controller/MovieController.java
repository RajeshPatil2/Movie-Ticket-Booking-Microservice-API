package com.example.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.booking.model.MovieDetails;
import com.example.booking.serviceI.MovieInterfaces;

@RestController
public class MovieController {

	@Autowired
	MovieInterfaces mi;

	@PostMapping("/postMovie")
	public String postMovieDetails(@RequestBody MovieDetails md) {
		mi.saveMovieData(md);
		return "Inserted Data [Movie Details] Successfully..!!";
	}

	@GetMapping("/getMovies")
	public Iterable<MovieDetails> getMovieDetails() {
		return mi.getAllMovies();
	}

	@GetMapping("/getMovie/{movieId}")
	public MovieDetails getMovieDetails(@PathVariable int movieId) {
		return mi.getMovieById(movieId);
	}

	@PutMapping("/updateMovie/{movieId}")
	public String updateMovieDetails(@PathVariable int movieId, @RequestBody MovieDetails md) {
		mi.updateMovie(movieId, md);
		return "Updated Data [Movie Details] Successfully..!!";
	}

	@DeleteMapping("/deleteMovie/{movieId}")
	public String deleteMovieDetails(@PathVariable int movieId) {
		mi.deleteMovie(movieId);
		return "Deleted Data [Movie Details] Successfully..!!";
	}
}
