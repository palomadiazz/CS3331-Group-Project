public class InsufficientFundsException extends Exception {
  public InsufficientFundsException(String message) {
    super(message);
  }
  public void purchaseCar() {
    System.out.print("Enter car ID to purchase: ");
    String input = inputReader.nextLine().trim();
    int carId;
    try {
        carId = Integer.parseInt(input);
    } catch (NumberFormatException e) {
        System.out.println("Invalid car ID.");
        return;
    }

    Car car = carById(carId);
    if (car == null) {
        System.out.println("Car not found.");
        return;
    }
    if (car.getCarsAvailable() <= 0) {
        System.out.println("Sorry, that car is out of stock.");
        return;
    }

    Customer customer = (Customer) this.user;
    double price = car.getPrice();

    // Membership discount example (10%)
    if (customer.hasMembership()) {
        price *= 0.90;
        System.out.println("Membership discount applied! New price: $" + String.format("%.2f", price));
    }

    try {
        if (customer.getMoneyAvailable() < price) {
            throw new InsufficientFundsException(
                "Insufficient funds. You have $" + customer.getMoneyAvailable() + " but the car costs $" + price
            );
        }

        // Perform the purchase
        customer.setMoneyAvailable(customer.getMoneyAvailable() - price);
        customer.setCarsPurchased(customer.getCarsPurchased() + 1);
        car.setCarsAvailable(car.getCarsAvailable() - 1);

        System.out.println("Purchase successful!");
        System.out.println("Remaining balance: $" + customer.getMoneyAvailable());

        // Basic invoice (you can expand this later)
        Invoice invoice = new Invoice(
            (int) (System.currentTimeMillis() % 100000), // simple unique-ish ID
            customer,
            car,
            price
        );
        System.out.println(invoice);

        // Log it
        System.out.println("[LOG] " + customer.getUsername() + " purchased " + car.getModel() + " (ID " + car.getId() + ")");

        // Save
        saveUsers();
        saveCars();

    } catch (InsufficientFundsException e) {
        System.out.println(e.getMessage());
    }
}

}
