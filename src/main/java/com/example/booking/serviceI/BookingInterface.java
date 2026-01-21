package com.example.booking.serviceI;

import com.example.booking.model.BookingDetails;

public interface BookingInterface {

	void saveData(BookingDetails cd);

	Iterable<BookingDetails> getAllBooking();

	BookingDetails getBookingById(int bookingId);

	void updateBooking(int bookingId, BookingDetails bd);

	void deleteBooking(int bookingId);

}
