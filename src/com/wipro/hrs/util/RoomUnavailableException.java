package com.wipro.hrs.util;

public class RoomUnavailableException extends Exception {

    public RoomUnavailableException() {
    }

    public RoomUnavailableException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "RoomUnavailableException []";
    }

}
