public class Main {

    public static void main(String[] args) {

        DeckPlanner<Cargo> planner =
                new DeckPlanner<>(2500, 50);

        planner.addCargo(
                new StandardCargo(
                        "STD-001",
                        1000,
                        20));

        planner.addCargo(
                new RefrigeratedCargo(
                        "REF-001",
                        800,
                        15,
                        -10));

        planner.addCargo(
                new HazmatCargo(
                        "HAZ-001",
                        600,
                        12,
                        "Class-3"));

        planner.addCargo(
                new StandardCargo(
                        "STD-002",
                        700,
                        10));

        planner.optimizePlacement();
        planner.printManifest();
    }
}