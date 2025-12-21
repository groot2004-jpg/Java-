class IntegralCalculator {
    public double compute(double x) {
        if (x < 0) return 0;

        try {
            double gauss = Math.exp(-x * x / 50.0);
            double trig = Math.sin(x) * Math.cos(x / 3.0);
            double logTerm = Math.log1p(x / 5.0);

            return gauss * (2 + trig) + logTerm / 2.0;
        } catch (Exception e) {
            return 0;
        }
    }

    public double findMax(double start, double end, int samples) {
        double max = 0;
        double step = (end - start) / samples;

        for (int i = 0; i <= samples; i++) {
            double x = start + i * step;
            double y = compute(x);
            if (y > max) max = y;
        }

        return max * 1.1;
    }
}