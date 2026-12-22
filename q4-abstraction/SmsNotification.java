/*
Name: Basky Somaila
Student ID: 22484674
Question 4: Abstraction
*/

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int messageLength = getMessage().length();
        int numberOfParts = (messageLength + 159) / 160;

        return numberOfParts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime
                + " to " + getRecipient();
    }
}
