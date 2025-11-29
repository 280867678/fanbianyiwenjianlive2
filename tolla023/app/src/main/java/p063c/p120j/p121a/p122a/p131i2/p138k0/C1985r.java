package p063c.p120j.p121a.p122a.p131i2.p138k0;

import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.k0.r */
/* loaded from: classes.dex */
final class C1985r {

    /* renamed from: a */
    public final C1982o f8533a;

    /* renamed from: b */
    public final int f8534b;

    /* renamed from: c */
    public final long[] f8535c;

    /* renamed from: d */
    public final int[] f8536d;

    /* renamed from: e */
    public final int f8537e;

    /* renamed from: f */
    public final long[] f8538f;

    /* renamed from: g */
    public final int[] f8539g;

    /* renamed from: h */
    public final long f8540h;

    public C1985r(C1982o c1982o, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = false;
        C2469f.m18571a(iArr.length == jArr2.length);
        C2469f.m18571a(jArr.length == jArr2.length);
        C2469f.m18571a(iArr2.length == jArr2.length ? true : z);
        this.f8533a = c1982o;
        this.f8535c = jArr;
        this.f8536d = iArr;
        this.f8537e = i;
        this.f8538f = jArr2;
        this.f8539g = iArr2;
        this.f8540h = j;
        this.f8534b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: a */
    public int m20198a(long j) {
        for (int m18396h = C2500p0.m18396h(this.f8538f, j, true, false); m18396h >= 0; m18396h--) {
            if ((this.f8539g[m18396h] & 1) != 0) {
                return m18396h;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m20197b(long j) {
        for (int m18404d = C2500p0.m18404d(this.f8538f, j, true, false); m18404d < this.f8538f.length; m18404d++) {
            if ((this.f8539g[m18404d] & 1) != 0) {
                return m18404d;
            }
        }
        return -1;
    }
}
