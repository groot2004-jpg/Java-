import java.util.concurrent.ThreadLocalRandom;

class SingleThreadIntegral {
    public void compute(long totalPoints, double rangeX, double rangeY) {
        IntegralCalculator calc = new IntegralCalculator();
        ThreadLocalRandom rand = ThreadLocalRandom.current();

        long startTime = System.currentTimeMillis();
        long hits = 0;

        for (long i = 0; i < totalPoints; i++) {
            double x = rand.nextDouble() * rangeX;
            double y = rand.nextDouble() * rangeY;
            if (calc.compute(x) >= y) {
                hits++;
            }
        }

        double integral = ((double) hits / totalPoints) * rangeX * rangeY;
        long endTime = System.currentTimeMillis();

        displayResults("Single Thread", totalPoints, hits,
                rangeX * rangeY, integral, endTime - startTime);
    }

    private void displayResults(String method, long total, long hits,
                                double rectArea, double integral, long time) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(method + " Results");
        System.out.println("=".repeat(60));
        System.out.printf("Total Points: %,d%n", total);
        System.out.printf("Points Under Curve: %,d%n", hits);
        System.out.printf("Rectangle Area: %.2f%n", rectArea);
        System.out.printf("Estimated Integral: %.6f%n", integral);
        System.out.printf("Hit Ratio: %.4f%%%n", (double) hits / total * 100);
        System.out.printf("Computation Time: %d ms%n", time);
        System.out.println("Points Ratio: " + hits + "/" + total);
    }
}