/**
 * Base class for all users (customers and admins).
 */
public class User extends Person{

    protected int id;
    protected String username;
    protected String password;

    /** 
    This constructs a User with the given details:
    unique user ID,
    the user's first name,
    the user's last name,
    the usernma used to login,
    and the password used to login.
    */
    public User(int id, String firstName, String lastName, String username, String password){
        super(firstName, lastName);

        this.id = id;
        this.username = username;
        this.password = password;
    }

    public String getType(){
        return "User";
    }

    public int getId(){
        return id;
    }

    public String getUsername(){
        return username;
    }

    public String getPassword(){
        return password;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public boolean checkPassword(String password){
        return this.password.equals(password);
    }

    public void displayProfile(){
        System.out.println("[][][] USER PROFILE [][][]");
        System.out.println("ID: " + id);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("User Type: User\n");
    }
}
