public class PaypalPayment implements PaymentProcessor{
    @Override
    public void pay(double amount) {
           System.out.println("Paypal payment"+amount);
    }
}
