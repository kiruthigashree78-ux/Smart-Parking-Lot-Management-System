package management;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class ParkingSpotTest {

    @Test
    void carCannotParkInBikeSpot() {
        ParkingSpot spot = new ParkingSpot(1, Vehicle_type.BIKE);
        Vehicle car = new Vehicle("TN-45-2222", Vehicle_type.CAR, "Test");

        assertFalse(spot.park(car));
    }

    @Test
    void secondVehicleCannotTakeOccupiedSpot() {
        ParkingSpot spot = new ParkingSpot(1, Vehicle_type.BIKE);
        Vehicle bike1 = new Vehicle("TN-45-3333", Vehicle_type.BIKE, "A");
        Vehicle bike2 = new Vehicle("TN-45-4444", Vehicle_type.BIKE, "B");

        assertTrue(spot.park(bike1));
        assertFalse(spot.park(bike2));      
    }
}