package p006b.p021e.p022a.p023a;

import android.util.Log;
import java.util.Arrays;

/* renamed from: b.e.a.a.c */
/* loaded from: classes.dex */
public class C0927c {

    /* renamed from: a */
    static C0927c f4961a = new C0927c();

    /* renamed from: b */
    public static String[] f4962b = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: c */
    String f4963c = "identity";

    /* renamed from: b.e.a.a.c$a */
    /* loaded from: classes.dex */
    static class C0928a extends C0927c {

        /* renamed from: d */
        private static double f4964d = 0.01d;

        /* renamed from: e */
        private static double f4965e = 1.0E-4d;

        /* renamed from: f */
        double f4966f;

        /* renamed from: g */
        double f4967g;

        /* renamed from: h */
        double f4968h;

        /* renamed from: i */
        double f4969i;

        C0928a(String str) {
            this.f4963c = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f4966f = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i);
            this.f4967g = Double.parseDouble(str.substring(i, indexOf3).trim());
            int i2 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i2);
            this.f4968h = Double.parseDouble(str.substring(i2, indexOf4).trim());
            int i3 = indexOf4 + 1;
            this.f4969i = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        /* renamed from: d */
        private double m5195d(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f4966f * d2 * d3 * d) + (this.f4968h * d3 * d * d) + (d * d * d);
        }

        /* renamed from: e */
        private double m5196e(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f4967g * d2 * d3 * d) + (this.f4969i * d3 * d * d) + (d * d * d);
        }

        @Override // p006b.p021e.p022a.p023a.C0927c
        /* renamed from: a */
        public double mo5428a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f4964d) {
                d2 *= 0.5d;
                d3 = m5195d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double m5195d = m5195d(d4);
            double d5 = d3 + d2;
            double m5195d2 = m5195d(d5);
            double m5196e = m5196e(d4);
            return (((m5196e(d5) - m5196e) * (d - m5195d)) / (m5195d2 - m5195d)) + m5196e;
        }

        @Override // p006b.p021e.p022a.p023a.C0927c
        /* renamed from: b */
        public double mo5429b(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f4965e) {
                d2 *= 0.5d;
                d3 = m5195d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (m5196e(d5) - m5196e(d4)) / (m5195d(d5) - m5195d(d4));
        }
    }

    /* renamed from: c */
    public static C0927c m5192c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new C0928a(str);
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1354466595:
                if (str.equals("accelerate")) {
                    c = 0;
                    break;
                }
                break;
            case -1263948740:
                if (str.equals("decelerate")) {
                    c = 1;
                    break;
                }
                break;
            case -1102672091:
                if (str.equals("linear")) {
                    c = 2;
                    break;
                }
                break;
            case 1312628413:
                if (str.equals("standard")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new C0928a("cubic(0.4, 0.05, 0.8, 0.7)");
            case 1:
                return new C0928a("cubic(0.0, 0.0, 0.2, 0.95)");
            case 2:
                return new C0928a("cubic(1, 1, 0, 0)");
            case 3:
                return new C0928a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f4962b));
                return f4961a;
        }
    }

    /* renamed from: a */
    public double mo5428a(double d) {
        return d;
    }

    /* renamed from: b */
    public double mo5429b(double d) {
        return 1.0d;
    }

    public String toString() {
        return this.f4963c;
    }
}
