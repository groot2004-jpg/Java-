import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

class MonteCarloTask implements Runnable {
    private final long pointsToProcess;
    private final AtomicLong hitCounter;
    private final double rangeX;
    private final double rangeY;
    private final IntegralCalculator calculator;

    public MonteCarloTask(long pointsToProcess, AtomicLong hitCounter,
                          double rangeX, double rangeY, IntegralCalculator calculator) {
        this.pointsToProcess = pointsToProcess;
        this.hitCounter = hitCounter;
        this.rangeX = rangeX;
        this.rangeY = rangeY;
        this.calculator = calculator;
    }

    @Override
    public void run() {
        ThreadLocalRandom rand = ThreadLocalRandom.current();
        long localHits = 0;

        for (long i = 0; i < pointsToProcess; i++) {
            double x = rand.nextDouble() * rangeX;
            double y = rand.nextDouble() * rangeY;

            double funcValue = calculator.compute(x);
            if (funcValue >= y && funcValue > 0) {
                localHits++;
            }
        }

        hitCounter.addAndGet(localHits);
    }
}