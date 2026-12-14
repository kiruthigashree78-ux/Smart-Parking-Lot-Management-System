package management;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import dao.TicketDAO;

public class ParkingLot {
    private List<ParkingSpot> spots;
    private HashMap<String, ParkingTicket> tickets;
    private TicketDAO ticketDAO = new TicketDAO();

    public ParkingLot(int bikeSpots, int carSpots, int vanSpots) {
        spots = new ArrayList<>();
        tickets = new HashMap<>();
        int id = 1;
        for (int i = 0; i < bikeSpots; i++) {
            spots.add(new ParkingSpot(id++, Vehicle_type.BIKE));
        }
        for (int i = 0; i < carSpots; i++) {
            spots.add(new ParkingSpot(id++, Vehicle_type.CAR));
        }
        for (int i = 0; i < vanSpots; i++) {
            spots.add(new ParkingSpot(id++, Vehicle_type.VAN));
        }
        loadOpenTickets();
    }

    // NEW: rebuild memory from MySQL when the program starts
    private void loadOpenTickets() {
        try {
            List<ParkingTicket> open = ticketDAO.findOpenTickets();
            for (ParkingTicket t : open) {
                for (ParkingSpot s : spots) {
                    if (s.getspotid() == t.getspotid()) {
                        s.park(t.getVehicle());
                        tickets.put(t.getVehicle().getlicenseplate(), t);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ParkingTicket parkVehicle(Vehicle v) throws ParkingFullException, DuplicatePlateException {   
        if (tickets.containsKey(v.getlicenseplate())) {
            throw new DuplicatePlateException ("Vehicle " + v.getlicenseplate() + " is already parked");                         
            }
        for (ParkingSpot s : spots) {
            if (s.isavailable() && s.getspot() == v.gettype()) {
                ParkingTicket t = new ParkingTicket(v, s.getspotid());
                try {
                    ticketDAO.insertTicket(t);
                } catch (SQLException e) {
                    if (e.getErrorCode() == 1062) {
                        throw new DuplicatePlateException("Database says this plate or spot is already in use");            
                    }
                    e.printStackTrace();
                }
                s.park(v);
                tickets.put(v.getlicenseplate(), t);
                return t;
            }
        }
        throw new ParkingFullException ("No free " + v.gettype() + " spot");                                             
    }

    public ParkingTicket unparkVehicle(String plate) {
        ParkingTicket t = tickets.get(plate);
        if (t == null) {
            return null;
        }
        t.calculateFee(LocalDateTime.now());
        try {
            ticketDAO.updateOnExit(t);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        for (ParkingSpot s : spots) {
            if (s.getspotid() == t.getspotid()) {
                s.unpark();
            }
        }
        tickets.remove(plate);
        return t;
    }

    public int freeSpots() {
        int count = 0;
        for (ParkingSpot s : spots) {
            if (s.isavailable()) {
                count++;
            }
        }
        return count;
    }
}