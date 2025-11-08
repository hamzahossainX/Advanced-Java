public class Notification {

    private MassageSender sender;

    public Notification(MassageSender sender) {
        this.sender = sender;
    }
    public void sendMessge(String massage)
    {
        sender.send(massage);
    }
}
