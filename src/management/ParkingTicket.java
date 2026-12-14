package management;

import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingTicket {
    private Vehicle vehicle;
    private int spotid;
    private LocalDateTime entrytime;
    private LocalDateTime exittime;
    private long hoursbilled;
    private double fee;

    // used when a vehicle parks now
    public ParkingTicket(Vehicle vehicle, int spotid) {
        super();
        this.vehicle = vehicle;
        this.spotid = spotid;
        this.entrytime = LocalDateTime.now();
    }

    public ParkingTicket(Vehicle vehicle, int spotid, LocalDateTime entrytime) {
        super();
        this.vehicle = vehicle;
        this.spotid = spotid;
        this.entrytime = entrytime;
    }

    public double calculateFee(LocalDateTime exittime) {
        long minutes = Duration.between(entrytime, exittime).toMinutes();
        long hours = (long) Math.ceil(minutes / 60.0);
        if (hours == 0) { hours = 1; }

        double rate = vehicle.gettype().getHourlyRate();       // the rate from the vehicle's type

        this.exittime = exittime;
        this.hoursbilled = hours;
        this.fee = hours * rate;
        return this.fee;
    }

    public Vehicle getVehicle() { return vehicle; }
    public int getspotid() { return spotid; }
    public LocalDateTime getentrytime() { return entrytime; }
    public LocalDateTime getexittime() { return exittime; }
    public long gethoursbilled() { return hoursbilled; }
    public double getfee() { return fee; }
}