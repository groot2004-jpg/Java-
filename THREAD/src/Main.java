public class Main {
    public static void main(String[] args) {
        final long TOTAL_SAMPLES = 50_000_000L;
        final double X_MAX = 8.0;

        IntegralCalculator analyzer = new IntegralCalculator();
        double yMax = analyzer.findMax(0, X_MAX, 1000);

        System.out.println("Monte Carlo Integration");
        System.out.println("Function: f(x) = e^(-x²/50) * (2 + sin(x)cos(x/3)) + ln(1+x/5)/2");
        System.out.println("Integration Range: [0, " + X_MAX + "]");
        System.out.println("Maximum Y value: " + String.format("%.3f", yMax));
        System.out.println("Rectangle Area: " + String.format("%.3f", X_MAX * yMax));
        System.out.println("Total Random Points: " + String.format("%,d", TOTAL_SAMPLES));

        SingleThreadIntegral sequential = new SingleThreadIntegral();
        sequential.compute(TOTAL_SAMPLES, X_MAX, yMax);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Comparing Methods");
        System.out.println("=".repeat(60));

        ParallelIntegral parallel = new ParallelIntegral();
        parallel.compute(TOTAL_SAMPLES, X_MAX, yMax);

        System.out.println("\n" + "*".repeat(60));
        System.out.println("Analysis Complete");
        System.out.println("*".repeat(60));
    }
}