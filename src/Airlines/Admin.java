package Airlines;

import java.util.*;
import java.time.*;

public class Admin {
    private Scanner scanner = new Scanner(System.in);
    private static final String[] Cities = {"Chennai","Delhi","Mumbai","Bengaluru","Hyderabad","Kolkata","Pune","Ahmedabad","Jaipur","Goa"};

    private boolean validCity(String city) {
        for(String c : Cities) {
            if(c.equalsIgnoreCase(city)) 
                return true;
        }
        return false;
    }

    public void addFlight(HashMap<Integer, Flight> flights) {
        try {
            int flightNo;
            while (true) {
                try {
                    System.out.print("Flight Number: ");
                    flightNo = Integer.parseInt(scanner.nextLine());
                    if (flights.containsKey(flightNo)) {
                        System.out.println("Flight already exists!");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid flight number! Enter a valid number.");
                }
            }

            String from, to;
            while (true) {
                System.out.print("From City: ");
                from = scanner.nextLine();
                if(validCity(from)) break;
                System.out.println("Invalid city!");
            }

            while (true) {
                System.out.print("To City: ");
                to = scanner.nextLine();
                if(validCity(to) && !to.equalsIgnoreCase(from)) break;
                System.out.println("Invalid or same as From city!");
            }

            LocalDate date;
            while (true) {
                try {
                    System.out.print("Date (YYYY-MM-DD): ");
                    date = LocalDate.parse(scanner.nextLine());
                    if (!date.isBefore(LocalDate.now())) break;
                    System.out.println("Invalid date! Cannot add past flights.");
                } catch (Exception e) {
                    System.out.println("Invalid date format! Use YYYY-MM-DD.");
                }
            }

            LocalTime dep;
            while (true) {
                try {
                    System.out.print("Departure Time (HH:MM): ");
                    dep = LocalTime.parse(scanner.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid time format! Use HH:MM.");
                }
            }

            LocalTime arr;
            while (true) {
                try {
                    System.out.print("Arrival Time (HH:MM): ");
                    arr = LocalTime.parse(scanner.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid time format! Use HH:MM.");
                }
            }

            int duration = (int) Duration.between(dep, arr).toMinutes();
            if(duration < 0) duration += 24*60;

            int eSeats, ePrice, bSeats, bPrice;

            while (true) {
                try {
                    System.out.print("Economy Seats: ");
                    eSeats = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number! Enter an integer.");
                }
            }

            while (true) {
                try {
                    System.out.print("Economy Price: "); 
                    ePrice = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number! Enter an integer.");
                }
            }

            while (true) {
                try {
                    System.out.print("Business Seats: ");
                    bSeats = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number! Enter an integer.");
                }
            }

            while (true) {
                try {
                    System.out.print("Business Price: ");
                    bPrice = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number! Enter an integer.");
                }
            }

            Flight flight = new Flight(flightNo, from, to, date, dep, arr, duration, eSeats, ePrice, bSeats, bPrice);
            flights.put(flightNo, flight);
            System.out.println("Flight added successfully!");
        } catch (Exception e) {
            System.out.println("Error while adding flight: " + e.getMessage());
        }
    }

    public void deleteFlight(HashMap<Integer, Flight> flights) {
        try {
            System.out.print("Enter Flight Number to delete: ");
            int num = Integer.parseInt(scanner.nextLine());
            if(flights.remove(num) != null) System.out.println("Flight deleted!");
            else System.out.println("Flight not found!");
        } catch (Exception e) {
            System.out.println("Invalid input or error occurred. Please try again.");
        }
    }

    public void viewFlights(HashMap<Integer, Flight> flights) {
        if(flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        for(Flight f : flights.values()) {
            System.out.println("--------------------");
            System.out.println(f);
        }
    }

    public void viewAllBookings(HashMap<String, User> users) {
        if (users.isEmpty()) {
            System.out.println("No users registered yet.");
            return;
        }
        System.out.println("\n===== All User Bookings =====");
        for (User u : users.values()) {
            System.out.println("\nUser: " + u.getName() + " (" + u.getUsername() + ")");
            u.printMyBookings();
        }
    }
}
