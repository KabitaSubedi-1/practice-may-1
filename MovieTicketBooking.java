public class MovieTicketBooking {
    public static void main(String[] args) {
        String movieName = "Avengers";
        int numberOfTickets = 4;
        double ticketPrice = 12.5;

        double totalCost = calculateTotalCost(numberOfTickets, ticketPrice);

        System.out.println("Movie Ticket Booking");
        System.out.println("----------------------------");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Number of Tickets: " + numberOfTickets);
        System.out.println("Price Per Ticket: $" + ticketPrice);
        System.out.println("Total Cost: $" + totalCost);
    }

    public static double calculateTotalCost(int tickets, double pricePerTicket) {
        return tickets * pricePerTicket;
    }
}
