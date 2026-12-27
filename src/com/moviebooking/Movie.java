package com.moviebooking;

public class Movie {
    private String movieId;
    private String title;
    private String showTime;
    private int totalSeats;
    private int availableSeats;
    private double ticketPrice;

    public Movie(String movieId, String title, String showTime, int totalSeats, double ticketPrice) {
        this.movieId = movieId;
        this.title = title;
        this.showTime = showTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.ticketPrice = ticketPrice;
    }

    public String getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public String getShowTime() { return showTime; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public double getTicketPrice() { return ticketPrice; }

    public boolean bookSeats(int count) {
        if (count > 0 && count <= availableSeats) {
            availableSeats -= count;
            return true;
        }
        return false;
    }

    public void releaseSeats(int count) {
        availableSeats = Math.min(totalSeats, availableSeats + count);
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-22s | %-10s | Seats: %2d/%2d | Price: %.2f",
                movieId, title, showTime, availableSeats, totalSeats, ticketPrice);
    }
}