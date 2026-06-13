public class PlacementResult {

    private double usedWeight;
    private double usedVolume;

    public PlacementResult(double usedWeight, double usedVolume) {
        this.usedWeight = usedWeight;
        this.usedVolume = usedVolume;
    }

    public void printSummary() {

        System.out.println("\n=== UTILIZATION SUMMARY ===");
        System.out.println("Used Weight : " + usedWeight);
        System.out.println("Used Volume : " + usedVolume);
    }
}