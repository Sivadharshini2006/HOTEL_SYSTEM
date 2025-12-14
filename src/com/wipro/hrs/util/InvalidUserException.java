package com.wipro.hrs.util;

public class InvalidUserException extends Exception{

    public InvalidUserException() {
    }

    public InvalidUserException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "InvalidUserException []";
    }

}
