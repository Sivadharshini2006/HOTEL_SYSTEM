package com.wipro.hrs.util;

public class RoomNotFoundException extends Exception {

    public RoomNotFoundException() {
    }

    public RoomNotFoundException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "RoomNotFoundException []";
    }

}
