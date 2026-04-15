/**
 * UseCase5BookingQueue.java
 *
 * Demonstrates booking request intake using a Queue
 * for the Book My Stay Hotel Booking Application.
 * Requests are stored in arrival order without inventory mutation.
 *
 * @author Thamaraikannan G
 * @version 5.1
 */

import java.util.LinkedList;
import java.util.Queue;

/**
 * Reservation represents a guest’s intent to book a room.
 */
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println("Guest: " + guestName + " | Room Type: " + roomType);
    }
}

/**
 * BookingRequestQueue manages incoming booking requests in FIFO order.
 */
class BookingRequestQueue {
    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    // Add a new booking request
    public void addRequest(Reservation reservation) {
        requestQueue.add(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // Display all queued requests
    public void displayQueue() {
        System.out.println("\n=== Current Booking Requests (FIFO) ===");
        for (Reservation r : requestQueue) {
            r.displayReservation();
        }
    }
}

public class UseCase5BookingQueue {
    public static void main(String[] args) {
        System.out.println("Welcome to Book My Stay!");
        System.out.println("Hotel Booking System v5.1\n");

        // Initialize booking request queue
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Simulate guest requests
        bookingQueue.addRequest(new Reservation("Alice", "Single Room"));
        bookingQueue.addRequest(new Reservation("Bob", "Double Room"));
        bookingQueue.addRequest(new Reservation("Charlie", "Suite Room"));

        // Display queued requests
        bookingQueue.displayQueue();

        System.out.println("\nApplication terminated.");
    }
}