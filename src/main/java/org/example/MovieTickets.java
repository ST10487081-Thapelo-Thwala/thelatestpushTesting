package org.example;

public class MovieTickets implements IMovieTickets{
    @Override
    public double CalculateTotalTicketPrice(String numberOfTickets, String ticketPrice) {
        int tickets = Integer.parseInt(numberOfTickets);
        double price = Double.parseDouble(ticketPrice);
        return (tickets * price) *1.14;
    }

    @Override
    public boolean ValidateData(MovieTicketData movieTicketData) {
        if (movieTicketData == null){
            return false;
        }

        if (movieTicketData.getMovie() == null || movieTicketData.getMovie().equals("")){
            return false;
        }

        try{
            int numTickets = Integer.parseInt(movieTicketData.getNumTickets());
            if (numTickets < 1){
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }

        try {
            double ticketPrice = Double.parseDouble(movieTicketData.getTicketPrice());
            if (ticketPrice < 1){
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        return true;


    }


}
