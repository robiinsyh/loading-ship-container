public class RefrigeratedCargo extends Cargo {

    private double temperature;

    public RefrigeratedCargo(
            String id,
            double weight,
            double volume,
            double temperature) {

        super(id, weight, volume);
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Temperature=" + temperature + "°C";
    }
}