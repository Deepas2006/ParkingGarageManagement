package JavaAssignment2;
import java.util.*;
import java.time.*;

public class Bike extends Vehicle {
	   public Bike(String vehicleId) {
	        super(vehicleId, "Bike");
	    }

	    @Override
	    public double getTariffRate(Tariff tariff) {
	        return tariff.getRate(getType());
	    }
}
