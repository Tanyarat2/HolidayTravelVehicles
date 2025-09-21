import java.util.ArrayList;

public class Dealer{
    private final String name;
    private final String branch;

    private final ArrayList<Vehicle> vehicles;

    public Dealer(String name, String branch) {
        this.name = name;
        this.branch = branch;
        this.vehicles = new ArrayList<>();
    }


    public String getName(){ return name;}
    public String getBranch(){ return branch; } 
    public ArrayList<Vehicle> getVehicles(){ return vehicles; } 

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

}