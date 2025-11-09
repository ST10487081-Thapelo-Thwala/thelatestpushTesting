package org.example;

public class MovieTicketData {
    private String movie;
    private String numTickets;
    private String ticketPrice;

    public MovieTicketData(String movie, String numTickets, String ticketPrice) {
        this.movie = movie;
        this.numTickets = numTickets;
        this.ticketPrice = ticketPrice;
    }

    public String getMovie() {
        return movie;
    }

    public void setMovie(String movie) {
        this.movie = movie;
    }

    public String getNumTickets() {
        return numTickets;
    }

    public void setNumTickets(String numTickets) {
        this.numTickets = numTickets;
    }

    public String getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(String ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
