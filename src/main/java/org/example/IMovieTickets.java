package org.example;

public interface IMovieTickets {
    double CalculateTotalTicketPrice(String numberOfTickets, String ticketPrice);
    boolean ValidateData(MovieTicketData movieTicketData);
}
