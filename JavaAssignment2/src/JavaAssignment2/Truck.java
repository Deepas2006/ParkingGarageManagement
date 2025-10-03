package JavaAssignment2;
import java.util.*;
import java.time.*;

public class Truck extends Vehicle{
	public Truck(String vehicleId) {
        super(vehicleId, "Truck");
    }

    @Override
    public double getTariffRate(Tariff tariff) {
        return tariff.getRate(getType());
    }
}

