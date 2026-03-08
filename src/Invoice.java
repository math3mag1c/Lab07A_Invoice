import java.util.*;

public class Invoice {
    private Address address;
    private ArrayList<InvoiceLine> invoiceLines;
    private double totalPrice;

    public Invoice(Address address, ArrayList<InvoiceLine> invoiceLines) {
        this.address = address;
        this.invoiceLines = invoiceLines;
    }

    public double getTotalPrice() {
        totalPrice = 0;
        for (InvoiceLine line : invoiceLines) {
            totalPrice += line.getSubTotal();
        }
        return totalPrice;
    }
    public ArrayList<InvoiceLine> getInvoiceLines() {
        return invoiceLines;
    }
    public void setInvoiceLines(ArrayList<InvoiceLine> invoiceLines) {
        this.invoiceLines = invoiceLines;
    }
    public Address getAddress() {
        return address;
    }
    public void setAddress(Address address) {
        this.address = address;
    }
    public void addInvoiceLine(InvoiceLine invoiceLine) {
        invoiceLines.add(invoiceLine);
    }
}
