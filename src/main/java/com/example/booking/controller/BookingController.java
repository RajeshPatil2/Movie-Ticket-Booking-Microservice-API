package com.example.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.booking.model.BookingDetails;
import com.example.booking.serviceI.BookingInterface;

@RestController
public class BookingController {

	@Autowired
	BookingInterface bi;

	@PostMapping("/postBooking")
	public String postTicketBooking(@RequestBody BookingDetails bd) {
		bi.saveData(bd);
		return "Inserted Data [Movie Ticket Book] Successfully..!!";
	}

	@GetMapping("/getBookings")
	public Iterable<BookingDetails> getTicketBookings() {
		return bi.getAllBooking();
	}

	@GetMapping("/getBookings/{bookingId}")
	public BookingDetails getTicketBooking(@PathVariable int bookingId) {
		return bi.getBookingById(bookingId);
	}

	@PutMapping("/updateBooking/{bookingId}")
	public String updateTicketBooking(@PathVariable int bookingId, @RequestBody BookingDetails bd) {
		bi.updateBooking(bookingId, bd);
		return "Updated Data [Movie Ticket Book] Successfully..!!";
	}

	@DeleteMapping("/deleteBooking/{bookingId}")
	public String deleteTicketBooking(@PathVariable int bookingId) {
		bi.deleteBooking(bookingId);
		return "Deleted Data [Movie Ticket Book] Successfully..!!";
	}
}
