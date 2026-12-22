/*
Name: Basky Somaila
Student ID: 22484674
Question 2: Inheritance
*/

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Legon to Madina"),
            new Taxi("GT-5678-24", 10.0, true),
            new IntercityBus("AS-2345-24", 45, 20.0, "STC"),
            new VipBus("GR-9876-24", 50, 20.0, "VIP", true)
        };

        System.out.println("=== TRANSPORT FARE TEST ===");

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println();
        }
    }
}