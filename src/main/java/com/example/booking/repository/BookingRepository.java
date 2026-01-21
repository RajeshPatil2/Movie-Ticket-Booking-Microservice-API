package com.example.booking.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.booking.model.BookingDetails;

@Repository
public interface BookingRepository extends CrudRepository<BookingDetails, Integer>{

}
