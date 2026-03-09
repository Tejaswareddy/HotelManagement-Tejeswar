package com.capg.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capg.springboot.dao.RoomRepository;
import com.capg.springboot.entity.Room;
import com.capg.springboot.service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {

	@Autowired
	private RoomRepository roomRepository;

	public Room createRoom(Room room) {
		return roomRepository.save(room);
	}

	public List<Room> getAllRooms() {
		return roomRepository.findAll();
	}

	public Room getRoomById(int id) {
		return roomRepository.findById(id).orElse(null);
	}

	public Room updateRoom(int id, Room room) {

		Room existingRoom = roomRepository.findById(id).orElse(null);

		if(existingRoom != null) {
			existingRoom.setRoomNumber(room.getRoomNumber());
			existingRoom.setRoomType(room.getRoomType());
			existingRoom.setPrice(room.getPrice());
			existingRoom.setStatus(room.getStatus());

			return roomRepository.save(existingRoom);
		}

		return null;
	}

	public void deleteRoom(int id) {
		roomRepository.deleteById(id);
	}
}