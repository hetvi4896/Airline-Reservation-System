public class Passenger{
    private String name;
    private String citizenship;
    private int yearOfBirth;


    // constructor
    public Passenger(String name ,String citizenship,int yearOfBirth){
        this.name = name;
        this.citizenship = citizenship;
        this.yearOfBirth = yearOfBirth;
    }
    
    // Returns true if passenger is younger than 18
    public boolean isMinor(int currentYear){
        return currentYear - yearOfBirth < 18;
    }


    // Chceking if the name of passenger is same as the given name
    public boolean matchesName(String name){
        return this.name.equalsIgnoreCase(name);
    }

    public String getName(){
        return name;
    }

    public String getCitizenship(){
        return citizenship;
    }


    // String representation
    public String toString(){
        return "Passenger[name=" +name+
                ",citizenship=" + citizenship +
                ",yearOfBirth=" + yearOfBirth + "]" ;
    }
}