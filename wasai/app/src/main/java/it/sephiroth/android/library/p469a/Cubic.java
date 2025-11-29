package it.sephiroth.android.library.p469a;

/* renamed from: it.sephiroth.android.library.a.a */
/* loaded from: classes2.dex */
public class Cubic implements Easing {
    @Override // it.sephiroth.android.library.p469a.Easing
    /* renamed from: a */
    public double mo109a(double d, double d2, double d3, double d4) {
        double d5 = (d / d4) - 1.0d;
        return (d3 * ((d5 * d5 * d5) + 1.0d)) + d2;
    }

    @Override // it.sephiroth.android.library.p469a.Easing
    /* renamed from: b */
    public double mo108b(double d, double d2, double d3, double d4) {
        double d5 = d / (d4 / 2.0d);
        if (d5 < 1.0d) {
            return ((d3 / 2.0d) * d5 * d5 * d5) + d2;
        }
        double d6 = d5 - 2.0d;
        return ((d3 / 2.0d) * ((d6 * d6 * d6) + 2.0d)) + d2;
    }
}
