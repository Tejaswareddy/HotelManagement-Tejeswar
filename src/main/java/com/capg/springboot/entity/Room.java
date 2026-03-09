package com.capg.springboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name="ROOM")
public class Room {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int roomId;

	private String roomNumber;
	private String roomType;
	private double price;
	private String status;

	public Room() {}

	public int getRoomId() {
		return roomId;
	}

	public void setRoomId(int roomId) {
		this.roomId = roomId;
	}

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getRoomType() {
		return roomType;
	}

	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}