package JavaAssignment2;
import java.util.*;
import java.time.*;

public class Car extends Vehicle {
	public Car(String vehicleId) {
        super(vehicleId, "Car");
    }

    @Override
    public double getTariffRate(Tariff tariff) {
        return tariff.getRate(getType());
    }
}

