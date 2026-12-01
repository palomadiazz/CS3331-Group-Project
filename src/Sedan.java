/**
 * Sedan car type.
 */
public class Sedan extends Car{
    public Sedan(int id, String model, String condition, String color, int capacity, int mileage, String fuelType, String transmission, String vin, double price, int carsAvailable){
        super(id, model, condition, color, capacity, mileage, fuelType, transmission, vin, price, carsAvailable);
    }

    @Override
     /** @return "Sedan" */
    public String getCarType(){
        return "Sedan";
    }
}
