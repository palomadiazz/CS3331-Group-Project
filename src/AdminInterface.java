import java.io.File;
import java.util.Scanner;
/**
 * Admin menu controller. Handles all admin operations.
 */
public class AdminInterface extends Interface {

    public AdminInterface(Scanner inputReader, User[] userDataArray, Car[] carDataArray, Admin admin, File userDataCsv, File carDataCsv, Log log) {
        super(inputReader, userDataArray, carDataArray, admin, userDataCsv, carDataCsv, log);
    }
    
    @Override
    /**
 * Runs the main admin menu loop until the admin logs out.
 */
    public void supermenu() {
        User tempUser;
        Car tempCar;
        String menu =
        """
            ===============================================
            ADMIN MENU  
                                    
            [1]  ---------------------- Display Users
            [2]  ---------------------- Search Users
            [3]  ---------------------- Add User
            [4]  ---------------------- Update User
            [5]  ---------------------- Delete User
            [6]  ---------------------- Display Cars
            [7]  ---------------------- Add Car
            [8]  ---------------------- Update Car
            [9]  ---------------------- Delete Car
            [10] ---------------------- Get Revenue
            [11] ---------------------- Log out
        """;

        while (true) { 
            switch (optionHandler(menu, 11)) {
                case 1:
                    displayUsers();
                    log.writeToLog("Admin " + user.getUsername() + " viewed all users.");
                    break;
                case 2:
                    searchUsersHandler();
                    break;
                case 3:
                    addUserHandler();
                    break;
                case 4:
                    tempUser = modifyUserHandler();
                    if (tempUser != null) update(tempUser);
                    break;
                case 5:
                    tempUser = modifyUserHandler();
                    if (tempUser != null) deletionHandler(tempUser);
                    break;
                case 6:
                    displayCars();
                    log.writeToLog("Admin " + user.getUsername() + " viewed all cars.");
                    break;
                case 7:
                    addCarHandler();
                    break;
                case 8:
                    tempCar = modifyCarHandler();
                    if (tempCar != null) update(tempCar);
                    break;
                case 9:
                    tempCar = modifyCarHandler();
                    if (tempCar != null) deletionHandler(tempCar);
                    break;
                case 10:
                    getRevenue();
                    break;
                case 11:
                    log.writeToLog("Admin " + user.getUsername() + " logged out.");
                    System.out.println("Thank you for choosing Miner Car Dealership!");
                    return;
            }

            saveUsers();
            saveCars();
        }
    }
/**
 * Displays every user in the system.
 */
    public void displayUsers(){
        for (User u : userDataArray){
            if (u != null) u.displayProfile();
        }
    }
/**
 * Searches for a user by ID or by partial name/username.
 */
    public void searchUsersHandler(){
        String criterion;
        
        System.out.print("Enter search criteria: ");
        criterion = inputReader.nextLine();

        log.writeToLog("Admin " + user.getUsername() + " searched for User " + criterion + ".");

        try{
            int idCriterion;
            User result;
            idCriterion = Integer.parseInt(criterion.trim());

            result = searchUserById(idCriterion);

            if (result==null){
                System.out.println("User not found.");
            }else{
                result.displayProfile();
            }

        }catch(NumberFormatException e){
            if (!searchUserByString(criterion)){
                System.out.println("User not found.");
            }
        }

    }
/**
 * Returns a User matching the given ID, or null.
 */
    public User searchUserById(int idCriterion){
        for(User u : userDataArray){
            if(u != null && u.id == idCriterion){
                return u;
            }
        }
        return null;
    }
/**
 * Returns a Car matching the given ID, or null.
 */
    public Car searchCarById(int idCriterion){
        for(Car c : carDataArray){
            if(c != null && c.id == idCriterion){
                return c;
            }
        }
        return null;
    }
/**
 * Displays all users whose name or username contains the search text.
 * @return true if any matches were found
 */
    public boolean searchUserByString(String criterion){
        boolean found = false;
        for(User u : userDataArray){
            if (u != null && (u.username.contains(criterion) || u.firstName.contains(criterion)|| u.lastName.contains(criterion))) {
                u.displayProfile();
                found = true;
            }
        }
        return found;
    }
/**
 * Menu to add a new Customer or Admin.
 */
    public void addUserHandler(){
        String menu =
        """
        ADD USER
            [1] ---------------------- New Customer
            [2] ---------------------- New Admin
            [3] ---------------------- Back

        """;

        switch (optionHandler(menu, 3)) {
            case 1:
                addCustomerHandler();
                break;
            case 2:
                addAdminHandler();
                break;
            case 3:
                break; //returns
        }
    }
/**
 * Collects information and creates a new Customer.
 */
    public void addCustomerHandler(){
        String firstNameIn;
        String lastNameIn;
        String usernameIn;
        String passwordIn;
        String moneyAvailableIn;
        String membershipIn;
        Double moneyAvailableDouble;
        boolean membershipBool;
        
        System.out.print("\nEnter customer first name: ");
        firstNameIn = inputReader.nextLine();

        System.out.print("\nEnter customer last name: ");
        lastNameIn = inputReader.nextLine();

        System.out.print("\nEnter customer username: ");
        usernameIn = inputReader.nextLine();
            while (hasDupeUsername(usernameIn)){
                System.out.print("\nThis username is taken!");
                System.out.print("\nEnter customer username: ");
                usernameIn = inputReader.nextLine();
        }

        System.out.print("\nEnter customer password: ");
        passwordIn = inputReader.nextLine();

        System.out.print("\nEnter customer budget: ");
        moneyAvailableIn = inputReader.nextLine();
        try {
            moneyAvailableDouble = Double.valueOf(moneyAvailableIn);
        } catch (NumberFormatException e) {
            System.out.println("\nInput not recognized. Please try again!");
            return;
        }

        System.out.print("\nEnter customer membership status: (TRUE/FALSE) ");
        membershipIn = inputReader.nextLine().toUpperCase();
        while (!(membershipIn.equals("TRUE") || membershipIn.equals("FALSE"))) {
            System.out.println("Please enter TRUE or FALSE!");
            System.out.print("\nEnter customer membership status: (TRUE/FALSE) ");
            membershipIn = inputReader.nextLine().toUpperCase();
        }

        membershipBool = membershipIn.equals("TRUE");

        addCustomer(firstNameIn, lastNameIn, usernameIn, passwordIn, moneyAvailableDouble, membershipBool);

        System.out.println("New customer "+usernameIn+" registered!");
        log.writeToLog("Admin " + user.getUsername() + " added User " + usernameIn + ".");
    }
/**
 * Collects information and creates a new Admin.
 */
    public void addAdminHandler(){
        String firstNameIn;
        String lastNameIn;
        String usernameIn;
        String passwordIn;

        System.out.print("\nEnter admin first name: ");
        firstNameIn = inputReader.nextLine();

        System.out.print("\nEnter admin last name: ");
        lastNameIn = inputReader.nextLine();

        System.out.print("\nEnter admin username: ");
        usernameIn = inputReader.nextLine();
            while (hasDupeUsername(usernameIn)){
                System.out.print("\nThis username is taken!");
                System.out.print("\nEnter admin username: ");
                usernameIn = inputReader.nextLine();
        }

        System.out.print("\nEnter admin password: ");
        passwordIn = inputReader.nextLine();

        addAdmin(firstNameIn, lastNameIn, usernameIn, passwordIn);

        System.out.println("New admin "+usernameIn+" registered!");
        log.writeToLog("Admin " + user.getUsername() + " added Admin " + usernameIn + ".");


    }
/**
 * Asks for a user ID and returns that User for editing or deletion.
 */
    public User modifyUserHandler(){
        int idCriterion;
        User result;

        System.out.print("Enter the User ID you want to modify: ");
        try{
            idCriterion = Integer.parseInt(inputReader.nextLine());
        }catch(NumberFormatException e){
            System.out.println("Input not recognized. Please try again!");
            return null;
        }
        result = searchUserById(idCriterion);

        if (result == null){
            System.out.println("User not found.");
            return null;
        }
        
        return result;
    }
/**
 * Asks for a car ID and returns that Car for editing or deletion.
 */
    public Car modifyCarHandler(){
        int idCriterion;
        Car result;

        System.out.print("Enter the Car ID you want to modify: ");
        try{
            idCriterion = Integer.parseInt(inputReader.nextLine());
        }catch(NumberFormatException e){
            System.out.println("Input not recognized. Please try again!");
            return null;
        }
        result = searchCarById(idCriterion);

        if (result == null){
            System.out.println("Car not found.");
            return null;
        }
        
        return result;
    }
/**
 * Updates first name, last name, username, or password of a user.
 */
    public void update(User toUpdate){
        String menu = 
        """
        UPDATE USER
                                    
        [1]  ---------------------- Update First Name
        [2]  ---------------------- Update Last Name
        [3]  ---------------------- Update Username
        [4]  ---------------------- Update Password
        [5]  ---------------------- Back
        """;

        while (true){
            toUpdate.displayProfile();
            String change = "profile";
            switch (optionHandler(menu, 5)) {
                case 1:
                    System.out.print("Enter new first name: ");
                    toUpdate.setFirstName(inputReader.nextLine());
                    change = "first name";
                    break;
                case 2:
                    System.out.print("Enter new last name: ");
                    toUpdate.setLastName(inputReader.nextLine());
                    change = "last name";
                    break;
                case 3:
                     String usernameIn;

                    System.out.print("\nEnter new username: ");
                    usernameIn = inputReader.nextLine();

                    while (hasDupeUsername(usernameIn)){
                        System.out.print("\nThis username is taken!");
                        System.out.print("\nEnter new username: ");
                        usernameIn = inputReader.nextLine();
                    }

                    toUpdate.setUsername(usernameIn);
                    change = "username";
                    break;
                case 4:
                    System.out.print("Enter new password: ");
                    toUpdate.setPassword(inputReader.nextLine());
                    change = "password";
                    break;
                case 5:
                    return;
            }
            log.writeToLog("Admin " + user.getUsername() + " updated User " + toUpdate.getUsername() + "'s "+change+".");
            System.out.println(toUpdate.getUsername()+" Updated!");
        }
    }
    /**
 * Updates price or stock quantity of a car.
 */
    public void update(Car car){
            double tempPrice;
            int tempAvailable;
            String menu = 
            """
            UPDATE CAR

            [1]  ---------------------- Update Price
            [2]  ---------------------- Update Cars Available
            [3]  ---------------------- Back
            """;

            while (true){
                car.displayCar();
                switch (optionHandler(menu, 3)) {
                    case 1:
                        System.out.print("Enter new price: ");
                        try {
                            tempPrice=Double.parseDouble(inputReader.next());
                            car.setPrice(tempPrice);
                            System.out.println(car.getModel()+" Updated!");
                        } catch (NumberFormatException e) {
                            System.out.println("Input not recognized. Please try again!");
                        }  
                        break;
                    case 2:
                        System.out.print("Enter new availability: ");
                        try {
                            tempAvailable=Integer.parseInt(inputReader.next());
                            car.setCarsAvailable(tempAvailable);
                            System.out.println(car.getModel()+" Updated!");
                        } catch (NumberFormatException e) {
                            System.out.println("Input not recognized. Please try again!");
                        }
                        break;
                    case 3:
                        return;
                }
                log.writeToLog("Admin " + user.getUsername() + " updated Car " + car.getId() + ".");
                
            }
        }
/**
 * Confirms and deletes a user.
 */
    public void deletionHandler(User toDelete){
        System.out.println("Confirm deletion of user "+toDelete.getUsername()+"?");
        String menu =
        """
        [1]  ---------------------- Confirm
        [2]  ---------------------- Cancel
        """;
        switch (optionHandler(menu, 2)) {
            case 1:
                log.writeToLog("Admin "+user.getUsername()+" deleted User "+toDelete.getUsername()+".");
                delete(toDelete);
                System.out.println("User deleted successfully.");
                break;
            case 2:
                System.out.println("Deletion cancelled.");
                break;

        }
    }
/**
 * Confirms and deletes a car.
 */
    public void deletionHandler(Car car){
        System.out.println("Confirm deletion of car "+car.getModel()+"?");
        String menu =
        """
        [1]  ---------------------- Confirm
        [2]  ---------------------- Cancel
        """;
        switch (optionHandler(menu, 2)) {
            case 1:
                log.writeToLog("Admin "+user.getUsername()+" deleted Car "+car.getId()+".");
                delete(car);
                System.out.println("Car deleted successfully.");
                break;
            case 2:
                System.out.println("Deletion cancelled.");
                break;

        }
    }
/**
 * Removes a user from the array.
 */
    public void delete(User user){
        for (int x = 0; x < userDataArray.length; x++){
            if (userDataArray[x]==user){
                userDataArray[x] = null;
                return;
            }
        }
    }
/**
 * Removes a car from the array.
 */
    public void delete(Car car){
        for (int x = 0; x < carDataArray.length; x++){
            if (carDataArray[x]==car){
                carDataArray[x] = null;
                return;
            }
        }
    }
/**
 * Collects all car fields and adds a new car of the chosen type.
 */
    public void addCarHandler(){
        String typeIn = "Placeholder";
        String modelIn;
        String conditionIn;
        String colorIn;
        int capacityIn;
        int mileageIn;
        String fuelTypeIn;
        String transmissionIn;
        String vinIn;
        Double priceIn;
        int carsAvailableIn;
        boolean hasTurboIn;
        int yearIn;

        String stringTemp;

        String menu = 
        """
        SELECT CAR TYPE
        [1]  ---------------------- Hatchback
        [2]  ---------------------- Pickup
        [3]  ---------------------- Sedan
        [4]  ---------------------- SUV
        [5]  ---------------------- Cancel
        """;

        switch (optionHandler(menu, 5)) {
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
            case 5:
                return;
        }
        
        System.out.print("\nEnter car model: ");
        modelIn = inputReader.nextLine();

        System.out.print("\nEnter car condition: ");
        conditionIn = inputReader.nextLine();

        System.out.print("\nEnter car color: ");
        colorIn = inputReader.nextLine();

        System.out.print("\nEnter car capacity: ");
        stringTemp = inputReader.nextLine();
        try {
            capacityIn = Integer.parseInt(stringTemp);
        } catch (NumberFormatException e) {
            System.out.println("\nInput not recognized. Please try again!");
            return;
        }

        System.out.print("\nEnter car mileage: ");
        stringTemp = inputReader.nextLine();
        try {
            mileageIn = Integer.parseInt(stringTemp);
        } catch (NumberFormatException e) {
            System.out.println("\nInput not recognized. Please try again!");
            return;
        }

        System.out.print("\nEnter car fuel type: ");
        fuelTypeIn = inputReader.nextLine();

        System.out.print("\nEnter car transmission: ");
        transmissionIn = inputReader.nextLine();

        System.out.print("\nEnter car VIN: ");
        vinIn = inputReader.nextLine();

        System.out.print("\nEnter car price: ");
        stringTemp = inputReader.nextLine();
        try {
            priceIn = Double.valueOf(stringTemp);
        } catch (NumberFormatException e) {
            System.out.println("\nInput not recognized. Please try again!");
            return;
        }

        System.out.print("\nEnter car availability: ");
        stringTemp = inputReader.nextLine();
        try {
            carsAvailableIn = Integer.parseInt(stringTemp);
        } catch (NumberFormatException e) {
            System.out.println("\nInput not recognized. Please try again!");
            return;
        }

        System.out.print("\nDoes this car have turbo? (TRUE/FALSE) ");
        stringTemp = inputReader.nextLine().toUpperCase();
        while (!(stringTemp.equals("TRUE") || stringTemp.equals("FALSE"))) {
            System.out.println("Please enter TRUE or FALSE!");
            System.out.print("\nDoes this car have turbo? (TRUE/FALSE) ");
            stringTemp = inputReader.nextLine().toUpperCase();
        }

        hasTurboIn = stringTemp.equals("TRUE");

        System.out.print("\nEnter car year: ");
        stringTemp = inputReader.nextLine();
        try {
            yearIn = Integer.parseInt(stringTemp);
        } catch (NumberFormatException e) {
            System.out.println("\nInput not recognized. Please try again!");
            return;
        }

        addCar(typeIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);

        System.out.println("New car "+modelIn+" added!");
        log.writeToLog("Admin " + user.getUsername() + " added Car " + modelIn + ".");
    }
/**
 * Calculates and displays revenue by car ID or car type.
 */
    public void getRevenue(){
        System.out.println("\n[][][] GET REVENUE [][][]");
        System.out.println("[1] Search by Car ID");
        System.out.println("[2] Search by Car Type");
        System.out.print("Option: ");

        String option = inputReader.nextLine();
        int totalSold = 0;
        double totalRevenue = 0;

        // Searches invoices by car ID
        if(option.equals("1")){
            System.out.print("Enter car ID: ");
            String input = inputReader.nextLine();
            int carID;
            try{
                carID = Integer.parseInt(input);
            }catch(NumberFormatException e){
                System.out.println("Invalid car ID.");
                return;
            }

            // Counts the sales and revenue for the car with that ID
            for(Invoice invoice : invoices){
                if(invoice.getCar().getId() == carID && !invoice.isReturned()){
                    totalSold++;
                    totalRevenue += invoice.getFinalPrice();
                }
            }

        // Searches invoices by car type
        }else if(option.equals("2")){
            System.out.print("Enter car type (Sedan, SUV, Pickup, Hatchback): ");
            String carType = inputReader.nextLine();

            // Counts the sales and revenue for the selected car type
            for(Invoice invoice : invoices){
                if(invoice.getCar().getCarType().equalsIgnoreCase(carType)
                        && !invoice.isReturned()){
                    totalSold++;
                    totalRevenue += invoice.getFinalPrice();
                }
            }

        }else{
            System.out.println("Invalid option.");
            return;
        }

        // Displays the total cars sold and revenue
        System.out.println("\n[][][] REVENUE REPORT [][][]");
        System.out.println("Cars Sold: " + totalSold);
        System.out.printf("Total Revenue: $%.2f%n", totalRevenue);

        log.writeToLog("Admin " + user.getUsername() + " checked revenue.");
    }
/**
 * Adds a new Customer to the user array.
 */
    public void addCustomer(String firstName, String lastName, String username, String password, double moneyAvailable, boolean membership){
            User[] newArray = new User[userDataArray.length + 1];
            
            System.arraycopy(userDataArray, 0, newArray, 0, userDataArray.length);

            newArray[this.userDataArray.length] = new Customer(
                this.userDataArray.length + 1, 
                firstName,         
                lastName, 
                username, 
                password, 
                moneyAvailable, 
                0, 
                membership);
            this.userDataArray = newArray;

        }
/**
 * Adds a new Admin to the user array.
 */
    public void addAdmin(String firstName, String lastName, String username, String password){
            User[] newArray = new User[userDataArray.length + 1];
            System.arraycopy(userDataArray, 0, newArray, 0, userDataArray.length);
            newArray[this.userDataArray.length] = new Admin(
                this.userDataArray.length + 1, 
                firstName,         
                lastName, 
                username, 
                password);
            this.userDataArray = newArray;

        }
 /**
 * Adds a new car of the given type to the car array.
 */
    public void addCar(String carType, String model, String condition, String color, int capacity, int mileage, String fuelType, String transmission, String vin, double price, int carsAvailable, boolean hasTurbo, int year){
        Car[] newArray = new Car[carDataArray.length + 1];

        System.arraycopy(carDataArray, 0, newArray, 0, carDataArray.length);

        switch (carType) {
            case "Hatchback":
                newArray[this.carDataArray.length] = new Hatchback(this.carDataArray.length + 1, model, condition, color, capacity, mileage, fuelType, transmission, vin, price, carsAvailable, hasTurbo, year);
                break;
            case "Pickup":
                newArray[this.carDataArray.length] = new Pickup(this.carDataArray.length + 1, model, condition, color, capacity, mileage, fuelType, transmission, vin, price, carsAvailable, hasTurbo, year);
                break;
            case "Sedan":
                newArray[this.carDataArray.length] = new Sedan(this.carDataArray.length + 1, model, condition, color, capacity, mileage, fuelType, transmission, vin, price, carsAvailable, hasTurbo, year);
                break;
            case "SUV":
                newArray[this.carDataArray.length] = new SUV(this.carDataArray.length + 1, model, condition, color, capacity, mileage, fuelType, transmission, vin, price, carsAvailable, hasTurbo, year);
                break;
        }

        this.carDataArray = newArray;
    }
}
