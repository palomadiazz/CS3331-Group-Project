/**
* Exception thrown when a customer does not have enough money.
* to complete a car purchase.
*/
public class InsufficientFundsException extends Exception {
  public InsufficientFundsException(String message) {
    super(message);
  }
}
