package com.wipro.hrs.util;

public class BookingOperationException extends Exception {

    public BookingOperationException() {
    }

    public BookingOperationException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "BookingOperationException []";
    }

}
