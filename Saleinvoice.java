public class Saleinvoice {
    private final String invoiceId;
    private final String date;
    private final String licensefeeID;

    //association
    private Customer customer;
    private Salesperson salesperson;
    private Transaction transactions;
    private Vehicle vehicles;

    public Saleinvoice(String invoiceId, String date, String licensefeeID) {
        this.invoiceId = invoiceId;
        this.date = date;
        this.licensefeeID = licensefeeID;
    }

    public void setCustomer(Customer customer) { this.customer = customer;}
    public void setSalesperson(Salesperson salesperson) { this.salesperson = salesperson;}
    public void setVehicle(Vehicle vehicles) { this.vehicles = vehicles;}
    public void setTransaction(Transaction transactions) { this.transactions = transactions; }
    
    public String getInvoiceId(){ return invoiceId;}
    public String getDate(){ return date; }     
    public String getLicensefeeID(){ return licensefeeID; }

    
}