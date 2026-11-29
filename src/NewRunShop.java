import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class NewRunShop {
    public static void main(String[] args){}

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

    public static User[] loadUsers(){
        return null;
    }

    public static Car[] loadCars(){
        return null;
    }
    
}
