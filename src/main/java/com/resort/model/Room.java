package com.resort.model;

public class Room {

    private int id;
    private String roomName;
    private double price;
    private String description;

    public Room() {
    }

    public Room(int id, String roomName, double price, String description) {
        this.id = id;
        this.roomName = roomName;
        this.price = price;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Room [roomName=" + roomName + ", price=" + price + "]";
    }
}
