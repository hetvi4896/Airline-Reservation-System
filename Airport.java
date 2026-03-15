public class Airport{
    private String code;
    private String city;
    private String country;
    private int fee;


    // Constructor to intialise
    public Airport(String code, String city,String country,int fee){
        this.code = code;
        this.city = city;
        this.country = country;
        this.fee = fee;
    }

   // Increasing fee if the new fee > current fee
    public void setFee(int newFee) {
        if (newFee > fee ){
            fee = newFee;
        }
    
    }

    // Cheking if the code matches
    public boolean matchesCode(String code){
        return this.code.equals(code);
    }

    // Checking if the country matches
    public boolean matchesCountry(String country){
        return this.country.equals(country);
    }

    // Checking if the city matches while ignoring the case
    public boolean matchesCity(String city){
        return this.city.equalsIgnoreCase(city);
    }

    public String getCity(){
        return city;
    }

    public int getFee(){
        return fee;
    }

    public String getCountry(){
        return country;
    }


    // Printing a string represntation
    public String toString(){
        return "Airport[code="+ code +
                ",city=" + city +
                ",country=" + country +
                ", fee" + fee +"]" ;
    }
}