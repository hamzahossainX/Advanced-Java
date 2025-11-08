public class EmailSender implements MassageSender{
    @Override
    public void send(String message) {
           System.out.println("Sending email"+message);
    }
}
