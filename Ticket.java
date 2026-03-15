public class Ticket{
    private Flight flight;
    private Passenger passenger;
    private int price;

    public Ticket(Flight flight,int price){
        this.flight = flight;
        this.price = price;
        this.passenger = null;
    }
    // Gives final price of the ticket
    public int getFinalPrice(){
        int finalPrice = price;
        // discunt applied if minor passenger
        if (passenger != null && passenger.isMinor(Main.YEAR)){
           finalPrice -= (price*20)/100;
        }

        // adding arrival airport fee
        finalPrice += flight.getArrive().getFee();
        return finalPrice;
    }

    // checking if the ticket is purchased
    public boolean isPurchased(){
        return passenger != null;
    }
    
    // purchases ticket for passenger
    public void purchaseTicket(Passenger passenger){
        if (this.passenger == null){
            this.passenger = passenger;
        }
    }

    // checking if the ticket belongs tocorrect passenger name
    public boolean matchesPassengerName(String name){
        if (passenger == null) return false;
        return passenger.matchesName(name);
        
    }

    // returns departure city
    public String getDepartureCity(){
        return flight.getDepart().getCity();
    }


    // returns arrival city
    public String getArrivalCity(){
        return flight.getArrive().getCity();
    }
    
    // returns the flight
    public Flight getFlight(){
        return flight;
    }


    // returns passenger
    public Passenger getPassenger(){
        return passenger;
    }

    // gives base price
    public int getPrice(){
        return price;
    }


    // returns a string representation of the ticket
    public String toString(){
        return "Ticket[flight=" +flight+ ",passenger=" +passenger+ ",price=" + price + "]";
    }
}