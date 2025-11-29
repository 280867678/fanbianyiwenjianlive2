package it.sephiroth.android.library.easing;

/* renamed from: it.sephiroth.android.library.easing.m */
/* loaded from: classes.dex */
public class C18622m implements AbstractC18614e {
    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: a */
    public double mo15045a(double d, double d2, double d3, double d4) {
        return (d3 * Math.sin((d / d4) * 1.5707963267948966d)) + d2;
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: b */
    public double mo15044b(double d, double d2, double d3, double d4) {
        return ((-d3) * Math.cos((d / d4) * 1.5707963267948966d)) + d3 + d2;
    }

    @Override // it.sephiroth.android.library.easing.AbstractC18614e
    /* renamed from: c */
    public double mo15043c(double d, double d2, double d3, double d4) {
        return (((-d3) / 2.0d) * (Math.cos((d * 3.141592653589793d) / d4) - 1.0d)) + d2;
    }
}
