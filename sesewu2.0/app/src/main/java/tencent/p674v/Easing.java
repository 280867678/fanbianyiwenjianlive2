package tencent.p674v;

import android.util.Log;
import java.util.Arrays;
import tencent.p583s1.outline;

/* renamed from: tencent.v.c */
/* loaded from: classes.dex */
public class Easing {

    /* renamed from: b */
    public static Easing f21607b = new Easing();

    /* renamed from: c */
    public static String[] f21608c = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: a */
    public String f21609a = "identity";

    /* compiled from: Easing.java */
    /* renamed from: tencent.v.c$a */
    /* loaded from: classes.dex */
    public static class C5691a extends Easing {

        /* renamed from: d */
        public double f21610d;

        /* renamed from: e */
        public double f21611e;

        /* renamed from: f */
        public double f21612f;

        /* renamed from: g */
        public double f21613g;

        public C5691a(String str) {
            this.f21609a = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f21610d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i);
            this.f21611e = Double.parseDouble(str.substring(i, indexOf3).trim());
            int i2 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i2);
            this.f21612f = Double.parseDouble(str.substring(i2, indexOf4).trim());
            int i3 = indexOf4 + 1;
            this.f21613g = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        @Override // tencent.p674v.Easing
        /* renamed from: a */
        public double mo2975a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > 0.01d) {
                d2 *= 0.5d;
                d3 = m2973d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = m2973d(d4);
            double d6 = d3 + d2;
            double d7 = m2973d(d6);
            double e = m2972e(d4);
            return (((d - d5) * (m2972e(d6) - e)) / (d7 - d5)) + e;
        }

        @Override // tencent.p674v.Easing
        /* renamed from: b */
        public double mo2974b(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > 1.0E-4d) {
                d2 *= 0.5d;
                d3 = m2973d(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (m2972e(d5) - m2972e(d4)) / (m2973d(d5) - m2973d(d4));
        }

        /* renamed from: d */
        public final double m2973d(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            double d4 = d2 * d3 * d;
            double d5 = d3 * d * d;
            return (this.f21612f * d5) + (this.f21610d * d4) + (d * d * d);
        }

        /* renamed from: e */
        public final double m2972e(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            double d4 = d2 * d3 * d;
            double d5 = d3 * d * d;
            return (this.f21613g * d5) + (this.f21611e * d4) + (d * d * d);
        }
    }

    /* renamed from: c */
    public static Easing m2976c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new C5691a(str);
        }
        str.hashCode();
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
                return new C5691a("cubic(0.4, 0.05, 0.8, 0.7)");
            case 1:
                return new C5691a("cubic(0.0, 0.0, 0.2, 0.95)");
            case 2:
                return new C5691a("cubic(1, 1, 0, 0)");
            case 3:
                return new C5691a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                StringBuilder T = outline.m3646T("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or ");
                T.append(Arrays.toString(f21608c));
                Log.e("ConstraintSet", T.toString());
                return f21607b;
        }
    }

    /* renamed from: a */
    public double mo2975a(double d) {
        return d;
    }

    /* renamed from: b */
    public double mo2974b(double d) {
        return 1.0d;
    }

    public String toString() {
        return this.f21609a;
    }
}
