package Airlines;

import java.util.*;
import java.time.*;
import java.util.UUID;

public class Airlines {
    private HashMap<Integer, Flight> flights = new HashMap<>();
    private HashMap<String, User> users = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);
    private Admin admin = new Admin();
    private User currentUser;

    public static void main(String[] args) {
        Airlines Air = new Airlines();
        Air.start();
    }

    private void start() {
        while (true) {
            System.out.println("\n===== Airline System =====");
            System.out.println("1. Admin Login\n2. User Register\n3. User Login\n4. Exit");
            System.out.print("Option: ");
            
            try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 :
                	adminLogin();
                	break;
                case 2 :
                	registerUser();
                	break;
                case 3 :
                	loginUser();
                	break;
                case 4 : {
                    System.out.println("Exiting...");
                    return;
                }
                default : System.out.println("Invalid choice!");
            }
         }
            catch(NumberFormatException e) {
               System.out.println("Invalid input! Please enter a number.");
           }
        }
    }

    private void adminLogin() {
        System.out.print("Username: ");
        String un = scanner.nextLine();
        System.out.print("Password: ");
        String pw = scanner.nextLine();
        if (un.equals("admin") && pw.equals("admin123")) {
        	adminMenu();
        }
        else {
        	System.out.println("Invalid Admin login!");
        }
    }

    private void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu\n1.Add Flight\n2.View Flights\n3.Delete Flight\n4.View User Bookings\n5.Back");
            System.out.print("Option: ");
            try {
            int ch = Integer.parseInt(scanner.nextLine());
            switch (ch) {
                case 1 :
                	admin.addFlight(flights);
                	break;
                case 2 :
                	admin.viewFlights(flights);
                	break;
                case 3 :
                	admin.deleteFlight(flights);
                	break;
                case 4 : 
                	admin.viewAllBookings(users);
                	break;
                case 5 : {
                    return;
                }
                default : System.out.println("Invalid choice!");
            }
         }
            catch(NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }
    
    private void registerUser() {
    	try {
        String email;
        while (true) {
            System.out.print("Email: ");
            email = scanner.nextLine();
            if (!email.toLowerCase().endsWith("@gmail.com")) {
                System.out.println("Invalid email format! Please use a valid Gmail address.");
                continue;
            }

            boolean emailTaken = false;
            for (User u : users.values()) {
                if (u.getEmail().equalsIgnoreCase(email)) {
                    System.out.println("This email is already registered, try another Gmail.");
                    emailTaken = true;
                    break;
                }
            }
            if (!emailTaken) {
            	break;
            }
        }
        System.out.print("Name: ");
        String name = scanner.nextLine();

        String uname;
        while (true) {
            System.out.print("Username: ");
            uname = scanner.nextLine();
            boolean taken = false;
            for (User u : users.values()) {
                if (u.getUsername().equalsIgnoreCase(uname)) {
                    System.out.println("This username is already taken, try another.");
                    taken = true;
                    break;
                }
            }
            if (!taken) {
            	break;
            }
        }

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        String contact;
        while (true) {
            System.out.print("Contact (10 digits): ");
            contact = scanner.nextLine().trim();

            if (!contact.matches("\\d{10}")) {
                System.out.println("Invalid contact! Must be exactly 10 digits.");
                continue;
            }
            boolean duplicate = false;
            for (User u : users.values()) {
                if (u.getContactNumber().equals(contact)) {
                    System.out.println("This contact is already registered, try another.");
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
            	break;
            }
        }

        users.put(uname, new User(email, name, uname, pass, contact));
        System.out.println("User registered successfully!");
    	}
    	catch(NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }

    private void loginUser() {
        System.out.print("Username: ");
        String u = scanner.nextLine();
        System.out.print("Password: ");
        String p = scanner.nextLine();
        if (users.containsKey(u) && users.get(u).getPassword().equals(p)) {
            currentUser = users.get(u);
            System.out.println("Welcome," + currentUser.getName() + "!");
            userMenu();
        } else System.out.println("Invalid credentials!");
    }

    private void userMenu() {
        while (true) {
            System.out.println("\nUser Menu\n1.View Flights\n2.Search Flight\n3.Book Ticket\n4.Cancel Ticket\n5.My Bookings\n6.Logout");
            System.out.print("Option: ");
            try {
            int ch = Integer.parseInt(scanner.nextLine());
            switch (ch) {
                case 1 :
                	admin.viewFlights(flights);
                	break;
                case 2 :
                	searchFlights();
                	break;
                case 3 :
                	bookTicket();
                	break;
                case 4 :
                	cancelTicket();
                	break;
                case 5 :
                	currentUser.printMyBookings();
                	break;
                case 6 : {
                    return;
                }
                default : System.out.println("Invalid choice!");
            }
            
            }
            catch(NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private void searchFlights() {
    	try {
        System.out.print("From: ");
        String from = scanner.nextLine();
        System.out.print("To: ");
        String to = scanner.nextLine();
        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        boolean found = false;
        for (Flight f : flights.values()) {
            if (f.getFromCity().equalsIgnoreCase(from) && f.getToCity().equalsIgnoreCase(to) && f.getFlightDate().equals(date)) {
                System.out.println(f);
                found = true;
            }
        }
        if (!found) {
        	System.out.println("No flights found.");
        }
      }
    	catch(NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }

    private void bookTicket() {
    	try {
        System.out.print("Flight No: ");
        int fno = Integer.parseInt(scanner.nextLine());
        if (!flights.containsKey(fno)) {
            System.out.println("Flight not found!");
            return;
        }
        Flight flight = flights.get(fno);

        System.out.print("Class (economy/business): ");
        String cls = scanner.nextLine().toLowerCase();
        System.out.print("No. of Tickets: ");
        int tix = Integer.parseInt(scanner.nextLine());

        int available = cls.equals("economy") ? flight.getEconomySeats() : flight.getBusinessSeats();
        int price = cls.equals("economy") ? flight.getEconomyPrice() : flight.getBusinessPrice();
        if (tix > available) {
            System.out.println("Not enough seats!");
            return;
        }

        if (cls.equals("economy")) {
            flight.setEconomySeats(available - tix);
        } else {
            flight.setBusinessSeats(available - tix);
        }

        List<Passenger> pax = new ArrayList<>();
        for (int i = 1; i <= tix; i++) {
            System.out.println("Passenger " + i);

            System.out.print("Name: ");
            String n = scanner.nextLine();

            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine());

            String c;
            while (true) {
                System.out.print("Contact (10 digits): ");
                c = scanner.nextLine().trim();

                if (!c.matches("\\d{10}")) {
                    System.out.println("Invalid contact! Must be exactly 10 digits.");
                    continue;
                }

                boolean duplicate = false;
                for (Passenger p : pax) {
                    if (p.getContact().equals(c)) {
                        System.out.println("This contact is already used for another passenger.");
                        duplicate = true;
                        break;
                    }
                }
                if (!duplicate) {
                	break;
                }
            }

            pax.add(new Passenger(n, age, c));
        }

        String ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8);
        Booking booking = new Booking(ticketId, fno, cls, pax);
        currentUser.addBooking(booking);

        System.out.println("Booking complete! Total cost: " + (price * tix));
        printTicket(flight, booking);
        
    	 } catch (Exception e) {
             System.out.println("Invalid input or error occurred. Please try again.");
         }
    }

    private void cancelTicket() {
    	try {
        System.out.print("Enter Ticket ID to cancel: ");
        String tid = scanner.nextLine().trim();

        Booking bookingToCancel = null;
        for (Booking b : currentUser.getBookings()) {
            if (b.getTicketId().equalsIgnoreCase(tid)) {
                bookingToCancel = b;
                break;
            }
        }

        if (bookingToCancel == null) {
            System.out.println("No booking found with Ticket ID: " + tid);
            return;
        }

        List<Passenger> passengers = bookingToCancel.getPassengers();
        if (passengers.isEmpty()) {
            System.out.println("No passengers in this booking.");
            return;
        }

        System.out.println("\nPassengers in this booking:");
        for (int i = 0; i < passengers.size(); i++) {
            System.out.println((i + 1) + ". " + passengers.get(i));
        }

        System.out.print("Enter numbers of passengers to cancel (comma-separated, e.g., 1,3): ");
        String input = scanner.nextLine();
        String[] selections = input.split(",");

        List<Passenger> toRemove = new ArrayList<>();
        for (String s : selections) {
            try {
                int idx = Integer.parseInt(s.trim()) - 1;
                if (idx >= 0 && idx < passengers.size()) {
                    toRemove.add(passengers.get(idx));
                } else {
                    System.out.println("Invalid passenger number: " + (idx + 1));
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: " + s);
            }
        }

        if (toRemove.isEmpty()) {
            System.out.println("No passengers selected to cancel.");
            return;
        }

        passengers.removeAll(toRemove);
        restoreSeats(bookingToCancel, toRemove);

        System.out.println("Canceled passengers:");
        for (Passenger p : toRemove) {
        	System.out.println(" - " + p.getName());
        }

        if (passengers.isEmpty()) {
            currentUser.getBookings().remove(bookingToCancel);
            System.out.println("All passengers canceled. Booking removed.");
        }
     } catch (Exception e) {
             System.out.println("Invalid input or error occurred. Please try again.");
         }
    }

    private void restoreSeats(Booking booking, List<Passenger> canceledPassengers) {
        Flight f = flights.get(booking.getFlightNo());
        int seatsToRestore = canceledPassengers.size();
        if (booking.getClassType().equalsIgnoreCase("economy")) {
            f.setEconomySeats(f.getEconomySeats() + seatsToRestore);
        } else {
            f.setBusinessSeats(f.getBusinessSeats() + seatsToRestore);
        }
    }

    private void printTicket(Flight f, Booking booking) {
        System.out.println("\n===== BOARDING PASS =====");
        System.out.println("Ticket ID: " + booking.getTicketId());
        System.out.println("Booking Time: " + booking.getBookingTime());
        System.out.println("Flight No: " + f.getFlightNumber() + " | From: " + f.getFromCity() + " To: " + f.getToCity());
        System.out.println("Date: " + f.getFlightDate() + " | Departure: " + f.getDepartureTime() + " Arrival: " + f.getArrivalTime());
        System.out.println("Class: " + booking.getClassType());
        System.out.println("Passengers:");
        for (Passenger p : booking.getPassengers())
        	System.out.println(" - " + p);
        System.out.println("=========================");
    }
}
