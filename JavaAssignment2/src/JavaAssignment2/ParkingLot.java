package JavaAssignment2;
import java.util.*;
import java.time.*;

public class ParkingLot {
	 private int lotId;
	    private List<ParkingSpot> spots;

	    public ParkingLot(int lotId) {
	        this.lotId = lotId;
	        spots = new ArrayList<>();
	    }

	    public void configureLot(int numSpots) {
	        for (int i = 1; i <= numSpots; i++) {
	            spots.add(new ParkingSpot(i, "General"));
	        }
	    }

	    public ParkingSpot getAvailableSpot() {
	        for (ParkingSpot spot : spots) {
	            if (!spot.isOccupied()) {
	                return spot;
	            }
	        }
	        return null;
	    }

	    public void displayOccupancy() {
	        System.out.println("\nParking Lot Occupancy:");
	        for (ParkingSpot spot : spots) {
	            System.out.println("Spot " + spot.getSpotId() + " - " + (spot.isOccupied() ? "Occupied" : "Available"));
	        }
	    }
	}

