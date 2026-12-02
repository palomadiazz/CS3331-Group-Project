import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CarShopTests{

    // Test 1: Checks if the car price updates correctly
    @Test
    public void testSetPrice(){
        Sedan car = new Sedan(1, "Chrysler", "Used", "Black", 5, 1000, "Gas", "Automatic", "PD1234", 8000.0, 2, false, 2016);

        car.setPrice(9999.0);

        assertEquals(9999.0, car.getPrice(), 0.01);
    }

    // Test 2: Checks if the number of cars available updates correctly
    @Test
    public void testSetCarsAvailable(){
        Sedan car = new Sedan(1, "Chrysler", "Used", "Black", 5, 1000, "Gas", "Automatic", "PD1234", 8000.0, 2, false, 2016);

        car.setCarsAvailable(5);

        assertEquals(5, car.getCarsAvailable());
    }

    // Test 3: Checks if the correct first name is returned
    @Test
    public void testGetFirstName() {
        Person person = new Person("Paloma", "Diaz");

        assertEquals("Paloma", person.getFirstName());
    }

    // Test 4: Checks if the correct user ID is returned
    @Test
    public void testGetId(){
        User user = new User(1, "Paloma", "Diaz", "pd123", "goodpassword");

        assertEquals(1, user.getId());
    }

    // Test 5: Checks if the invoice calculates the final price correctly with the sales tax
    @Test
    public void testInvoiceTotal(){
        Sedan car = new Sedan(1, "Chrysler", "Used", "Black", 5, 1000, "Gas", "Automatic", "PD1234", 8000.0, 2, false, 2016);

        Customer customer = new Customer(1, "Paloma", "Diaz", "pd123", "goodpassword", 10000.0, 0, false);

        Invoice invoice = new Invoice(1, customer, car);

        assertEquals(8500.0, invoice.getFinalPrice(), 0.01);
    }

    // Test 6: Checks if the code stops users from entering a negative car price
    @Test
    public void testNegativePrice() {
        Sedan car = new Sedan(1, "Chrysler", "Used", "Black", 5, 1000, "Gas", "Automatic", "PD1234", 8000.0, 2, false, 2016);

        assertThrows(IllegalArgumentException.class, () -> {car.setPrice(-100.0);});
    }
}