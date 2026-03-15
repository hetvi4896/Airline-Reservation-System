public class Flight{
    private String code;
    private Airport depart;
    private Airport arrive;


    // Again constructor
    public Flight(String code,Airport depart,Airport arrive){
        this.code= code;
        this.depart= depart;
        this.arrive = arrive;

    }

    // Returns true if the flight is international
    public boolean isInternational(){
        return !depart.getCountry().equals(arrive.getCountry());

    }

    public String getCode(){
        return code;
    }

    public Airport getDepart(){
        return depart;
    }

    public Airport getArrive(){
        return arrive;
    }


    // String represntation
    public String toString(){
        return "Flight[code=" + code +
                ",depart=" + depart +
                ",arrive=" + arrive + "]";
    }
}