package p006b.p021e.p022a.p023a;

import android.util.Log;
import java.util.Arrays;

/* renamed from: b.e.a.a.c */
/* loaded from: classes.dex */
public class C0945c {

    /* renamed from: a */
    static C0945c f4967a = new C0945c();

    /* renamed from: b */
    public static String[] f4968b = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: c */
    String f4969c = "identity";

    /* renamed from: b.e.a.a.c$a */
    /* loaded from: classes.dex */
    static class C0946a extends C0945c {

        /* renamed from: d */
        private static double f4970d = 0.01d;

        /* renamed from: e */
        private static double f4971e = 1.0E-4d;

        /* renamed from: f */
        double f4972f;

        /* renamed from: g */
        double f4973g;

        /* renamed from: h */
        double f4974h;

        /* renamed from: i */
        double f4975i;

        C0946a(String str) {
            this.f4969c = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f4972f = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i);
            this.f4973g = Double.parseDouble(str.substring(i, indexOf3).trim());
            int i2 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i2);
            this.f4974h = Double.parseDouble(str.substring(i2, indexOf4).trim());
            int i3 = indexOf4 + 1;
            this.f4975i = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        /* renamed from: d */
        private double m22497d(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f4972f * d2 * d3 * d) + (this.f4974h * d3 * d * d) + (d * d * d);
        }

        /* renamed from: e */
        private double m22496e(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.f4973g * d2 * d3 * d) + (this.f4975i * d3 * d * d) + (d * d * d);
        }

        @Override // p006b.p021e.p022a.p023a.C0945c
        /* renamed from: a */
        public double mo22499a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f4970d) {
                d2 *= 0.5d;
                d3 = m22497d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double m22497d = m22497d(d4);
            double d5 = d3 + d2;
            double m22497d2 = m22497d(d5);
            double m22496e = m22496e(d4);
            return (((m22496e(d5) - m22496e) * (d - m22497d)) / (m22497d2 - m22497d)) + m22496e;
        }

        @Override // p006b.p021e.p022a.p023a.C0945c
        /* renamed from: b */
        public double mo22498b(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > f4971e) {
                d2 *= 0.5d;
                d3 = m22497d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (m22496e(d5) - m22496e(d4)) / (m22497d(d5) - m22497d(d4));
        }
    }

    /* renamed from: c */
    public static C0945c m22500c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new C0946a(str);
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
                return new C0946a("cubic(0.4, 0.05, 0.8, 0.7)");
            case 1:
                return new C0946a("cubic(0.0, 0.0, 0.2, 0.95)");
            case 2:
                return new C0946a("cubic(1, 1, 0, 0)");
            case 3:
                return new C0946a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f4968b));
                return f4967a;
        }
    }

    /* renamed from: a */
    public double mo22499a(double d) {
        return d;
    }

    /* renamed from: b */
    public double mo22498b(double d) {
        return 1.0d;
    }

    public String toString() {
        return this.f4969c;
    }
}
