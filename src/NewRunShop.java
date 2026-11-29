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
        File userDataCsv = new File("car_data.csv");
        if (!userDataCsv.exists()) {
            return null;
        }
        User[] userDataArray = new User[linesInFile(userDataCsv)];
        return userDataArray;
    }

    public static Car[] loadCars(){
        File carDataCsv = new File("car_data.csv");
        String[] parts;
        int count = 0;
        if (!carDataCsv.exists()) {
            return null;
        }
        Car[] carDataArray = new Car[linesInFile(carDataCsv)];
        try (Scanner fileReader = new Scanner(carDataCsv)) {
            if (fileReader.hasNextLine()) fileReader.nextLine(); // skip header
            while (fileReader.hasNextLine()){
                String line = fileReader.nextLine().trim();
                if (line.isEmpty()) continue;
                parts = line.split(",");
                if (parts.length < 12) continue; // malformed line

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


                    switch (carType) {
                        case "Sedan":
                        carDataArray[count] = new Sedan(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn);
                        break;
                        case "SUV":
                        carDataArray[count] = new SUV(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn);
                        break;
                        case "Pickup":
                        carDataArray[count] = new Pickup(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn);
                        break;
                        case "Hatchback":
                        carDataArray[count] = new Hatchback(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn);
                        break;
                        default:
                        carDataArray[count] = new Sedan(idIn, modelIn, conditionIn, colorIn, capacityIn, mileageIn, fuelTypeIn, transmissionIn, vinIn, priceIn, carsAvailableIn);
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
