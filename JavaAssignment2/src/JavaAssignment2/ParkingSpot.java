package JavaAssignment2;
import java.util.*;
import java.time.*;

public class ParkingSpot {
	private int spotId;
    private String spotType;
    private boolean occupied;
    private Vehicle currentVehicle;

    public ParkingSpot(int spotId, String spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.occupied = false;
    }

    public int getSpotId() {
        return spotId;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void assignVehicle(Vehicle vehicle) {
        if (!occupied) {
            this.currentVehicle = vehicle;
            occupied = true;
        }
    }

    public void freeSpot() {
        this.currentVehicle = null;
        occupied = false;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }
}

