package JavaAssignment2;
import java.util.*;
import java.time.*;

public class Tariff {
	private Map<String, Double> rates;

    public Tariff() {
        rates = new HashMap<>();
        rates.put("Car", 20.0);
        rates.put("Bike", 10.0);
        rates.put("Truck", 50.0);
    }

    public double getRate(String vehicleType) {
        return rates.getOrDefault(vehicleType, 20.0);
    }
}
