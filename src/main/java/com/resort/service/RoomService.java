package com.resort.service;

import com.resort.model.Room;

import java.util.List;

public interface RoomService {

    Room saveRoom(Room room);

    List<Room> getAllRooms();

    Room getRoomById(int id);

    void deleteRoom(int id);
}
