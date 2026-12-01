import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 * Handles writing timestamped messages to the log file.
 */
public class Log {
    protected File log;

    public Log(File file){
        this.log = file;
    }
/** @return the current date and time formatted for the log */
    public String getDate(){
        LocalDateTime date = LocalDateTime.now();  
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");  
        
        String formattedDate = date.format(format);  
        return "["+formattedDate+"] ";  
    }
/**
 * Writes a message to the log file with the current date and time.
 * @param in the message to log
 */
    public void writeToLog(String in){
        try {
        FileWriter myWriter = new FileWriter(log, true);
        myWriter.write(getDate()+in+"\n");
        myWriter.close();
        } catch (IOException e) {
        System.out.println("Failed to write to log.");
        }

    }

}
