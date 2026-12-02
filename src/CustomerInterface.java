import java.io.File;
import java.util.Scanner;
/**
 * Customer menu controller.
 */
public class CustomerInterface extends Interface {

    public CustomerInterface(Scanner inputReader, User[] userDataArray, Car[] carDataArray, Customer user, File userDataCsv, File carDataCsv, Log log) {
        super(inputReader, userDataArray, carDataArray, user, userDataCsv, carDataCsv, log);
    }

    @Override
    /**
 * Runs the main customer menu loop until the customer logs out.
 */
    public void supermenu() {
        String menu =
            """
                ===============================================
                CUSTOMER MENU

                [1] ---------------------- Manage Profile
                [2] ---------------------- Browse Cars
                [3] ---------------------- Purchase Car
                [4] ---------------------- View Invoice
                [5] ---------------------- Return Car
                [6] ---------------------- Log Out
            """;

        while (true) { 
            switch(optionHandler(menu, 6)){
                case 1:
                    manageProfile();
                    break;
                case 2:
                    browseCars();
                    break;
                case 3:
                    purchaseCar();
                    break;
                case 4:
                    viewInvoices();
                    break;
                case 5:
                    returnCar();
                    break;
                case 6:
                    log.writeToLog("Customer " + user.getUsername() + " logged out.");
                    System.out.println("Thank you for choosing Miner Car Dealership!");
                    return;
            }
        }
    }
/**
 * Lets the customer view or edit their profile.
 */
    public void manageProfile(){
        String menu = 
            """
                MANAGE PROFILE
                [1] ---------------------- View Profile
                [2] ---------------------- Change Username
                [3] ---------------------- Change Password
                [4] ---------------------- Add Money
                [5] ---------------------- Back
            """;
        while (true) { 
            switch (optionHandler(menu, 5)) {
                
                case 1:
                    ((Customer) this.user).displayProfile();
                    log.writeToLog("Customer " + user.getUsername() + " viewed their profile.");
                    break;
                case 2:
                    usernameChange();
                    log.writeToLog("Customer " + user.getUsername() + " updated their username.");
                    break;
                case 3:
                    String newPassword;
                    System.out.print("Enter new password: ");
                    newPassword = inputReader.nextLine();
                    this.user.setPassword(newPassword);
                    System.out.println("Password updated!");
                    log.writeToLog("Customer " + user.getUsername() + " updated their password.");
                    break;
                case 4:
                    double amount;
                    System.out.print("How much money would you like to add? $");
                    try{
                        amount = Double.parseDouble(inputReader.nextLine());
                        ((Customer) this.user).setMoneyAvailable(((Customer) this.user).getMoneyAvailable() + amount);
                        System.out.println("Money added successfully!");
                        log.writeToLog("Customer " + user.getUsername() + " added "+amount+" to their balance.");
                    }catch(NumberFormatException e){
                            System.out.println("Please enter a valid amount.");
                    }
                    
                    break;
                case 5:  
                    return;
            }
            saveUsers();
            
        }

    }
/**
 * Changes the customer’s username after checking for duplicates.
 */
    public void usernameChange(){
        String newUsername; 

        System.out.print("Enter new username: ");
        newUsername = inputReader.nextLine();
        while (newUsername.isBlank() || hasDupeUsername(newUsername)) { 
            if (newUsername.isBlank()) {
                System.out.println("Username cannot be empty.");
            }else{
                System.out.println("Username is already taken.");
            }
            System.out.print("Enter new username: ");
            newUsername = inputReader.nextLine();
        }

        this.user.setUsername(newUsername);
        System.out.println("Username updated!");
    }
/**
 * Shows all cars or opens the filter menu.
 */
    public void browseCars(){
        String menu = 
            """
            BROWSE CARS

            [1] ---------------------- Display Cars
            [2] ---------------------- Filter Cars
            """;

        switch(optionHandler(menu, 2)){
            case 1:
                displayCars();
                log.writeToLog("Customer " + user.getUsername() + " viewed all cars.");
                break;
            case 2:
                filterCars();
                break;
        }
    }
/**
 * Filters cars by ID, type, condition, or price range.
 */
    public void filterCars(){
        String menu = 
        """
        Choose search criteria: 

            [1] ---------------------- ID
            [2] ---------------------- Car Type
            [3] ---------------------- Condition
            [4] ---------------------- Price
        """;
        String criterion;


        switch (optionHandler(menu, 4)) {
            case 1:      
                int idCriterion;
                try {
                    System.out.print("Enter ID: ");
                    criterion = inputReader.nextLine();
                    idCriterion = Integer.parseInt(criterion);

                } catch (NumberFormatException e){
                    System.out.println("Mismatched input. Returning...");
                    break;
                }

                Car result = carById(idCriterion);

                if (result != null) {
                    result.displayCar();
                } else {
                    System.out.println("Car not found.");
                }
                log.writeToLog("Customer " + user.getUsername() + " searched for Car "+criterion+".");

                break;
            case 2:
                submenuCarByType();
                break;
            case 3:
                submenuCarByCondition();
                break;
            case 4: 
                double priceCriterion;
                boolean found = false;

                try {
                    System.out.print("Enter price: ");
                    criterion = inputReader.nextLine();
                    
                    priceCriterion = Double.parseDouble(criterion);
                } catch (NumberFormatException e){
                    System.out.println("Mismatched input. Returning...");
                    return;
                }

                for (int x = 0; x < carDataArray.length; x++){
                    if (carDataArray[x] != null && Math.abs(carDataArray[x].getPrice() - priceCriterion) <= 5000) {
                        carDataArray[x].displayCar();
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Car not found.");
                }

                log.writeToLog("Customer " + user.getUsername() + " searched for cars of price"+priceCriterion+".");
                break;
        }
    }

/**
 * Purchases a car, applies discount, checks funds, and creates an invoice.
 */
    public void purchaseCar(){
        System.out.print("Enter car ID to purchase: ");
        String input = inputReader.nextLine();
        int carID;

        try{
            carID = Integer.parseInt(input);
        }catch(NumberFormatException e){
            System.out.println("Invalid car ID.");
            return;
        }

        Car car = carById(carID);
        if (car == null){
            System.out.println("Car not found.");
            return;
        }

        if (car.getCarsAvailable() <= 0){
            System.out.println("This car is currently out of stock.");
            return;
        }

        Customer customer = (Customer) user;
        Invoice invoice = new Invoice(invoices.size() + 1, customer, car);
        if(customer.getMoneyAvailable() < invoice.getFinalPrice()){
            try{
                throw new InsufficientFundsException("Not enough money to purchase this car.");
            }catch(InsufficientFundsException e){
                System.out.println(e.getMessage());
            }
            return;
        }

        // Updates customers balance, pruchase count, and inventory
        customer.setMoneyAvailable(customer.getMoneyAvailable() - invoice.getFinalPrice());
        customer.setCarsPurchased(customer.getCarsPurchased() + 1);
        car.setCarsAvailable(car.getCarsAvailable() - 1);

        // Updates the invoice and saves it
        invoices.add(invoice);
        saveUsers();
        saveCars();
        System.out.println("\nCar purchased successfully");
        log.writeToLog("Customer " + user.getUsername() + " purchased Car "+input+".");
        invoice.displayInvoice();
    }
    
/**
 * Shows every invoice belonging to the logged-in customer.
 */
    public void viewInvoices(){
    boolean found = false;

    // Looks through the invoices and checks for the customer
    for(Invoice invoice : invoices){
        if(invoice.getCustomer().getUsername().equals(user.getUsername())){
            invoice.displayInvoice();
            found = true;
        }
    }
    if(!found){
        System.out.println("You do not have any invoices yet.");
    }

    log.writeToLog("Customer " + user.getUsername() + " viewed their invoices.");
}

/**
 * Returns a previously purchased car and issues a refund.
 */
public void returnCar() {
    System.out.print("Enter the car ID you want to return: ");
    String input = inputReader.nextLine();
    int carID;
    // Checks if their ID is correct
    try{
        carID = Integer.parseInt(input);
    }catch(NumberFormatException e){
        System.out.println("Invalid car ID.");
        return;
    }
    Customer customer = (Customer) user;
    Invoice foundInvoice = null;

    // Find an invoice for this customer and car
    for(Invoice invoice : invoices){
        if(invoice.getCustomer().getUsername().equals(customer.getUsername()) && invoice.getCar().getId() == carID && !invoice.isReturned()){
            foundInvoice = invoice;
            break;
        }
    }

    if(foundInvoice == null){
        System.out.println("No unreturned purchase found for that car ID.");
        return;
    }

    // Refund the full amount paid
    customer.setMoneyAvailable(customer.getMoneyAvailable() + foundInvoice.getFinalPrice());

    // Update the customer's purchase count
    customer.setCarsPurchased(customer.getCarsPurchased() - 1);

    // Put the car back into inventory
    Car car = foundInvoice.getCar();
    car.setCarsAvailable(car.getCarsAvailable() + 1);

    // Mark the invoice as returned
    foundInvoice.markReturned();
    saveUsers();
    saveCars();
    System.out.println("\nCar returned successfully!");
    System.out.printf("Refund: $%.2f%n", foundInvoice.getFinalPrice());
    System.out.printf("New balance: $%.2f%n", customer.getMoneyAvailable());
    log.writeToLog("Customer " + user.getUsername() + " returned Car "+input+".");
}



    // Lets customers select a car by its type and then shows mathcing cars.
    public void submenuCarByType(){
        String menu = 
        """
            Choose search criteria: 
                            
            [1] ---------------------- Hatchback
            [2] ---------------------- Pickup
            [3] ---------------------- Sedan
            [4] ---------------------- SUV
        """;
        String typeIn = "Placeholder";

        switch (optionHandler(menu, 4)){
            case 1:
                typeIn = "Hatchback";
                break;
            case 2:
                typeIn = "Pickup";
                break;
            case 3:
                typeIn = "Sedan";
                break;
            case 4:
                typeIn = "SUV";
                
                break;
        }
        log.writeToLog("Customer " + user.getUsername() + " searched for "+typeIn+"s.");
        if (!printCarByType(typeIn)){
            System.out.println("Car not found.");
        }
    }/**
 * Sub-menu that lets the user filter cars by condition (New/Used).
 */
    public void submenuCarByCondition(){
        String menu = 
        """
            Choose search criteria: 
                            
            [1] ---------------------- New
            [2] ---------------------- Used
        """;
        String conditionIn = "Placeholder";

        switch (optionHandler(menu, 2)){
            case 1:
                conditionIn = "New";
                break;
            case 2:
                conditionIn = "Used";
                break;
        }
        log.writeToLog("Customer " + user.getUsername() + " searched for "+conditionIn+" Cars.");
        if(!printCarByCondition(conditionIn)){
            System.out.println("Car not found.");
        }

    }
    

   /**
 * Finds and returns a car by its ID.
 * @param idIn the car ID to search for
 * @return the matching Car, or null if not found
 */
    public Car carById(int idIn){
        for(int x = 0; x < carDataArray.length; x++){
            if (carDataArray[x] != null && carDataArray[x].id == idIn) {
                return carDataArray[x];
            }
        }
        return null;
    }

/**
 * Prints all cars of the given type and returns whether any were found.
 */
    public boolean printCarByType(String carTypeIn){
        boolean found = false;

        for(int x = 0; x < carDataArray.length; x++){
            if(carDataArray[x] != null && carDataArray[x].getCarType().equalsIgnoreCase(carTypeIn)){
                carDataArray[x].displayCar();
                found = true;
            }
        }
        return found;
    }
/**
 * Prints all cars matching the given condition and returns whether any were found.
 */
    public boolean printCarByCondition(String conditionIn) {
        boolean found = false;

        for(int x = 0; x < carDataArray.length; x++){
            if(carDataArray[x] != null && carDataArray[x].getCondition().equalsIgnoreCase(conditionIn)){
                carDataArray[x].displayCar();
                found = true;
            }
        }
        return found;
    }

/**
 * Prints all cars whose price is less than or equal to the given value.
 */
    public boolean printCarByPrice(double priceIn){
        boolean found = false;
        for(int x = 0; x < carDataArray.length; x++){
            if(carDataArray[x] != null && carDataArray[x].getPrice() <= priceIn){
                carDataArray[x].displayCar();
                found = true;
            }
        }
        return found;
    }

}
