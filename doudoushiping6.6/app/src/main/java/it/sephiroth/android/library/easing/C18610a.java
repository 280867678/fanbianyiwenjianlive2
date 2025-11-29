package it.sephiroth.android.library.easing;

/* renamed from: it.sephiroth.android.library.easing.a */
/* loaded from: classes.dex */
public class C18610a implements AbstractC18614e {
    /* renamed from: a */
    public double m15052a(double d, double d2, double d3, double d4, double d5) {
        if (d5 == 0.0d) {
            d5 = 1.70158d;
        }
        double d6 = d / d4;
        return (d3 * d6 * d6 * (((1.0d + d5) * d6) - d5)) + d2;
    }

    /* renamed from: b */
    public double m15051b(double d, double d2, double d3, double d4, double d5) {
        if (d5 == 0.0d) {
            d5 = 1.70158d;
        }
        double d6 = (d / d4) - 1.0d;
        return (d3 * ((d6 * d6 * (((d5 + 1.0d) * d6) + d5)) + 1.0d)) + d2;
    }

    /* renamed from: c */
    public double m15050c(double d, double d2, double d3, double d4, double d5) {
        double d6 = d5 == 0.0d ? 1.70158d : d5;
        double d7 = d / (d4 / 2.0d);
        if (d7 < 1.0d) {
            double d8 = d6 * 1.525d;
            return ((d3 / 2.0d) * d7 * d7 * (((1.0d + d8) * d7) - d8)) + d2;
        }
        double d9 = d7 - 2.0d;
        double d10 = d6 * 1.525d;
        return ((d3 / 2.0d) * ((d9 * d9 * (((1.0d + d10) * d9) + d10)) + 2.0d)) + d2;
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: a */
    public double mo15045a(double d, double d2, double d3, double d4) {
        return m15051b(d, d2, d3, d4, 0.0d);
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: b */
    public double mo15044b(double d, double d2, double d3, double d4) {
        return m15052a(d, d2, d3, d4, 0.0d);
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: c */
    public double mo15043c(double d, double d2, double d3, double d4) {
        return m15050c(d, d2, d3, d4, 0.9d);
    }
}
