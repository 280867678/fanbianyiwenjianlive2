package it.sephiroth.android.library.easing;

public class Bounce implements Easing {
    public double easeOut(double d, double d2, double d3, double d4) {
        d /= d4;
        if (d < 0.36363636363636365d) {
            d4 = (7.5625d * d) * d;
        } else {
            if (d < 0.7272727272727273d) {
                d -= 0.5454545454545454d;
                d4 = (7.5625d * d) * d;
                d = 0.75d;
            } else if (d < 0.9090909090909091d) {
                d -= 0.8181818181818182d;
                d4 = (7.5625d * d) * d;
                d = 0.9375d;
            } else {
                d -= 0.9545454545454546d;
                d4 = (7.5625d * d) * d;
                d = 0.984375d;
            }
            d4 += d;
        }
        return (d3 * d4) + d2;
    }

    public double easeIn(double d, double d2, double d3, double d4) {
        return (d3 - easeOut(d4 - d, 0.0d, d3, d4)) + d2;
    }

    public double easeInOut(double d, double d2, double d3, double d4) {
        double easeIn;
        if (d < d4 / 2.0d) {
            easeIn = easeIn(d * 2.0d, 0.0d, d3, d4) * 0.5d;
        } else {
            easeIn = (easeOut((2.0d * d) - d4, 0.0d, d3, d4) * 0.5d) + (d3 * 0.5d);
        }
        return easeIn + d2;
    }
}
