package p006b.p021e.p022a.p023a;

import android.util.Log;
import java.util.Arrays;

/* renamed from: b.e.a.a.c */
/* loaded from: classes.dex */
public class C0953c {

    /* renamed from: a */
    static C0953c f4952a = new C0953c();

    /* renamed from: b */
    public static String[] f4953b = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: c */
    String f4954c = "identity";

    /* renamed from: b.e.a.a.c$a */
    /* loaded from: classes.dex */
    static class C0954a extends C0953c {

        /* renamed from: d */
        private static double f4955d = 0.01d;

        /* renamed from: e */
        private static double f4956e = 1.0E-4d;

        /* renamed from: f */
        double f4957f;

        /* renamed from: g */
        double f4958g;

        /* renamed from: h */
        double f4959h;

        /* renamed from: i */
        double f4960i;

        C0954a(String str) {
            this.f4954c = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f4957f = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i);
            this.f4958g = Double.parseDouble(str.substring(i, indexOf3).trim());
            int i2 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i2);
            this.f4959h = Double.parseDouble(str.substring(i2, indexOf4).trim());
            int i3 = indexOf4 + 1;
            this.f4960i = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        /* renamed from: d */
        private double m23542d(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f4957f * d2 * d3 * d) + (this.f4959h * d3 * d * d) + (d * d * d);
        }

        /* renamed from: e */
        private double m23541e(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f4958g * d2 * d3 * d) + (this.f4960i * d3 * d * d) + (d * d * d);
        }

        @Override // p006b.p021e.p022a.p023a.C0953c
        /* renamed from: a */
        public double mo23544a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f4955d) {
                d2 *= 0.5d;
                d3 = m23542d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double m23542d = m23542d(d4);
            double d5 = d3 + d2;
            double m23542d2 = m23542d(d5);
            double m23541e = m23541e(d4);
            return (((m23541e(d5) - m23541e) * (d - m23542d)) / (m23542d2 - m23542d)) + m23541e;
        }

        @Override // p006b.p021e.p022a.p023a.C0953c
        /* renamed from: b */
        public double mo23543b(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f4956e) {
                d2 *= 0.5d;
                d3 = m23542d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (m23541e(d5) - m23541e(d4)) / (m23542d(d5) - m23542d(d4));
        }
    }

    /* renamed from: c */
    public static C0953c m23545c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new C0954a(str);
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
                return new C0954a("cubic(0.4, 0.05, 0.8, 0.7)");
            case 1:
                return new C0954a("cubic(0.0, 0.0, 0.2, 0.95)");
            case 2:
                return new C0954a("cubic(1, 1, 0, 0)");
            case 3:
                return new C0954a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f4953b));
                return f4952a;
        }
    }

    /* renamed from: a */
    public double mo23544a(double d) {
        return d;
    }

    /* renamed from: b */
    public double mo23543b(double d) {
        return 1.0d;
    }

    public String toString() {
        return this.f4954c;
    }
}
