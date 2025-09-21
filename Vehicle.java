

class Vehicle {
    private final String serialNo;
    private final String name;
    private final String model;
    private final int year;
    private final String manufacturer;
    private final double baseCost;

    //association
    private Saleinvoice saleinvoices;

    public Vehicle(String serialNo, String name, String model, int year, String manufacturer, double baseCost) {
        this.serialNo = serialNo;
        this.name = name;
        this.model = model;
        this.year = year;
        this.manufacturer = manufacturer;
        this.baseCost = baseCost;
    }

    public String getSerialNo(){ return serialNo;}
    public String getName(){ return name; }
    public String getModel(){ return model; }
    public int getYear(){ return year; }
    public String getManufacturer(){ return manufacturer; }
    public double getBaseCost(){ return baseCost; }

}