package com.wipro.hrs.service;

import com.wipro.hrs.entity.Booking;
import com.wipro.hrs.entity.Room;
import com.wipro.hrs.entity.User;
import com.wipro.hrs.util.BookingNotFoundException;
import com.wipro.hrs.util.InvalidUserException;
import com.wipro.hrs.util.RoomNotFoundException;
import com.wipro.hrs.util.RoomUnavailableException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class BookingService {

    private final ArrayList<User> users;
    private final ArrayList<Room> rooms;
    private final ArrayList<Booking> bookings;
    public BookingService(ArrayList<User> users, ArrayList<Room> rooms, ArrayList<Booking> bookings) {
        this.users = users;
        this.rooms = rooms;
        this.bookings = bookings;
    }
    public boolean validateUser(String userId) 
    throws InvalidUserException {
        for (User u : users) {
            if (u.getUserId().equals(userId)) {
                return true;
            }
        }
        throw new InvalidUserException("User ID not found:" + userId);
    }
    public Room findRoom(String roomId) throws RoomNotFoundException {
        for (Room r : rooms) {
            if (r.getRoomId().equals(roomId)) {
                return r;
            }
        }
        throw new RoomNotFoundException("Room not found:" + roomId);
    }
    public boolean checkRoomAvailability(String roomId, String checkIn, String checkOut)
            throws RoomUnavailableException {
        for (Booking b : bookings) {
            if (b.getRoomId().equals(roomId)) {
                if (!(checkOut.compareTo(b.getCheckInDate()) <= 0 ||
                      checkIn.compareTo(b.getCheckOutDate()) >= 0)) {
                    throw new RoomUnavailableException(
                        "Room is unavailable" + roomId  + checkIn + checkOut);
                }
            }
        }
        return true;
    }
    public Booking bookRoom(String userId, String roomId, String checkIn, String checkOut) throws Exception {

       
        validateUser(userId);

        Room room = findRoom(roomId);

        checkRoomAvailability(roomId, checkIn, checkOut);

        double fare = calculateFare(room, checkIn, checkOut);

      
        String bookingId = "B" + (bookings.size() + 1);

       
        Booking b = new Booking(bookingId, userId, roomId, checkIn, checkOut, fare);

        bookings.add(b);

        return b;
    } 
    public double calculateFare(Room room, String checkIn, String checkOut) {

        LocalDate in = LocalDate.parse(checkIn);
    LocalDate out = LocalDate.parse(checkOut);

    long nights = ChronoUnit.DAYS.between(in, out);

    return nights * room.getPricePerNight();
    }
    public void cancelBooking(String bookingId) throws BookingNotFoundException {

        for (Booking b : bookings) {
            if (b.getBookingId().equals(bookingId)) {
                bookings.remove(b);
                return;
            }
        }

        throw new BookingNotFoundException("Booking not found: " + bookingId);
    }  
    public void printUserBookings(String userId) {

        System.out.println("Booking History for User: " + userId );

        for (Booking b : bookings) {
            if (b.getUserId().equals(userId)) {
                System.out.println(
                    "Booking ID: " + b.getBookingId() );
                   
                    System.out.println(" Room: " + b.getRoomId() );
                    System.out.println(" From: " + b.getCheckInDate());
                    System.out.println(" To: " + b.getCheckOutDate());
                    System.out.println(" Fare: " + b.getTotalFare());
                
            }
        }
    }
}
