package Airlines;

import java.util.*;

public class User {
    private String email;
    private String name;
    private String username;
    private String password;
    private String contactNumber;
    private List<Booking> bookings = new ArrayList<>();

    public User(String email, String name, String username, String password, String contactNumber) {
        this.email = email;
        this.name = name;
        this.username = username;
        this.password = password;
        this.contactNumber = contactNumber;
    }

    public String getEmail() { 
    	return email; 
    	}
    
    public String getName() {
    	return name;
    	}
    
    public String getUsername() { 
    	return username;
    	}
    
    public String getPassword() { 
    	return password; 
    	}
    
    public String getContactNumber() { 
    	return contactNumber; 
    	}

    public void addBooking(Booking booking) {
        bookings.add(booking);
        System.out.println("Booking confirmed. Ticket ID: " + booking.getTicketId());
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void printMyBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }
        System.out.println("\n===== Bookings =====");
        for (Booking b : bookings) {
            System.out.println(b); 
        }
    }

    @Override
    public String toString() {
        return "Name: " + name + "\nEmail: " + email + "\nUsername: " + username + "\nContact: " + contactNumber;
    }
}
