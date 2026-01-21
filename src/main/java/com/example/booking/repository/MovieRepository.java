package com.example.booking.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.booking.model.MovieDetails;

@Repository
public interface MovieRepository extends CrudRepository<MovieDetails, Integer> {


}