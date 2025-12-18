package ticket;

import vehicle.Vehicle;
import vehicle.VehicleType;

public class Ticket {

    private Vehicle vehicle;

    public Ticket(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public int calculateFee() {
        VehicleType type = vehicle.getType();

        if (type == VehicleType.CAR) return 50;
        if (type == VehicleType.BIKE) return 30;
        return 100;
    }
}
