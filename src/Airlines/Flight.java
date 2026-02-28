package Airlines;

import java.time.LocalDate;
import java.time.LocalTime;

public class Flight {
    private int flightNumber;
    private String fromCity;
    private String toCity;
    private LocalDate flightDate;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private int durationMinutes;
    private int economySeats;
    private int economyPrice;
    private int businessSeats;
    private int businessPrice;

    public Flight(int flightNumber, String fromCity, String toCity, LocalDate flightDate,
                  LocalTime departureTime, LocalTime arrivalTime, int durationMinutes,
                  int economySeats, int economyPrice, int businessSeats, int businessPrice) {
        this.flightNumber = flightNumber;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.flightDate = flightDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.durationMinutes = durationMinutes;
        this.economySeats = economySeats;
        this.economyPrice = economyPrice;
        this.businessSeats = businessSeats;
        this.businessPrice = businessPrice;
    }

    public int getFlightNumber() {
    	return flightNumber; 
    	}
    
    public String getFromCity() { 
    	return fromCity;
    	}
    
    public String getToCity() {
    	return toCity;
    	}
    
    public LocalDate getFlightDate() {
    	return flightDate;
    	}
    
    public LocalTime getDepartureTime() {
    	return departureTime;
    	}
    
    public LocalTime getArrivalTime() {
    	return arrivalTime;
    	}
    
    public int getDurationMinutes() {
    	return durationMinutes; 
    	}
    
    public int getEconomySeats() {
    	return economySeats;
    	}
    
    public int getEconomyPrice() {
    	return economyPrice;
    	}
    
    public int getBusinessSeats() {
    	return businessSeats; 
    	}
    
    public int getBusinessPrice() {
    	return businessPrice;
    	}
    

    public void setEconomySeats(int seats) { 
    	this.economySeats = seats;
    	}
    
    public void setBusinessSeats(int seats) {
    	this.businessSeats = seats;
    	}
    

    @Override
    public String toString() {
        return "\nFlight No: " + flightNumber +
               "\nFrom: " + fromCity +
               "\nTo: " + toCity +
               "\nDate: " + flightDate +
               "\nDeparture: " + departureTime +
               "\nArrival: " + arrivalTime +
               "\nDuration: " + durationMinutes + " mins" +
               "\nEconomy Seats: " + economySeats + " | Price: " + economyPrice +
               "\nBusiness Seats: " + businessSeats + " | Price: " + businessPrice;
    }
}
