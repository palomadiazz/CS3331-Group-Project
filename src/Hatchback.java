/**
 * Hatchback car type.
 */
public class Hatchback extends Car{
    public Hatchback(int id, String model, String condition, String color, int capacity, int mileage, String fuelType, String transmission, String vin, double price, int carsAvailable, boolean hasTurbo, int year){
        super(id, model, condition, color, capacity, mileage, fuelType, transmission, vin, price, carsAvailable, hasTurbo, year);
    }

    @Override
     /** @return "Hatchback" */
    public String getCarType(){
        return "Hatchback";
    }
}
