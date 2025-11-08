public class PaymentServiceClass {
    private PaymentProcessor proccesor;

    public PaymentServiceClass(PaymentProcessor proccesor) {

        this.proccesor = proccesor;
    }
    public void makePayment(double amount){
        proccesor.pay(amount);
    }
}
