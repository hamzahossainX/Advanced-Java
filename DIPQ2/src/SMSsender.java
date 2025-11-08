public class SMSsender implements MassageSender{
    @Override
    public void send(String message) {
        System.out.println("Sending SMS"+message);
    }
}
