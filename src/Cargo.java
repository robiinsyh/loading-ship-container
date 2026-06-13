public abstract class Cargo {

    private String id;
    private double weight;
    private double volume;

    public Cargo(String id, double weight, double volume) {
        this.id = id;
        this.weight = weight;
        this.volume = volume;
    }

    public String getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public String toString() {
        return id +
                " | Weight=" + weight +
                " | Volume=" + volume;
    }
}