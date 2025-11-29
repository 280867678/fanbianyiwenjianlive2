package it.sephiroth.android.library.easing;

/* renamed from: it.sephiroth.android.library.easing.b */
/* loaded from: classes.dex */
public class C18611b implements AbstractC18614e {
    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: a */
    public double mo15045a(double d, double d2, double d3, double d4) {
        double d5;
        double d6;
        double d7;
        double d8 = d / d4;
        if (d8 < 0.36363636363636365d) {
            d7 = 7.5625d * d8 * d8;
        } else {
            if (d8 < 0.7272727272727273d) {
                double d9 = d8 - 0.5454545454545454d;
                d5 = 7.5625d * d9 * d9;
                d6 = 0.75d;
            } else if (d8 < 0.9090909090909091d) {
                double d10 = d8 - 0.8181818181818182d;
                d5 = 7.5625d * d10 * d10;
                d6 = 0.9375d;
            } else {
                double d11 = d8 - 0.9545454545454546d;
                d5 = 7.5625d * d11 * d11;
                d6 = 0.984375d;
            }
            d7 = d5 + d6;
        }
        return (d3 * d7) + d2;
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: b */
    public double mo15044b(double d, double d2, double d3, double d4) {
        return (d3 - mo15045a(d4 - d, 0.0d, d3, d4)) + d2;
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: c */
    public double mo15043c(double d, double d2, double d3, double d4) {
        double a;
        if (d < d4 / 2.0d) {
            a = mo15044b(d * 2.0d, 0.0d, d3, d4) * 0.5d;
        } else {
            a = (mo15045a((2.0d * d) - d4, 0.0d, d3, d4) * 0.5d) + (d3 * 0.5d);
        }
        return a + d2;
    }
}
