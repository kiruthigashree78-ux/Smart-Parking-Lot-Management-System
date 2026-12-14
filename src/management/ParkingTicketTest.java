package management;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ParkingTicketTest {

    @Test
    void partialHourIsRoundedUp() {
        Vehicle v = new Vehicle("TN-45-1111", Vehicle_type.CAR, "Test");
        ParkingTicket t = new ParkingTicket(v, 3);

        double fee = t.calculateFee(LocalDateTime.now().plusMinutes(150));
        assertEquals(150, fee);
    }
}