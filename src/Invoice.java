public class Invoice {
    private int invoiceID;
    private String date;
    private Customer customer;
    private Car car;
    private double finalPrice;
    private boolean returned;

    public Invoice(int invoiceID, Customer customer, Car car, double finalPrice) {
        this.invoiceID = invoiceID;
        this.customer = customer;
        this.car = car;
        this.finalPrice = finalPrice;
        this.returned = false;
        this.date = java.time.LocalDate.now().toString();
    }

    public void markReturned() {
        this.returned = true;
    }

    public boolean isReturned() {
        return returned;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    @Override
    public String toString() {
        return "Invoice #" + invoiceID + " | " + date + " | " + car.getModel() + " | $" + finalPrice + " | Returned: " + returned;
    }
}
