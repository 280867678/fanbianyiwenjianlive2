package androidx.constraintlayout.motion.utils;

import android.util.Log;
import java.util.Arrays;

public class Easing {
    private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String ACCELERATE_NAME = "accelerate";
    private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String DECELERATE_NAME = "decelerate";
    private static final String LINEAR = "cubic(1, 1, 0, 0)";
    private static final String LINEAR_NAME = "linear";
    public static String[] NAMED_EASING = new String[]{STANDARD_NAME, ACCELERATE_NAME, DECELERATE_NAME, LINEAR_NAME};
    private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
    private static final String STANDARD_NAME = "standard";
    static Easing sDefault = new Easing();
    String str = "identity";

    static class CubicEasing extends Easing {
        private static double d_error = 1.0E-4d;
        private static double error = 0.01d;
        double x1;
        double x2;
        double y1;
        double y2;

        CubicEasing(String str) {
            this.str = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.x1 = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            indexOf2++;
            indexOf = str.indexOf(44, indexOf2);
            this.y1 = Double.parseDouble(str.substring(indexOf2, indexOf).trim());
            indexOf++;
            int indexOf3 = str.indexOf(44, indexOf);
            this.x2 = Double.parseDouble(str.substring(indexOf, indexOf3).trim());
            indexOf3++;
            this.y2 = Double.parseDouble(str.substring(indexOf3, str.indexOf(41, indexOf3)).trim());
        }

        public CubicEasing(double d, double d2, double d3, double d4) {
            setup(d, d2, d3, d4);
        }

        void setup(double d, double d2, double d3, double d4) {
            this.x1 = d;
            this.y1 = d2;
            this.x2 = d3;
            this.y2 = d4;
        }

        private double getX(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return ((this.x1 * ((d2 * d3) * d)) + (this.x2 * ((d3 * d) * d))) + ((d * d) * d);
        }

        private double getY(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return ((this.y1 * ((d2 * d3) * d)) + (this.y2 * ((d3 * d) * d))) + ((d * d) * d);
        }

        private double getDiffX(double d) {
            double d2 = 1.0d - d;
            double d3 = (d2 * 3.0d) * d2;
            double d4 = this.x1;
            d3 *= d4;
            d2 = (d2 * 6.0d) * d;
            double d5 = this.x2;
            return (d3 + (d2 * (d5 - d4))) + (((3.0d * d) * d) * (1.0d - d5));
        }

        private double getDiffY(double d) {
            double d2 = 1.0d - d;
            double d3 = (d2 * 3.0d) * d2;
            double d4 = this.y1;
            d3 *= d4;
            d2 = (d2 * 6.0d) * d;
            double d5 = this.y2;
            return (d3 + (d2 * (d5 - d4))) + (((3.0d * d) * d) * (1.0d - d5));
        }

        public double getDiff(double d) {
            double d2 = 0.5d;
            double d3 = d2;
            while (d2 > d_error) {
                d2 *= 0.5d;
                d3 = getX(d3) < d ? d3 + d2 : d3 - d2;
            }
            d = d3 - d2;
            double x = getX(d);
            d3 += d2;
            return (getY(d3) - getY(d)) / (getX(d3) - x);
        }

        public double get(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = d2;
            while (d2 > error) {
                d2 *= 0.5d;
                d3 = getX(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double x = getX(d4);
            d3 += d2;
            d2 = getX(d3);
            d4 = getY(d4);
            return (((getY(d3) - d4) * (d - x)) / (d2 - x)) + d4;
        }
    }

    public double get(double d) {
        return d;
    }

    public double getDiff(double d) {
        return 1.0d;
    }

    public static Easing getInterpolator(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new CubicEasing(str);
        }
        int i = -1;
        switch (str.hashCode()) {
            case -1354466595:
                if (str.equals(ACCELERATE_NAME) != null) {
                    i = 1;
                    break;
                }
                break;
            case -1263948740:
                if (str.equals(DECELERATE_NAME) != null) {
                    i = 2;
                    break;
                }
                break;
            case -1102672091:
                if (str.equals(LINEAR_NAME) != null) {
                    i = 3;
                    break;
                }
                break;
            case 1312628413:
                if (str.equals(STANDARD_NAME) != null) {
                    i = 0;
                    break;
                }
                break;
            default:
                break;
        }
        if (i == 0) {
            return new CubicEasing(STANDARD);
        }
        if (i == 1) {
            return new CubicEasing(ACCELERATE);
        }
        if (i == 2) {
            return new CubicEasing(DECELERATE);
        }
        if (i == 3) {
            return new CubicEasing(LINEAR);
        }
        str = new StringBuilder();
        str.append("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or ");
        str.append(Arrays.toString(NAMED_EASING));
        Log.e("ConstraintSet", str.toString());
        return sDefault;
    }

    public String toString() {
        return this.str;
    }
}
