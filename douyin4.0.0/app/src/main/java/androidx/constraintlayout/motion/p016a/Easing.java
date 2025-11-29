package androidx.constraintlayout.motion.p016a;

import android.util.Log;
import java.util.Arrays;

/* renamed from: androidx.constraintlayout.motion.a.c */
/* loaded from: classes.dex */
public class Easing {

    /* renamed from: d */
    private static final String f1976d = "cubic(0.4, 0.0, 0.2, 1)";

    /* renamed from: e */
    private static final String f1977e = "cubic(0.4, 0.05, 0.8, 0.7)";

    /* renamed from: f */
    private static final String f1978f = "cubic(0.0, 0.0, 0.2, 0.95)";

    /* renamed from: g */
    private static final String f1979g = "cubic(1, 1, 0, 0)";

    /* renamed from: b */
    String f1984b = "identity";

    /* renamed from: a */
    static Easing f1974a = new Easing();

    /* renamed from: j */
    private static final String f1982j = "standard";

    /* renamed from: i */
    private static final String f1981i = "accelerate";

    /* renamed from: h */
    private static final String f1980h = "decelerate";

    /* renamed from: k */
    private static final String f1983k = "linear";

    /* renamed from: c */
    public static String[] f1975c = {f1982j, f1981i, f1980h, f1983k};

    /* renamed from: a */
    public double mo42069a(double d) {
        return d;
    }

    /* renamed from: b */
    public double mo42067b(double d) {
        return 1.0d;
    }

    /* renamed from: a */
    public static Easing m42070a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new C0308a(str);
        }
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -1354466595) {
            if (hashCode != -1263948740) {
                if (hashCode != -1102672091) {
                    if (hashCode == 1312628413 && str.equals(f1982j)) {
                        c = 0;
                    }
                } else if (str.equals(f1983k)) {
                    c = 3;
                }
            } else if (str.equals(f1980h)) {
                c = 2;
            }
        } else if (str.equals(f1981i)) {
            c = 1;
        }
        switch (c) {
            case 0:
                return new C0308a(f1976d);
            case 1:
                return new C0308a(f1977e);
            case 2:
                return new C0308a(f1978f);
            case 3:
                return new C0308a(f1979g);
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f1975c));
                return f1974a;
        }
    }

    public String toString() {
        return this.f1984b;
    }

    /* compiled from: Easing.java */
    /* renamed from: androidx.constraintlayout.motion.a.c$a */
    /* loaded from: classes.dex */
    static class C0308a extends Easing {

        /* renamed from: h */
        private static double f1985h = 0.01d;

        /* renamed from: i */
        private static double f1986i = 1.0E-4d;

        /* renamed from: d */
        double f1987d;

        /* renamed from: e */
        double f1988e;

        /* renamed from: f */
        double f1989f;

        /* renamed from: g */
        double f1990g;

        C0308a(String str) {
            this.f1984b = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f1987d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i);
            this.f1988e = Double.parseDouble(str.substring(i, indexOf3).trim());
            int i2 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i2);
            this.f1989f = Double.parseDouble(str.substring(i2, indexOf4).trim());
            int i3 = indexOf4 + 1;
            this.f1990g = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        public C0308a(double d, double d2, double d3, double d4) {
            m42068a(d, d2, d3, d4);
        }

        /* renamed from: a */
        void m42068a(double d, double d2, double d3, double d4) {
            this.f1987d = d;
            this.f1988e = d2;
            this.f1989f = d3;
            this.f1990g = d4;
        }

        /* renamed from: c */
        private double m42066c(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f1987d * d2 * d3 * d) + (this.f1989f * d3 * d * d) + (d * d * d);
        }

        /* renamed from: d */
        private double m42065d(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f1988e * d2 * d3 * d) + (this.f1990g * d3 * d * d) + (d * d * d);
        }

        /* renamed from: e */
        private double m42064e(double d) {
            double d2 = 1.0d - d;
            double d3 = this.f1987d;
            double d4 = this.f1989f;
            return (d2 * 3.0d * d2 * d3) + (d2 * 6.0d * d * (d4 - d3)) + (3.0d * d * d * (1.0d - d4));
        }

        /* renamed from: f */
        private double m42063f(double d) {
            double d2 = 1.0d - d;
            double d3 = this.f1988e;
            double d4 = this.f1990g;
            return (d2 * 3.0d * d2 * d3) + (d2 * 6.0d * d * (d4 - d3)) + (3.0d * d * d * (1.0d - d4));
        }

        @Override // androidx.constraintlayout.motion.p016a.Easing
        /* renamed from: b */
        public double mo42067b(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f1986i) {
                d2 *= 0.5d;
                d3 = m42066c(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (m42065d(d5) - m42065d(d4)) / (m42066c(d5) - m42066c(d4));
        }

        @Override // androidx.constraintlayout.motion.p016a.Easing
        /* renamed from: a */
        public double mo42069a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f1985h) {
                d2 *= 0.5d;
                d3 = m42066c(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double c = m42066c(d4);
            double d5 = d3 + d2;
            double c2 = m42066c(d5);
            double d6 = m42065d(d4);
            return (((m42065d(d5) - d6) * (d - c)) / (c2 - c)) + d6;
        }
    }
}
