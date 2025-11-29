package b.c.a.a;

import android.util.Log;
import java.util.Arrays;

/* compiled from: Easing.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final String f2461c = "cubic(0.4, 0.0, 0.2, 1)";

    /* renamed from: d  reason: collision with root package name */
    private static final String f2462d = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String e = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String f = "cubic(1, 1, 0, 0)";

    /* renamed from: a  reason: collision with root package name */
    String f2463a = "identity";

    /* renamed from: b  reason: collision with root package name */
    static c f2460b = new c();
    private static final String i = "standard";
    private static final String h = "accelerate";
    private static final String g = "decelerate";
    private static final String j = "linear";
    public static String[] k = {i, h, g, j};

    public static c a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1354466595:
                if (str.equals(h)) {
                    c2 = 1;
                    break;
                }
                break;
            case -1263948740:
                if (str.equals(g)) {
                    c2 = 2;
                    break;
                }
                break;
            case -1102672091:
                if (str.equals(j)) {
                    c2 = 3;
                    break;
                }
                break;
            case 1312628413:
                if (str.equals(i)) {
                    c2 = 0;
                    break;
                }
                break;
        }
        if (c2 == 0) {
            return new a(f2461c);
        }
        if (c2 == 1) {
            return new a(f2462d);
        }
        if (c2 == 2) {
            return new a(e);
        }
        if (c2 == 3) {
            return new a(f);
        }
        Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(k));
        return f2460b;
    }

    public double a(double d2) {
        return d2;
    }

    public double b(double d2) {
        return 1.0d;
    }

    public String toString() {
        return this.f2463a;
    }

    /* compiled from: Easing.java */
    /* loaded from: classes.dex */
    static class a extends c {
        private static double p = 0.01d;
        private static double q = 1.0E-4d;
        double l;
        double m;
        double n;
        double o;

        a(String str) {
            this.f2463a = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.l = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i);
            this.m = Double.parseDouble(str.substring(i, indexOf3).trim());
            int i2 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i2);
            this.n = Double.parseDouble(str.substring(i2, indexOf4).trim());
            int i3 = indexOf4 + 1;
            this.o = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        private double c(double d2) {
            double d3 = 1.0d - d2;
            double d4 = this.l;
            double d5 = this.n;
            return (d3 * 3.0d * d3 * d4) + (d3 * 6.0d * d2 * (d5 - d4)) + (3.0d * d2 * d2 * (1.0d - d5));
        }

        private double d(double d2) {
            double d3 = 1.0d - d2;
            double d4 = this.m;
            double d5 = this.o;
            return (d3 * 3.0d * d3 * d4) + (d3 * 6.0d * d2 * (d5 - d4)) + (3.0d * d2 * d2 * (1.0d - d5));
        }

        private double e(double d2) {
            double d3 = 1.0d - d2;
            double d4 = 3.0d * d3;
            return (this.l * d3 * d4 * d2) + (this.n * d4 * d2 * d2) + (d2 * d2 * d2);
        }

        private double f(double d2) {
            double d3 = 1.0d - d2;
            double d4 = 3.0d * d3;
            return (this.m * d3 * d4 * d2) + (this.o * d4 * d2 * d2) + (d2 * d2 * d2);
        }

        void a(double d2, double d3, double d4, double d5) {
            this.l = d2;
            this.m = d3;
            this.n = d4;
            this.o = d5;
        }

        @Override // b.c.a.a.c
        public double b(double d2) {
            double d3 = 0.5d;
            double d4 = 0.5d;
            while (d3 > q) {
                d3 *= 0.5d;
                d4 = e(d4) < d2 ? d4 + d3 : d4 - d3;
            }
            double d5 = d4 - d3;
            double d6 = d4 + d3;
            return (f(d6) - f(d5)) / (e(d6) - e(d5));
        }

        @Override // b.c.a.a.c
        public double a(double d2) {
            if (d2 <= 0.0d) {
                return 0.0d;
            }
            if (d2 >= 1.0d) {
                return 1.0d;
            }
            double d3 = 0.5d;
            double d4 = 0.5d;
            while (d3 > p) {
                d3 *= 0.5d;
                d4 = e(d4) < d2 ? d4 + d3 : d4 - d3;
            }
            double d5 = d4 - d3;
            double e = e(d5);
            double d6 = d4 + d3;
            double e2 = e(d6);
            double f = f(d5);
            return (((f(d6) - f) * (d2 - e)) / (e2 - e)) + f;
        }

        public a(double d2, double d3, double d4, double d5) {
            a(d2, d3, d4, d5);
        }
    }
}
