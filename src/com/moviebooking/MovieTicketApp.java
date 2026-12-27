package com.moviebooking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieTicketApp {
    private static List<Movie> movies = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static int bookingCounter = 5001;

    public static void main(String[] args) {
        seedMovies();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=== Movie Ticket Booking System ===");
            System.out.println("1. View Now Showing Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> viewMovies();
                case 2 -> bookTickets(scanner);
                case 3 -> cancelBooking(scanner);
                case 4 -> viewBookings();
                case 5 -> System.out.println("Thank you for using Movie Ticket Booking System!");
                default -> System.out.println("Invalid choice. Try again.\n");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static void seedMovies() {
        movies.add(new Movie("M101", "Interstellar", "10:30 AM", 50, 250.00));
        movies.add(new Movie("M102", "Inception", "02:00 PM", 45, 220.00));
        movies.add(new Movie("M103", "Avengers: Endgame", "06:15 PM", 60, 300.00));
        movies.add(new Movie("M104", "RRR", "09:30 PM", 55, 280.00));
    }

    private static void viewMovies() {
        System.out.println("\n--- Now Showing ---");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
        System.out.println();
    }

    private static void bookTickets(Scanner scanner) {
        viewMovies();
        System.out.print("Enter Movie ID to book: ");
        String movieId = scanner.nextLine().trim().toUpperCase();

        Movie selectedMovie = null;
        for (Movie m : movies) {
            if (m.getMovieId().equalsIgnoreCase(movieId)) {
                selectedMovie = m;
                break;
            }
        }

        if (selectedMovie == null) {
            System.out.println("Movie ID not found.\n");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Number of Tickets: ");
        int seats = scanner.nextInt();
        scanner.nextLine();

        if (seats <= 0) {
            System.out.println("Please enter at least 1 ticket.\n");
            return;
        }

        if (selectedMovie.bookSeats(seats)) {
            String bookingId = "MV" + bookingCounter++;
            Booking booking = new Booking(bookingId, name, selectedMovie, seats);
            bookings.add(booking);
            System.out.println("Booking confirmed!");
            booking.printTicket();
        } else {
            System.out.println("Not enough seats available. Remaining: " + selectedMovie.getAvailableSeats() + "\n");
        }
    }

    private static void cancelBooking(Scanner scanner) {
        System.out.print("Enter Booking ID to cancel: ");
        String bookingId = scanner.nextLine().trim().toUpperCase();

        Booking found = null;
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) {
                found = b;
                break;
            }
        }

        if (found != null) {
            found.getMovie().releaseSeats(found.getSeatsBooked());
            bookings.remove(found);
            System.out.println("Booking " + bookingId + " cancelled successfully. Seats released.\n");
        } else {
            System.out.println("Booking ID not found.\n");
        }
    }

    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found.\n");
            return;
        }
        System.out.println("\n--- All Confirmed Bookings ---");
        for (Booking b : bookings) {
            b.printTicket();
        }
    }
}