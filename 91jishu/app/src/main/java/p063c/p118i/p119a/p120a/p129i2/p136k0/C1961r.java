package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.k0.r */
/* loaded from: classes.dex */
final class C1961r {

    /* renamed from: a */
    public final C1958o f8505a;

    /* renamed from: b */
    public final int f8506b;

    /* renamed from: c */
    public final long[] f8507c;

    /* renamed from: d */
    public final int[] f8508d;

    /* renamed from: e */
    public final int f8509e;

    /* renamed from: f */
    public final long[] f8510f;

    /* renamed from: g */
    public final int[] f8511g;

    /* renamed from: h */
    public final long f8512h;

    public C1961r(C1958o c1958o, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = false;
        C2445f.m17564a(iArr.length == jArr2.length);
        C2445f.m17564a(jArr.length == jArr2.length);
        C2445f.m17564a(iArr2.length == jArr2.length ? true : z);
        this.f8505a = c1958o;
        this.f8507c = jArr;
        this.f8508d = iArr;
        this.f8509e = i;
        this.f8510f = jArr2;
        this.f8511g = iArr2;
        this.f8512h = j;
        this.f8506b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: a */
    public int m19191a(long j) {
        for (int m17389h = C2476p0.m17389h(this.f8510f, j, true, false); m17389h >= 0; m17389h--) {
            if ((this.f8511g[m17389h] & 1) != 0) {
                return m17389h;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m19190b(long j) {
        for (int m17397d = C2476p0.m17397d(this.f8510f, j, true, false); m17397d < this.f8510f.length; m17397d++) {
            if ((this.f8511g[m17397d] & 1) != 0) {
                return m17397d;
            }
        }
        return -1;
    }
}
