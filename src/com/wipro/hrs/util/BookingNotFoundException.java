package com.wipro.hrs.util;

public class BookingNotFoundException extends Exception {

    public BookingNotFoundException() {
    }

    public BookingNotFoundException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "BookingNotFoundException []";
    }

}
