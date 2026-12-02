/**
 * SUV car type.
 */
public class SUV extends Car{
    public SUV(int id, String model, String condition, String color, int capacity, int mileage, String fuelType, String transmission, String vin, double price, int carsAvailable, boolean hasTurbo, int year){
        super(id, model, condition, color, capacity, mileage, fuelType, transmission, vin, price, carsAvailable, hasTurbo, year);
    }

    @Override
     /** @return "SUV" */
    public String getCarType(){
        return "SUV";
    }
}
