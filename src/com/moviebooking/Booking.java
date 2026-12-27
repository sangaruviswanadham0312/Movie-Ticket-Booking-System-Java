package com.moviebooking;

import java.time.LocalDate;

public class Booking {
    private String bookingId;
    private String customerName;
    private Movie movie;
    private int seatsBooked;
    private double totalAmount;
    private LocalDate bookingDate;

    public Booking(String bookingId, String customerName, Movie movie, int seatsBooked) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.movie = movie;
        this.seatsBooked = seatsBooked;
        this.totalAmount = movie.getTicketPrice() * seatsBooked;
        this.bookingDate = LocalDate.now();
    }

    public String getBookingId() { return bookingId; }
    public Movie getMovie() { return movie; }
    public int getSeatsBooked() { return seatsBooked; }

    public void printTicket() {
        System.out.println("\n==========================================");
        System.out.println("              MOVIE TICKET                ");
        System.out.println("==========================================");
        System.out.printf("Booking ID     : %s%n", bookingId);
        System.out.printf("Booking Date   : %s%n", bookingDate);
        System.out.printf("Customer Name  : %s%n", customerName);
        System.out.println("------------------------------------------");
        System.out.printf("Movie          : %s (%s)%n", movie.getTitle(), movie.getMovieId());
        System.out.printf("Show Time      : %s%n", movie.getShowTime());
        System.out.printf("Seats Booked   : %d%n", seatsBooked);
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL AMOUNT   : %.2f%n", totalAmount);
        System.out.println("==========================================\n");
    }
}