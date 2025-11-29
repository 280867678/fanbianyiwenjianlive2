package androidx.constraintlayout.motion.utils;

import android.util.Log;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Easing {

    /* renamed from: a */
    public static Easing f1617a = new Easing();

    /* renamed from: b */
    public static String[] f1618b = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: c */
    public String f1619c = "identity";

    /* loaded from: classes.dex */
    static class CubicEasing extends Easing {

        /* renamed from: d */
        public static double f1620d = 0.01d;

        /* renamed from: e */
        public static double f1621e = 1.0E-4d;

        /* renamed from: f */
        public double f1622f;

        /* renamed from: g */
        public double f1623g;

        /* renamed from: h */
        public double f1624h;

        /* renamed from: i */
        public double f1625i;

        public CubicEasing(String str) {
            this.f1619c = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f1622f = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i);
            this.f1623g = Double.parseDouble(str.substring(i, indexOf3).trim());
            int i2 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i2);
            this.f1624h = Double.parseDouble(str.substring(i2, indexOf4).trim());
            int i3 = indexOf4 + 1;
            this.f1625i = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        /* renamed from: a */
        public double mo41393a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f1620d) {
                d2 *= 0.5d;
                d3 = m41391c(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double c = m41391c(d4);
            double d5 = d3 + d2;
            double c2 = m41391c(d5);
            double d6 = m41390d(d4);
            return (((m41390d(d5) - d6) * (d - c)) / (c2 - c)) + d6;
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        /* renamed from: b */
        public double mo41392b(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f1621e) {
                d2 *= 0.5d;
                d3 = m41391c(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (m41390d(d5) - m41390d(d4)) / (m41391c(d5) - m41391c(d4));
        }

        /* renamed from: c */
        public final double m41391c(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f1622f * d2 * d3 * d) + (this.f1624h * d3 * d * d) + (d * d * d);
        }

        /* renamed from: d */
        public final double m41390d(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f1623g * d2 * d3 * d) + (this.f1625i * d3 * d * d) + (d * d * d);
        }
    }

    /* renamed from: a */
    public static Easing m41394a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new CubicEasing(str);
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1354466595:
                if (str.equals("accelerate")) {
                    c = 1;
                    break;
                }
                break;
            case -1263948740:
                if (str.equals("decelerate")) {
                    c = 2;
                    break;
                }
                break;
            case -1102672091:
                if (str.equals("linear")) {
                    c = 3;
                    break;
                }
                break;
            case 1312628413:
                if (str.equals("standard")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c == 0) {
            return new CubicEasing("cubic(0.4, 0.0, 0.2, 1)");
        }
        if (c == 1) {
            return new CubicEasing("cubic(0.4, 0.05, 0.8, 0.7)");
        }
        if (c == 2) {
            return new CubicEasing("cubic(0.0, 0.0, 0.2, 0.95)");
        }
        if (c == 3) {
            return new CubicEasing("cubic(1, 1, 0, 0)");
        }
        Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f1618b));
        return f1617a;
    }

    /* renamed from: a */
    public double mo41393a(double d) {
        return d;
    }

    /* renamed from: b */
    public double mo41392b(double d) {
        return 1.0d;
    }

    public String toString() {
        return this.f1619c;
    }
}
