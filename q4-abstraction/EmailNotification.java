// Name: Sodojie Morrin Damekie  ID: 22481020 Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public String getChannel() { return "Email"; }
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.contains("@") && r.indexOf('.', r.indexOf('@')) != -1;
    }
    @Override
    public double getCost() { return 0; }
    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}