package management;

public enum Vehicle_type {
    BIKE(20), CAR(50), VAN(100);

    private final double hourlyRate;

    Vehicle_type(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}
 
