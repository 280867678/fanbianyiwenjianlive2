package it.sephiroth.android.library.easing;

/* renamed from: it.sephiroth.android.library.easing.i */
/* loaded from: classes.dex */
public class C18618i implements AbstractC18614e {
    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: a */
    public double mo15045a(double d, double d2, double d3, double d4) {
        double d5 = d / d4;
        return ((-d3) * d5 * (d5 - 2.0d)) + d2;
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: b */
    public double mo15044b(double d, double d2, double d3, double d4) {
        double d5 = d / d4;
        return (d3 * d5 * d5) + d2;
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: c */
    public double mo15043c(double d, double d2, double d3, double d4) {
        double d5;
        double d6 = d / (d4 / 2.0d);
        if (d6 < 1.0d) {
            d5 = (d3 / 2.0d) * d6;
        } else {
            d5 = (-d3) / 2.0d;
            double d7 = d6 - 1.0d;
            d6 = (d7 * (d7 - 2.0d)) - 1.0d;
        }
        return (d5 * d6) + d2;
    }
}
