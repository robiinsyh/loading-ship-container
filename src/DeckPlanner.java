import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class DeckPlanner<T extends Cargo> {

    private double maxWeight;
    private double maxVolume;

    private List<T> cargoList;

    public DeckPlanner(double maxWeight, double maxVolume) {
        this.maxWeight = maxWeight;
        this.maxVolume = maxVolume;
        this.cargoList = new ArrayList<>();
    }

    public void addCargo(T cargo) {

        if (canFit(cargo)) {
            cargoList.add(cargo);
            System.out.println("Added: " + cargo.getId());
        } else {
            System.out.println("Rejected: " + cargo.getId());
        }
    }

    public void optimizePlacement() {

    cargoList.sort(
        Comparator.comparingDouble(
            Cargo::getWeight
        ).reversed()
    );

    System.out.println("\nCargo reordered for optimal placement:");
    
    for (T cargo : cargoList) {
        System.out.println(cargo.getId()
                + " -> "
                + cargo.getWeight());
    }
}

    private boolean canFit(T cargo) {

        double currentWeight = getCurrentWeight();
        double currentVolume = getCurrentVolume();

        return currentWeight + cargo.getWeight() <= maxWeight
                && currentVolume + cargo.getVolume() <= maxVolume;
    }

    public double getCurrentWeight() {

        double total = 0;

        for (T cargo : cargoList) {
            total += cargo.getWeight();
        }

        return total;
    }

    public double getCurrentVolume() {

        double total = 0;

        for (T cargo : cargoList) {
            total += cargo.getVolume();
        }

        return total;
    }

    public void printManifest() {

        System.out.println("\n=== CARGO MANIFEST ===");

        for (T cargo : cargoList) {
            System.out.println(cargo);
        }

        System.out.println("----------------------");
        System.out.println("Total Weight : " + getCurrentWeight());
        System.out.println("Total Volume : " + getCurrentVolume());
    }
}