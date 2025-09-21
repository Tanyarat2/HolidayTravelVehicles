import java.awt.geom.Arc2D;
import java.math.BigDecimal;

public class main{
    public static void main(String[] args) {
        Dealer d = new Dealer("Holiday Travel Vehicles", "Salaya");
        Vehicle v1 = new Vehicle("V001", "Yellow-Large Van", "Model happyholiday",2024,"Toyota", 1500000);

        Customer cus = new Customer("C001", "Chunchun", "123/45 Salaya", "0812345678");
        Salesperson sp = new Salesperson("SP001", "Tanyarat", "0812345678");
        
        Transaction tr = new Transaction("TR001", "2025-09-21", "Credit Card", "Paid in full", 1600000, "Chunchun");
        Saleinvoice invoice = new Saleinvoice("INV001", "2025-09-21", "LC001");
        invoice.setCustomer(cus);
        invoice.setSalesperson(sp);
        invoice.setVehicle(v1);
        invoice.setTransaction(tr);

        System.out.println("Invoice ID: " + invoice.getInvoiceId());
        System.out.println("Date: " + invoice.getDate());
        System.out.println("Branch: " + d.getBranch());
        System.out.println("Customer: " + cus.getName());
        System.out.println("Salesperson: " + sp.getName());
        System.out.println("Vehicle: " + v1.getName() + " " + v1.getModel());
        System.out.println("Transaction ID: " + tr.getTranID());
        System.out.println("Payment Method: " + tr.getPaymentmethod());
        System.out.println("Amount paid: " + tr.getAmount() + " THB");
        System.out.println("Signed by: " + tr.getCustomerSignature());
        
    }

}
