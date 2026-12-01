import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
    

public class Login {
    private Scanner inputReader;
    private User[] userDataArray;

    public Login(Scanner inputReader, User[] userDataArray, Car[] carDataArray){
        this.inputReader = inputReader;
        this.userDataArray = userDataArray;
    }
    /**
 * Displays the main menu and handles login, registration, or exit.
 * @return the authenticated User, or null on exit
 */
    public User supermenu(){
        User user;
        String menu =
        """
        ===============================================
        MAIN MENU
                                   
        [1] --- Existing User? --- LOG IN
        [2] ------ New User? ----- REGISTER
        [3] ---------------------- EXIT
        """;

        while (true){
            switch (optionHandler(menu, 3)) {
                case 1:
                    user = actionLogin();
                    if (user!=null) return user;
                    break;
                case 2:
                    System.out.println("Welcome, new user!");
                    actionRegister();
                    break;
                case 3:
                    System.out.println("Thank you for using Miner Cars Dealership!");
                    return null;
            }
        }
    };

/**
 * Prompts for username and password and returns the matching User.
 * @return the authenticated User, or null if credentials are invalid
 */
    public User actionLogin() {
        System.out.print("Username: ");
        String username = inputReader.nextLine();
        System.out.print("Password: ");
        String password = inputReader.nextLine();
        for (User u : userDataArray) {
            if (u != null && u.getUsername().equals(username) && u.checkPassword(password)) {
                System.out.println("\nWelcome, "+username+"!");
                return u;
            }
        }
        System.out.println("\nIncorrect credentials. Please try again.");
        return null;
    }

    public void actionRegister(){
        String firstNameIn;
        String lastNameIn;
        String usernameIn;
        String passwordIn;
        String moneyAvailableIn;
        String membershipIn;
        Double moneyAvailableDouble;
        boolean membershipBool;
        
        System.out.print("\nEnter your first name: ");
        firstNameIn = inputReader.nextLine();

        System.out.print("\nEnter your last name: ");
        lastNameIn = inputReader.nextLine();

        System.out.print("\nEnter your username: ");
        usernameIn = inputReader.nextLine();
            while (hasDupeUsername(usernameIn)){
                System.out.print("\nThis username is taken!");
                System.out.print("\nEnter your username: ");
                usernameIn = inputReader.nextLine();
        }

        System.out.print("\nEnter your password: ");
        passwordIn = inputReader.nextLine();

        System.out.print("\nWhat's your budget? ");
        moneyAvailableIn = inputReader.nextLine();
        try {
            moneyAvailableDouble = Double.valueOf(moneyAvailableIn);
        } catch (NumberFormatException e) {
            System.out.println("\nInput not recognized. Please try again!");
            return;
        }

        System.out.print("\nDo you have a membership with us? (TRUE/FALSE) ");
        membershipIn = inputReader.nextLine().toUpperCase();
        while (!(membershipIn.equals("TRUE") || membershipIn.equals("FALSE"))) {
            System.out.println("Please enter TRUE or FALSE!");
            System.out.print("\nDo you have a membership with us? (TRUE/FALSE) ");
            membershipIn = inputReader.nextLine().toUpperCase();
        }

        membershipBool = membershipIn.equals("TRUE");

        addCustomer(firstNameIn, lastNameIn, usernameIn, passwordIn, moneyAvailableDouble, membershipBool);

        System.out.println("New customer "+usernameIn+" registered!");

    };

    public int optionHandler(String menu, int max){
        System.out.println(menu);
        System.out.print("Option: ");

        String input = inputReader.nextLine();
        int option;

        try{
            option = Integer.parseInt(input);

            if (option < 1 || option > max) {
                System.out.println("Invalid option. Please try again.");
                return 0;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid option. Please try again.");
            return 0;
        }

        return option;
    }
    
    public boolean hasDupeUsername(String usernameIn){
        for (User u : this.userDataArray) {
            if (u != null && u.username.equals(usernameIn)) {
                return true;
            }
        }
        return false;
    }
    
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
        saveUsers();

    }
    
    public void saveUsers(){
        try (FileWriter writer = new FileWriter("user_data.csv")) {
            writer.write("ID,First Name,Last Name,Money Available,Cars Purchased,MinerCars Membership,Username,Password,User Type\n");
            for (User u : this.userDataArray) {
                if (u == null) continue;

                if (u instanceof Customer) {
                    Customer c = (Customer) u;
                    writer.write(c.getId() + "," +
                                c.getFirstName() + "," +
                                c.getLastName() + "," +
                                c.getMoneyAvailable() + "," +
                                c.getCarsPurchased() + "," +
                                (c.hasMembership() ? "TRUE" : "FALSE") + "," +
                                c.getUsername() + "," +
                                c.getPassword() + "," +
                                "Customer\n");
                } else { 
                    writer.write(u.getId() + "," +
                                u.getFirstName() + "," +
                                u.getLastName() + "," +
                                ",,," +
                                u.getUsername() + "," +
                                u.getPassword() + "," +
                                "Admin\n");
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to save users: " + e.getMessage());
        }
    } 
}
