package Airlines;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Booking {
    private String ticketId;
    private int flightNo;
    private String classType;
    private List<Passenger> passengers;
    private String bookingTime;

    public Booking(String ticketId, int flightNo, String classType, List<Passenger> passengers) {
        this.ticketId = ticketId;
        this.flightNo = flightNo;
        this.classType = classType;
        this.passengers = passengers;
        this.bookingTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getTicketId() {
    	return ticketId;
    	}
    
    public int getFlightNo() {
    	return flightNo; 
    	}
    
    public String getClassType() { 
    	return classType;
    	}
    
    public List<Passenger> getPassengers() {
    	return passengers; 
    	}
    
    public String getBookingTime() {
    	return bookingTime;
    	}

    @Override
    public String toString() {
        String result = "Ticket ID: " + ticketId +
                        " | Flight: " + flightNo +
                        " | Class: " + classType + "\n";
        for (Passenger p : passengers) {
            result += p + "\n";
        }
        return result;
    }
}
