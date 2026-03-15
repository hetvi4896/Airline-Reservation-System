import java.util.Scanner;

public class Main {

    public static final int YEAR = 2026;

    //Created an Airport object from given data
    public static Airport createAirport(String code, String city,String country,int fee){
        return new Airport(code,city,country,fee);
    }

     //Created a Flight object from given data
    public static Flight createFlight(String code,Airport depart,Airport arrive){
        return new Flight(code,depart,arrive);

    }
    //Created a Passenger object from given data
    public static Passenger createPassenger(String name,String citizenCountry,int year){
        return new Passenger(name,citizenCountry,year);
    }
    
    // Created array of Airpots
    public static Airport[] createAirports(String[] code, String[] city,String[] country,int[] fee) {
        Airport[] airports = new Airport[code.length];

        for (int i = 0; i<code.length;i++){
            airports[i] = new Airport(code[i],city[i],country[i],fee[i]);
        }
        return airports;
    }

    // Finidng Airport by code
    public static Airport findAirportCode(String code,Airport[] airports){
        for (int i=0;i<airports.length;i++){
            if(airports[i].matchesCode(code)){
                return airports[i];
            }
        }
        return null;
    }
     
    // Finidng Airport by city name
    public static Airport findAirportCity(String city,Airport[] airports){
        for(int i = 0;i<airports.length;i++){
            if(airports[i].matchesCity(city)){
                return airports[i];
            }
        }
        return null;
    }


    // Created array of Flights
    public static Flight[] createFlights(String[] code, String[] departCode,String[] arriveCode,Airport[] airports){

        Flight[] flights = new Flight[code.length];
        for(int i = 0; i < code.length; i++){
            Airport depart = findAirportCode(departCode[i],airports);
            Airport arrive = findAirportCode(arriveCode[i],airports);

            if(depart == null || arrive == null){
                return null ;
            }

            flights[i] = new Flight(code[i],depart,arrive);
        }
        return flights;
    }
    
    // Finidng flight by code
    public static Flight findFlightCode(String code,Flight[] flights){
        for (int i = 0; i<flights.length;i++){
            if(flights[i].getCode().equals(code)){
                return flights[i];
            }
        }
        return null;
    }


    // Finindg passenger by name
    public static Passenger findPassenger(String name,Passenger[] passengers,int size){
        for(int i = 0;i<size;i++){
            if(passengers[i].matchesName(name)){
                return passengers[i];
            }
        }
        return null;
    }


    // Adding passenger if not in array and if space available
    public static int addPassenger(Passenger passenger,Passenger[] passengers,int size){
        if (size == passengers.length){
            return size;
        }
        for(int i = 0; i<size ; i++){
            if(passengers[i].matchesName(passenger.getName())){
                return size;
            }
        }

        passengers[size] = passenger;
        return size + 1;
    }
    

  // Printing names of all passengers 
  public static void printPassengerNames(Passenger[] passengers, int size){
      for (int i = 0 ; i < size ; i++){
          System.out.println(passengers[i].getName());
      }
    }


   // Creates ticket & returns a ticket objectwith a flight and price 

  public static Ticket createTicket(Flight flight , int price){
      return new Ticket(flight,price);
  }

  public static Ticket[] createTickets(String[] flightCodes,int[] prices, Flight[] flights){
      // Array to store tickets
      Ticket[] tickets = new Ticket[flightCodes.length];

      for(int i = 0 ; i < flightCodes.length; i++){
          Flight f = findFlightCode(flightCodes[i], flights);
          if (f == null ) return null;
          tickets[i] = new Ticket(f , prices[i]);
      }
      return tickets;
   }

   // finds available departure tickets
   public static int findAvailableDepartureTickets(
       Airport depart , Ticket[] in, int inSize, Ticket[] out
   ){
       int size = 0;
       for(int i = 0 ; i < inSize ; i++){
           if(!in[i].isPurchased() && in[i].getFlight().getDepart() == depart){
               if(size >= out.length){
                   break;
               }
               out[size++] = in[i];
           }
       }
       return size;
   }

   // Finds available arrival tickets
   public static int findAvailableArrivalTickets(
       Airport arrive , Ticket[] in, int inSize, Ticket[] out
   ){
       int size = 0;
       for(int i = 0 ; i < inSize ; i++){
           if(!in[i].isPurchased() && in[i].getFlight().getArrive() == arrive){
               if(size >= out.length){
                   break;
               }
               out[size++] = in[i];
           }
       }
       return size;
   }

    // finds cheapest ticket
   public static Ticket findCheapestTicket(Ticket[] in, int inSize ){
       if (inSize == 0) return null;

       Ticket cheapest = in[0];
       for(int i = 1 ; i < inSize; i++){
           if (in[i].getPrice()< cheapest.getPrice()){
               cheapest = in[i];
           }
       }
       return cheapest;
   }

   // Prints tickets for pessengers
   public static void printTickets(Passenger passenger,Ticket[] tickets){
       for (int i = 0 ; i < tickets.length ; i++){
           Ticket t = tickets[i];

           if (t.isPurchased() && t.getPassenger() == passenger){
               String type = "";
               if (t.getFlight().isInternational()){
                   type = "international";
               } else if (t.getFlight().getDepart().matchesCountry(passenger.getCitizenship())){
                       type = " domestic" ;
                   }
                   System.out.println(
                       t.getDepartureCity() + "to" +
                       t.getArrivalCity() + "$" + t.getFinalPrice() +  "" + type
                   );
               
           }
       }
   }
}  
        
        






 


