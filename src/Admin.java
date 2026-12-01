/**
 * Represents an administrator.
 */
public class Admin extends User{
    public Admin(int id, String firstName, String lastName, String username, String password){
        super(id, firstName, lastName, username, password);
    }

    @Override
    /**
 * Returns "Admin".
 */
    public String getType(){
        return "Admin";
    }

    @Override
    /**
 * Prints the admin’s profile information.
 */
    public void displayProfile(){
        System.out.println("[][][] ADMIN PROFILE [][][]");
        System.out.println("ID: " + id);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("User Type: Admin\n");
    }
}
