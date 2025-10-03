package JavaAssignment2;
import java.util.*;
import java.time.*;


public abstract class Vehicle {
	private String vehicleId;
    private String type;

    public Vehicle(String vehicleId, String type) {
        this.vehicleId = vehicleId;
        this.type = type;
    }
    public String getVehicleId() {
        return vehicleId;
    }

    public String getType() {
        return type;
    }

    public abstract double getTariffRate(Tariff tariff);
}
