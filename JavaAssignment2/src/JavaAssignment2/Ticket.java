package JavaAssignment2;
import java.util.*;
import java.time.*;

public class Ticket {
	private static int counter = 1;
    private String ticketId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Vehicle vehicle;
    private ParkingSpot spot;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId = "T" + counter++;
        this.entryTime = LocalDateTime.now();
        this.vehicle = vehicle;
        this.spot = spot;
    }

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public double calculateFee(Tariff tariff) {
        Duration duration = Duration.between(entryTime, exitTime != null ? exitTime : LocalDateTime.now());
        double hours = Math.ceil(duration.toMinutes() / 60.0);
        return hours * vehicle.getTariffRate(tariff);
    }
}
