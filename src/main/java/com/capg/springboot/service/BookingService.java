package com.capg.springboot.service;

import java.util.List;

import com.capg.springboot.entity.Booking;

public interface BookingService {

	Booking createBooking(Booking booking);

	List<Booking> getAllBookings();

	Booking getBookingById(int id);

	Booking updateBooking(int id, Booking booking);

	void deleteBooking(int id);
}