package tencent.p465o7;

import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.ca */
/* loaded from: classes.dex */
public final class C3707ca extends AbstractC3722da {
    public C3707ca(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // tencent.p465o7.AbstractC3722da
    /* renamed from: a */
    public final double mo6297a(Object obj, long j) {
        return Double.longBitsToDouble(m6287k(obj, j));
    }

    @Override // tencent.p465o7.AbstractC3722da
    /* renamed from: b */
    public final float mo6296b(Object obj, long j) {
        return Float.intBitsToFloat(m6288j(obj, j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p465o7.AbstractC3722da
    /* renamed from: c */
    public final void mo6295c(Object obj, long j, boolean z) {
        if (C3737ea.f15640h) {
            C3737ea.m6266c(obj, j, z);
        } else {
            C3737ea.m6265d(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // tencent.p465o7.AbstractC3722da
    /* renamed from: d */
    public final void mo6294d(Object obj, long j, byte b) {
        if (C3737ea.f15640h) {
            C3737ea.m6266c(obj, j, b);
        } else {
            C3737ea.m6265d(obj, j, b);
        }
    }

    @Override // tencent.p465o7.AbstractC3722da
    /* renamed from: e */
    public final void mo6293e(Object obj, long j, double d) {
        m6283o(obj, j, Double.doubleToLongBits(d));
    }

    @Override // tencent.p465o7.AbstractC3722da
    /* renamed from: f */
    public final void mo6292f(Object obj, long j, float f) {
        m6284n(obj, j, Float.floatToIntBits(f));
    }

    @Override // tencent.p465o7.AbstractC3722da
    /* renamed from: g */
    public final boolean mo6291g(Object obj, long j) {
        if (C3737ea.f15640h) {
            return C3737ea.m6254o(obj, j);
        }
        return C3737ea.m6253p(obj, j);
    }
}
