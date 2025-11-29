package it.sephiroth.android.library.easing;

public class Elastic implements Easing {
    public double easeIn(double d, double d2, double d3, double d4) {
        return easeIn(d, d2, d3, d4, d2 + d3, d4);
    }

    public double easeIn(double d, double d2, double d3, double d4, double d5, double d6) {
        if (d == 0.0d) {
            return d2;
        }
        double d7 = d / d4;
        if (d7 == 1.0d) {
            return d2 + d3;
        }
        double asin;
        double d8;
        double d9 = d6 <= 0.0d ? 0.3d * d4 : d6;
        if (d5 > 0.0d) {
            if (d5 >= Math.abs(d3)) {
                asin = (d9 / 6.283185307179586d) * Math.asin(d3 / d5);
                d8 = d5;
                d7 -= 1.0d;
                return (-((d8 * Math.pow(2.0d, 10.0d * d7)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9))) + d2;
            }
        }
        asin = d9 / 4.0d;
        d8 = d3;
        d7 -= 1.0d;
        return (-((d8 * Math.pow(2.0d, 10.0d * d7)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9))) + d2;
    }

    public double easeOut(double d, double d2, double d3, double d4) {
        return easeOut(d, d2, d3, d4, d2 + d3, d4);
    }

    public double easeOut(double d, double d2, double d3, double d4, double d5, double d6) {
        if (d == 0.0d) {
            return d2;
        }
        double d7 = d / d4;
        if (d7 == 1.0d) {
            return d2 + d3;
        }
        double asin;
        double d8;
        double d9 = d6 <= 0.0d ? 0.3d * d4 : d6;
        if (d5 > 0.0d) {
            if (d5 >= Math.abs(d3)) {
                asin = (d9 / 6.283185307179586d) * Math.asin(d3 / d5);
                d8 = d5;
                return (((d8 * Math.pow(2.0d, -10.0d * d7)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9)) + d3) + d2;
            }
        }
        asin = d9 / 4.0d;
        d8 = d3;
        return (((d8 * Math.pow(2.0d, -10.0d * d7)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9)) + d3) + d2;
    }

    public double easeInOut(double d, double d2, double d3, double d4) {
        return easeInOut(d, d2, d3, d4, d2 + d3, d4);
    }

    public double easeInOut(double d, double d2, double d3, double d4, double d5, double d6) {
        if (d == 0.0d) {
            return d2;
        }
        double d7 = d / (d4 / 2.0d);
        if (d7 == 2.0d) {
            return d2 + d3;
        }
        double asin;
        double d8;
        double d9 = d6 <= 0.0d ? 0.44999999999999996d * d4 : d6;
        if (d5 > 0.0d) {
            if (d5 >= Math.abs(d3)) {
                asin = (d9 / 6.283185307179586d) * Math.asin(d3 / d5);
                d8 = d5;
                if (d7 >= 1.0d) {
                    d7 -= 1.0d;
                    d8 = ((d8 * Math.pow(2.0d, d7 * 10.0d)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9)) * -0.5d;
                } else {
                    d7 -= 1.0d;
                    d8 = (((d8 * Math.pow(2.0d, -10.0d * d7)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9)) * 0.5d) + d3;
                }
                return d8 + d2;
            }
        }
        asin = d9 / 4.0d;
        d8 = d3;
        if (d7 >= 1.0d) {
            d7 -= 1.0d;
            d8 = (((d8 * Math.pow(2.0d, -10.0d * d7)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9)) * 0.5d) + d3;
        } else {
            d7 -= 1.0d;
            d8 = ((d8 * Math.pow(2.0d, d7 * 10.0d)) * Math.sin((((d7 * d4) - asin) * 6.283185307179586d) / d9)) * -0.5d;
        }
        return d8 + d2;
    }
}
