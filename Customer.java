import java.util.ArrayList;

public class Customer {
    private final String customerId;
    private final String name;
    private final String address;
    private final String contact;

    private ArrayList<Saleinvoice> saleinvoices;
    private ArrayList<Transaction> transaction;

    public Customer(String customerId, String name, String address, String contact) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.contact = contact;
    }

    public void setSaleinvoice(ArrayList<Saleinvoice> saleinvoices) {this.saleinvoices = saleinvoices;}
    public void setTransaction(ArrayList<Transaction> transaction) {this.transaction = transaction; }

    public String getCustomerID(){ return customerId;}
    public String getName(){ return name;}
    public String getAddress(){ return address; }       
    public String getContact(){ return contact; }
    public ArrayList<Saleinvoice> getSaleinvoices(){ return saleinvoices; }
    public ArrayList<Transaction> getTransaction(){ return transaction; }
}