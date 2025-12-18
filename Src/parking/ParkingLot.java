package parking;
import java.util.HashMap;
import java.util.Map;
import ticket.Ticket;
import vehicle.Vehicle;
public class ParkingLot {
    private int capacity;
    private int currentSlot = 1;

    private Map<String, Integer> vehicleSlotMap = new HashMap<>();
    private Map<Integer, Vehicle> slotVehicleMap = new HashMap<>();

    public ParkingLot(int capacity) {
        this.capacity = capacity;
    }

    public void parkVehicle(Vehicle vehicle) {
        if (vehicleSlotMap.size() >= capacity) {
            System.out.println("Parking Lot Full!");
            return;
        }

        vehicleSlotMap.put(vehicle.getNumber(), currentSlot);
        slotVehicleMap.put(currentSlot, vehicle);

        System.out.println("Vehicle parked at slot: " + currentSlot);
        currentSlot++;
    }

    public void removeVehicle(String number) {
        Integer slot = vehicleSlotMap.get(number);

        if (slot == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        Vehicle vehicle = slotVehicleMap.remove(slot);
        vehicleSlotMap.remove(number);

        Ticket ticket = new Ticket(vehicle);

        System.out.println("Vehicle removed from slot: " + slot);
        System.out.println("Parking Fee: ₹" + ticket.calculateFee());
    }
}
