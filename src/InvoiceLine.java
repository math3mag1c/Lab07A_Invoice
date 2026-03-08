public class InvoiceLine {
    private Item itemUsed;
    private int quantity;

    public InvoiceLine(Item itemUsed, int quantity) {
        this.itemUsed = itemUsed;
        this.quantity = quantity;
    }

    public Item getItemUsed() {
        return itemUsed;
    }
    public void setItemUsed(Item itemUsed) {
        this.itemUsed = itemUsed;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public double getSubTotal() {
        return itemUsed.getPrice() * (double) quantity;
    }
}
