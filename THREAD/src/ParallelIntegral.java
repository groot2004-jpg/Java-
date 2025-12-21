import java.util.concurrent.atomic.AtomicLong;

class ParallelIntegral {
    public void compute(long totalPoints, double rangeX, double rangeY) {
        int processors = Runtime.getRuntime().availableProcessors();
        IntegralCalculator calc = new IntegralCalculator();
        AtomicLong globalHits = new AtomicLong(0);

        Thread[] workers = new Thread[processors];
        long basePoints = totalPoints / processors;
        long extraPoints = totalPoints % processors;

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < processors; i++) {
            long points = basePoints;
            if (i == processors - 1) {
                points += extraPoints;
            }

            workers[i] = new Thread(new MonteCarloTask(
                    points, globalHits, rangeX, rangeY, calc
            ));
            workers[i].start();
        }

        for (Thread worker : workers) {
            try {
                worker.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        long hits = globalHits.get();
        double integral = ((double) hits / totalPoints) * rangeX * rangeY;
        long endTime = System.currentTimeMillis();

        displayResults("Parallel (" + processors + " threads)",
                totalPoints, hits, rangeX * rangeY,
                integral, endTime - startTime);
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
        System.out.printf("Speedup Factor: %.2fx%n",
                (double) total / (time > 0 ? time : 1) / 1000);
        System.out.println("Points Ratio: " + hits + "/" + total);
    }
}