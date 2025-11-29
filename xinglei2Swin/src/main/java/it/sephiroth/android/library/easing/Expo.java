package it.sephiroth.android.library.easing;

public class Expo implements Easing {
    public double easeOut(double d, double d2, double d3, double d4) {
        return d == d4 ? d2 + d3 : d2 + (d3 * ((-Math.pow(2.0d, (d * -10.0d) / d4)) + 1.0d));
    }

    public double easeIn(double d, double d2, double d3, double d4) {
        return d == 0.0d ? d2 : d2 + (d3 * Math.pow(2.0d, ((d / d4) - 1.0d) * 10.0d));
    }

    public double easeInOut(double d, double d2, double d3, double d4) {
        if (d == 0.0d) {
            return d2;
        }
        if (d == d4) {
            return d2 + d3;
        }
        d /= d4 / 2.0d;
        if (d < 1.0d) {
            d3 /= 2.0d;
            d = Math.pow(2.0d, (d - 1.0d) * 10.0d);
        } else {
            d3 /= 2.0d;
            d = (-Math.pow(2.0d, (d - 1.0d) * -10.0d)) + 2.0d;
        }
        return (d3 * d) + d2;
    }
}
