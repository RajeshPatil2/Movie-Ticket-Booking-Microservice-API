package com.example.booking.serviceImp;

import org.springframework.stereotype.Service;

import com.example.booking.model.BookingDetails;
import com.example.booking.serviceI.BookingInterface;

@Service
public class BookingImp implements BookingInterface {

	@Override
	public void saveData(BookingDetails cd) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Iterable<BookingDetails> getAllBooking() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BookingDetails getBookingById(int bookingId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateBooking(int bookingId, BookingDetails bd) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteBooking(int bookingId) {
		// TODO Auto-generated method stub
		
	}

 
}
