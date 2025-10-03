package JavaAssignment2;
import java.util.*;
import java.time.*;

public class ParkingGarageApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(1);
        lot.configureLot(5); // Configure 5 spots
        Tariff tariff = new Tariff();
        Map<String, Ticket> activeTickets = new HashMap<>();
        ExitGate exitGate = new ExitGate();

        while (true) {
            System.out.println("\n--- Parking Garage Menu ---");
            System.out.println("1. Vehicle Entry (Issue Ticket)");
            System.out.println("2. Vehicle Exit (Pay & Exit)");
            System.out.println("3. Display Occupancy");
            System.out.println("4. Exit System");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    String vid = sc.nextLine();
                    System.out.print("Enter Vehicle Type (Car/Bike/Truck): ");
                    String type = sc.nextLine();

                    Vehicle vehicle;
                    if (type.equalsIgnoreCase("Car")) vehicle = new Car(vid);
                    else if (type.equalsIgnoreCase("Bike")) vehicle = new Bike(vid);
                    else vehicle = new Truck(vid);

                    ParkingSpot spot = lot.getAvailableSpot();
                    if (spot == null) {
                        System.out.println("No available spots.");
                        break;
                    }
                    spot.assignVehicle(vehicle);
                    Ticket ticket = new Ticket(vehicle, spot);
                    activeTickets.put(ticket.getTicketId(), ticket);

                    System.out.println("Ticket Issued: " + ticket.getTicketId());
                    System.out.println("Entry Time: " + ticket.getEntryTime());
                    System.out.println("Spot Number: " + spot.getSpotId());
                    break;

                case 2:
                    System.out.print("Enter Ticket ID: ");
                    String tid = sc.nextLine();
                    Ticket t = activeTickets.get(tid);
                    if (t == null) {
                        System.out.println("Invalid Ticket ID.");
                        break;
                    }
                    t.setExitTime(LocalDateTime.now());
                    double fee = t.calculateFee(tariff);
                    System.out.println("Parking Fee: ₹" + fee);

                    Payment payment = new Payment(fee);
                    if (payment.processPayment()) {
                        exitGate.allowExit(t, payment);
                        activeTickets.remove(tid);
                    }
                    break;

                case 3:
                    lot.displayOccupancy();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
