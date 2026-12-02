import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * Main application entry point.
 */
public class RunShop {
/**
 * Loads data and starts the login loop.
 */
    public static void main(String[] args){
        File userDataCsv = new File("user_data.csv");
        File carDataCsv = new File("car_data.csv");
        Scanner inputReader = new Scanner(System.in);
        User[] userDataArray;
        Car[] carDataArray;

        if (checkUserInOrder(userDataCsv)) {
            userDataArray = loadUsers(userDataCsv);
        }else{
            userDataArray = unscrambleUsers(userDataCsv);
        }
        if (checkCarInOrder(carDataCsv)) {
            carDataArray = loadCars(carDataCsv);
        }else{
            carDataArray = unscrambleCars(carDataCsv);
        }
        
        File logFile = new File("log.txt");
        Log log = new Log(logFile);

        User currentUser;
        CustomerInterface currentCustomerInterface;
        AdminInterface currentAdminInterface;

        if (userDataArray == null || carDataArray == null){
            System.out.println("RunShop: CSVs not found.");
            return;
        }


        Login login = new Login(inputReader, userDataArray, carDataArray, log);

        currentUser = login.supermenu();
        while (currentUser != null) { 
            if (currentUser.getType().equals("Customer")){
                currentCustomerInterface = new CustomerInterface(inputReader, userDataArray, carDataArray, (Customer) currentUser, userDataCsv, carDataCsv, log);
                currentCustomerInterface.supermenu();
            } else if (currentUser.getType().equals("Admin")){
                currentAdminInterface = new AdminInterface(inputReader, userDataArray, carDataArray, (Admin) currentUser, userDataCsv, carDataCsv, log);
                currentAdminInterface.supermenu();
            }
            currentUser = login.supermenu();
        }

    }
/**
 * Counts lines in a file.
 */
    public static int linesInFile(File file){
        
        try{
            int count;
            try (Scanner fileReader = new Scanner(file)) {
                count = 0;
                while (fileReader.hasNextLine()) {
                    count++;
                    fileReader.nextLine();
                }
            }
            return count;
        } catch (FileNotFoundException e) {
            return -1;
        }
    }
/**
 * Checks if the given user CSV is in order.
 */
    public static boolean checkUserInOrder(File file){
        try (Scanner fileReader = new Scanner(file)) {
            if (fileReader.hasNextLine()){
                return fileReader.nextLine().equals("ID,First Name,Last Name,Money Available,Cars Purchased,MinerCars Membership,Username,Password,User Type");
            }
        } catch (FileNotFoundException e){
        }
        return false;
    }
/**
 * Checks if the given car CSV is in order.
 */
    public static boolean checkCarInOrder(File file){
        try (Scanner fileReader = new Scanner(file)) {
            if (fileReader.hasNextLine()){
                return fileReader.nextLine().equals("ID,Car Type,Model,Condition,Color,Capacity,Mileage,Fuel Type,Transmission,VIN,Price,Cars Available,Has Turbo,Year");
            }
        } catch (FileNotFoundException e){
        }
        return false;
    }
    /**
 * Loads users from CSV.
 */
    public static User[] loadUsers(File file){
        String[] parts;
        int count = 0;
        if (!file.exists()) {
            return null;
        }
        User[] userDataArray = new User[linesInFile(file)];

        try (Scanner fileReader = new Scanner(file)) {
            if (fileReader.hasNextLine()) fileReader.nextLine(); // skip header


            while (fileReader.hasNextLine()) {
            String line = fileReader.nextLine().trim();
            if (line.isEmpty()) continue;


            parts = line.split(",");
            if (parts.length < 9) continue; // malformed line


            try{
                int idIn = Integer.parseInt(parts[0].trim());
                String firstNameIn = parts[1].trim();
                String lastNameIn = parts[2].trim();
                double moneyAvailableIn = 0;
                if (!parts[3].trim().isEmpty()){
                    moneyAvailableIn = Double.parseDouble(parts[3].trim());
                }
                int carsPurchasedIn = 0;
                if (!parts[4].trim().isEmpty()){
                    carsPurchasedIn = Integer.parseInt(parts[4].trim());
                }
                boolean membershipIn = false;
                if (!parts[5].trim().isEmpty()){
                    membershipIn = parts[5].trim().equalsIgnoreCase("TRUE");
                }
                String usernameIn = parts[6].trim();
                String passwordIn = parts[7].trim();
                String userType = parts[8].trim();
                if (userType.equalsIgnoreCase("Customer")) {
                userDataArray[count] = new Customer(idIn, firstNameIn, lastNameIn, usernameIn, passwordIn, moneyAvailableIn, carsPurchasedIn, membershipIn);
                } else {
                userDataArray[count] = new Admin(idIn, firstNameIn, lastNameIn, usernameIn, passwordIn);
                }
                count++;
            } catch (NumberFormatException e) {
                System.out.println("Skipping bad user line: " + line);
            }
            }
        } catch (FileNotFoundException e) {
            return null;
        }


    return userDataArray;
    }
/**
 * Loads cars from CSV.
 */
    public static Car[] loadCars(File file){
        String[] parts;
        int count = 0;
        if (!file.exists()) {
            return null;
        }
        Car[] carDataArray = new Car[linesInFile(file)];
        try (Scanner fileReader = new Scanner(file)) {
            if (fileReader.hasNextLine()) fileReader.nextLine(); // skip header
            while (fileReader.hasNextLine()){
                String line = fileReader.nextLine().trim();
                if (line.isEmpty()) continue;
                parts = line.split(",");
                if (parts.length < 14) continue; // malformed line

                try{
                    int idIn = Integer.parseInt(parts[0].trim());
                    String carType = parts[1].trim();
                    String modelIn = parts[2].trim();
                    String conditionIn = parts[3].trim();
                    String colorIn = parts[4].trim();
                    int capacityIn = Integer.parseInt(parts[5].trim());
                    int mileageIn = Integer.parseInt(parts[6].trim());
                    String fuelTypeIn = parts[7].trim();
                    String transmissionIn = parts[8].trim();
                    String vinIn = parts[9].trim();
                    double priceIn = Double.parseDouble(parts[10].trim());
                    int carsAvailableIn = Integer.parseInt(parts[11].trim());
                    boolean hasTurboIn = parts[12].trim().equals("Yes");
                    int yearIn = Integer.parseInt(parts[13].trim());


                    switch (carType) {
                        case "Sedan":
                        carDataArray[count] = new Sedan(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        case "SUV":
                        carDataArray[count] = new SUV(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        case "Pickup":
                        carDataArray[count] = new Pickup(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        case "Hatchback":
                        carDataArray[count] = new Hatchback(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        default:
                        carDataArray[count] = new Sedan(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                    }
                    count++;
                } catch (NumberFormatException e) {
                    System.out.println("Skipping bad car line: " + line);
                }
            }
        } catch (FileNotFoundException e){
            return null;
        }

        return carDataArray;
    }

    /**
 * Attempts to load users from a possibly scrambled CSV format.
 */
    public static User[] unscrambleUsers(File file){
        String[] parts;
        int count = 0;
        if (!file.exists()) {
            return null;
        }
        User[] userDataArray = new User[linesInFile(file)];

        try (Scanner fileReader = new Scanner(file)) {
            if (fileReader.hasNextLine()) fileReader.nextLine(); // skip header


            while (fileReader.hasNextLine()) {
            String line = fileReader.nextLine().trim();
            if (line.isEmpty()) continue;


            parts = line.split(",");
            if (parts.length < 8){
                continue; // malformed line
            } 


            try{
                int idIn = Integer.parseInt(parts[3].trim());
                String firstNameIn = parts[5].trim();
                String lastNameIn = parts[2].trim();
                double moneyAvailableIn = 0;
                if (!parts[0].trim().isEmpty()){
                    moneyAvailableIn = Double.parseDouble(parts[3].trim());
                }
                int carsPurchasedIn = 0;
                if (!parts[4].trim().isEmpty()){
                    carsPurchasedIn = Integer.parseInt(parts[4].trim());
                }
                boolean membershipIn = false;
                if (parts.length == 9 && !parts[8].trim().isEmpty()){
                    membershipIn = parts[5].trim().equalsIgnoreCase("TRUE");
                }
                String usernameIn = parts[7].trim();
                String passwordIn = parts[1].trim();
                String userType = parts[6].trim();
                if (userType.equalsIgnoreCase("Customer")) {
                userDataArray[count] = new Customer(idIn, firstNameIn, lastNameIn, usernameIn, passwordIn, moneyAvailableIn, carsPurchasedIn, membershipIn);
                } else {
                userDataArray[count] = new Admin(idIn, firstNameIn, lastNameIn, usernameIn, passwordIn);
                }
                
                count++;
            } catch (NumberFormatException e) {
                System.out.println("Skipping bad user line: " + line);
            }
            }
        } catch (FileNotFoundException e) {
            return null;
        }


    return userDataArray;
    }
/**
 * Attempts to load cars from a possibly scrambled CSV format.
 */
    public static Car[] unscrambleCars(File file){
        String[] parts;
        int count = 0;
        if (!file.exists()) {
            return null;
        }
        Car[] carDataArray = new Car[linesInFile(file)];
        try (Scanner fileReader = new Scanner(file)) {
            if (fileReader.hasNextLine()) fileReader.nextLine(); // skip header
            while (fileReader.hasNextLine()){
                String line = fileReader.nextLine().trim();
                if (line.isEmpty()) continue;
                parts = line.split(",");
                if (parts.length < 14) continue; // malformed line

                try{
                    int idIn = Integer.parseInt(parts[5].trim());
                    String carType = parts[1].trim();
                    String modelIn = parts[12].trim();
                    String conditionIn = parts[3].trim();
                    String colorIn = parts[4].trim();
                    int capacityIn = Integer.parseInt(parts[0].trim());
                    int mileageIn = Integer.parseInt(parts[7].trim());
                    String fuelTypeIn = parts[11].trim();
                    String transmissionIn = parts[9].trim();
                    String vinIn = parts[10].trim();
                    double priceIn = Double.parseDouble(parts[8].trim());
                    int carsAvailableIn = Integer.parseInt(parts[2].trim());
                    boolean hasTurboIn = parts[13].trim().equals("Yes");
                    int yearIn = Integer.parseInt(parts[6].trim());


                    switch (carType) {
                        case "Sedan":
                        carDataArray[count] = new Sedan(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        case "SUV":
                        carDataArray[count] = new SUV(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        case "Pickup":
                        carDataArray[count] = new Pickup(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        case "Hatchback":
                        carDataArray[count] = new Hatchback(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                        default:
                        carDataArray[count] = new Sedan(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn, hasTurboIn, yearIn);
                        break;
                    }
                    count++;
                } catch (NumberFormatException e) {
                    System.out.println("Skipping bad car line: " + line);
                }
            }
        } catch (FileNotFoundException e){
            return null;
        }

        return carDataArray;
    }
    
}
