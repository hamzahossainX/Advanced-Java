public class PushNotificationSender implements MassageSender{
    @Override
    public void send(String message) {
        System.out.println("Sending PUSH Notification"+message);
    }
}
