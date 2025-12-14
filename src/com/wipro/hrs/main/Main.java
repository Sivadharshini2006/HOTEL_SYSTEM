
package com.wipro.hrs.main;


import com.wipro.hrs.entity.*;
import com.wipro.hrs.service.BookingService;
import com.wipro.hrs.util.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    @SuppressWarnings("resource")
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);

 ArrayList<User> users = new ArrayList<>();
 users.add(new User("U001", "Amit Patel", "9876543210"));
 users.add(new User("U002", "Priya Singh", "9123456780"));
 users.add(new User("U003", "Rahul Verma", "9801122334"));
 users.add(new User("U004", "Jenifer", "9004343434"));
 users.add(new User("U005", "Siva", "9870001112"));
 users.add(new User("U006", "Kumar", "9345678910"));

 ArrayList<Room> rooms = new ArrayList<>();
 rooms.add(new Room("R101", "Deluxe", 2500.0));
 rooms.add(new Room("R202", "Suite", 4500.0));
  rooms.add(new Room("R303", "Executive", 3500));
 ArrayList<Booking> bookings = new ArrayList<>();
 bookings.add(new Booking("B1", "U001", "R101", "2025-09-10", "2025-09-15", 12500));
 BookingService service = new BookingService(users, rooms, bookings);
 try {
 //Booking b1 = service.bookRoom("U002", "R101", "2025-09-10", "2025-09-12");
 //Booking b2=service.bookRoom("u006","R202","2025-09-14", "2025-09-18");
System.out.println("Enter the userId:");
 String userId=sc.nextLine();

 System.out.println("Enter the RoomId:");
 String roomid=sc.nextLine();

 System.out.println("Enter the Checkin:");
 String checkIn=sc.next();

 System.out.println("Enter the checkout:");
 String checkOut=sc.next();

Booking book=service.bookRoom(userId, roomid, checkIn, checkOut);


 System.out.println("Booking Successful! ID: " + book.getBookingId());
 System.out.println("\n--- User Bookings "+book.getUserId());
 service.printUserBookings(book.getUserId());
 System.out.println("\nCancelling booking...");
 service.cancelBooking(book.getBookingId());
 System.out.println("Booking Cancelled!");
 } catch (InvalidUserException | RoomUnavailableException |
 RoomNotFoundException | BookingNotFoundException |
 BookingOperationException ex) {
 System.out.println(ex);
 }
 catch (Exception ex) {
 System.out.println("Unexpected Error: " + ex);
 }

 }
}
