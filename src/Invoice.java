/**
* Represents a completed car purchase.
* Calculates membership discount (10%) and sales tax (6.25%),
* and tracks whether the car has been returned.
*/
public class Invoice{
    private int invoiceID;
    private String date;
    private Customer customer;
    private Car car;
    private double originalPrice;
    private double discount;
    private double salesTax;
    private double finalPrice;
    private boolean returned;
/**
* Creates an invoice for a purchase and computes the final price.
* @param invoiceID unique invoice number.
* @param customer the purchasing customer.
* @param car the car being purchased.
*/
    public Invoice(int invoiceID, Customer customer, Car car){
        this.invoiceID = invoiceID;
        this.customer = customer;
        this.car = car;
        this.date = java.time.LocalDate.now().toString();
        this.originalPrice = car.getPrice();
        this.returned = false;

        // Membership discount is 10%
        if(customer.hasMembership()){
            this.discount = originalPrice * 0.10;
        }else{
            this.discount = 0;
        }

        // Price after discount
        double discountedPrice = originalPrice - discount;

        // Sales tax is 6.25%
        this.salesTax = discountedPrice * 0.0625;

        // Final amount paid
        this.finalPrice = discountedPrice + salesTax;
    }

    public int getInvoiceID(){
        return invoiceID;
    }

    public String getDate(){
        return date;
    }

    public Customer getCustomer(){
        return customer;
    }

    public Car getCar(){
        return car;
    }

    public double getOriginalPrice(){
        return originalPrice;
    }

    public double getDiscount(){
        return discount;
    }

    public double getSalesTax(){
        return salesTax;
    }

    public double getFinalPrice(){
        return finalPrice;
    }

    public boolean isReturned(){
        return returned;
    }

    public void markReturned(){
        returned = true;
    }

    public void displayInvoice(){
        System.out.println("\n[]][][] INVOICE [][][]");
        System.out.println("Invoice ID: " + invoiceID);
        System.out.println("Date: " + date);
        System.out.println("Customer: " + customer.getUsername());
        System.out.println("Car ID: " + car.getId());
        System.out.println("Car: " + car.getModel());
        System.out.println("Car Type: " + car.getCarType());
        System.out.printf("Original Price: $%.2f%n", originalPrice);
        System.out.printf("Membership Discount: $%.2f%n", discount);
        System.out.printf("Sales Tax: $%.2f%n", salesTax);
        System.out.printf("Total Paid: $%.2f%n", finalPrice);
        System.out.println("Returned: " + returned);
        System.out.println("[] [] [] [] [] []");
    }

    @Override
    public String toString() {
        return "Invoice #" + invoiceID + " [] " + date + " [] " + car.getModel() + " [] $" + String.format("%.2f", finalPrice) + " [] Returned: " + returned;
    }
}
