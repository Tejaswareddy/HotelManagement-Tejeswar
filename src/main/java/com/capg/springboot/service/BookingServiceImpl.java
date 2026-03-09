package com.capg.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capg.springboot.dao.BookingRepository;
import com.capg.springboot.entity.Booking;
import com.capg.springboot.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

	@Autowired
	private BookingRepository bookingRepository;

	public Booking createBooking(Booking booking) {
		return bookingRepository.save(booking);
	}

	public List<Booking> getAllBookings() {
		return bookingRepository.findAll();
	}

	public Booking getBookingById(int id) {
		return bookingRepository.findById(id).orElse(null);
	}

	public Booking updateBooking(int id, Booking booking) {

		Booking existingBooking = bookingRepository.findById(id).orElse(null);

		if(existingBooking != null) {
			existingBooking.setCustomerName(booking.getCustomerName());
			existingBooking.setCustomerPhone(booking.getCustomerPhone());
			existingBooking.setCheckInDate(booking.getCheckInDate());
			existingBooking.setCheckOutDate(booking.getCheckOutDate());
			existingBooking.setRoomId(booking.getRoomId());

			return bookingRepository.save(existingBooking);
		}

		return null;
	}

	public void deleteBooking(int id) {
		bookingRepository.deleteById(id);
	}
}