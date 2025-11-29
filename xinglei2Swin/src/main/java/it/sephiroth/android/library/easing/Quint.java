package it.sephiroth.android.library.easing;

public class Quint implements Easing {
    public double easeIn(double d, double d2, double d3, double d4) {
        d /= d4;
        return (((((d3 * d) * d) * d) * d) * d) + d2;
    }

    public double easeInOut(double d, double d2, double d3, double d4) {
        d /= d4 / 2.0d;
        if (d < 1.0d) {
            d3 = (((((d3 / 2.0d) * d) * d) * d) * d) * d;
        } else {
            d -= 2.0d;
            d3 = (d3 / 2.0d) * (((((d * d) * d) * d) * d) + 2.0d);
        }
        return d3 + d2;
    }

    public double easeOut(double d, double d2, double d3, double d4) {
        d = (d / d4) - 1.0d;
        return (d3 * (((((d * d) * d) * d) * d) + 1.0d)) + d2;
    }
}
