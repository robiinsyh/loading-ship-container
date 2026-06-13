public class HazmatCargo extends Cargo {

    private String hazardClass;

    public HazmatCargo(
            String id,
            double weight,
            double volume,
            String hazardClass) {

        super(id, weight, volume);
        this.hazardClass = hazardClass;
    }

    public String getHazardClass() {
        return hazardClass;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | HazardClass=" + hazardClass;
    }
}