import java.util.ArrayList;

public class Salesperson {
    private final String salespersonId;
    private final String name;
    private final String contact;

    private ArrayList<Saleinvoice> saleinvoices;
    private ArrayList<Transaction> transaction;

    public Salesperson(String salespersonId, String name, String contact) {
        this.salespersonId = salespersonId;
        this.name = name;
        this.contact = contact;
    }

    public String getSalespersonID(){ return salespersonId;}
    public String getName(){ return name;}
    public String getContact(){ return contact; }
    public ArrayList<Saleinvoice> getSaleinvoices(){ return saleinvoices; }
    public ArrayList<Transaction> getTransaction(){ return transaction; }

}