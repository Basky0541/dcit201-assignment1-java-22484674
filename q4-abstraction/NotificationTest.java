/*
Name: Basky Somaila
Student ID: 22484674
Question 4: Abstraction
*/

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable is ready."));

        String longMessage =
                "Important faculty announcement. ".repeat(6);

        service.add(new SmsNotification(
                "0559876543", longMessage));

        service.add(new EmailNotification(
                "student@ug.edu.gh",
                "Your examination results are available."));

        service.add(new PushNotification(
                "tok_123456789",
                "You have a new faculty notification."));

        service.add(new SmsNotification(
                "12345",
                "Invalid phone number test."));

        System.out.println("=== NOTIFICATION TEST ===");

        double totalCost = service.sendAll();

        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        System.out.println("=== SCHEDULED NOTIFICATIONS ===");

        service.scheduleAll("2026-12-25 10:00");
    }
}