public class Transaction {
    private final String tranID;
    private final String date;
    private final String Paymentmethod;
    private final String details;
    private final double amount;
    private final String customerSignature; 

    //association
    private Customer customer;
    private Salesperson salesperson;
    private Saleinvoice saleinvoice;

    public Transaction(String tranID, String date, String Paymentmethod, String details,double amount,  String customerSignature) {
        this.tranID = tranID;
        this.date = date;
        this.Paymentmethod = Paymentmethod;
        this.details = details;
        this.amount = amount;
        this.customerSignature = customerSignature;
    }

    public String getTranID(){ return tranID;}
    public String getDate(){ return date; }
    public String getPaymentmethod(){ return Paymentmethod; }
    public String getDetails(){ return details; }
    public double getAmount(){ return amount; }
    public String getCustomerSignature(){ return customerSignature; }

}