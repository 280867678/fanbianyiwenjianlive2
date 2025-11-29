package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.k0.r */
/* loaded from: classes.dex */
final class C1943r {

    /* renamed from: a */
    public final C1940o f8499a;

    /* renamed from: b */
    public final int f8500b;

    /* renamed from: c */
    public final long[] f8501c;

    /* renamed from: d */
    public final int[] f8502d;

    /* renamed from: e */
    public final int f8503e;

    /* renamed from: f */
    public final long[] f8504f;

    /* renamed from: g */
    public final int[] f8505g;

    /* renamed from: h */
    public final long f8506h;

    public C1943r(C1940o c1940o, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = false;
        C2427f.m11762a(iArr.length == jArr2.length);
        C2427f.m11762a(jArr.length == jArr2.length);
        C2427f.m11762a(iArr2.length == jArr2.length ? true : z);
        this.f8499a = c1940o;
        this.f8501c = jArr;
        this.f8502d = iArr;
        this.f8503e = i;
        this.f8504f = jArr2;
        this.f8505g = iArr2;
        this.f8506h = j;
        this.f8500b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: a */
    public int mo7738a(long j) {
        for (int m11960h = C2458p0.m11960h(this.f8504f, j, true, false); m11960h >= 0; m11960h--) {
            if ((this.f8505g[m11960h] & 1) != 0) {
                return m11960h;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int mo7739b(long j) {
        for (int m11952d = C2458p0.m11952d(this.f8504f, j, true, false); m11952d < this.f8504f.length; m11952d++) {
            if ((this.f8505g[m11952d] & 1) != 0) {
                return m11952d;
            }
        }
        return -1;
    }
}
