package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.d1 */
/* loaded from: classes.dex */
final class C1732d1 {

    /* renamed from: a */
    public final AbstractC2198e0.C2199a f7670a;

    /* renamed from: b */
    public final long f7671b;

    /* renamed from: c */
    public final long f7672c;

    /* renamed from: d */
    public final long f7673d;

    /* renamed from: e */
    public final long f7674e;

    /* renamed from: f */
    public final boolean f7675f;

    /* renamed from: g */
    public final boolean f7676g;

    /* renamed from: h */
    public final boolean f7677h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1732d1(AbstractC2198e0.C2199a c2199a, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        this.f7670a = c2199a;
        this.f7671b = j;
        this.f7672c = j2;
        this.f7673d = j3;
        this.f7674e = j4;
        this.f7675f = z;
        this.f7676g = z2;
        this.f7677h = z3;
    }

    /* renamed from: a */
    public C1732d1 mo7348a(long j) {
        return j == this.f7672c ? this : new C1732d1(this.f7670a, this.f7671b, j, this.f7673d, this.f7674e, this.f7675f, this.f7676g, this.f7677h);
    }

    /* renamed from: b */
    public C1732d1 mo7349b(long j) {
        return j == this.f7671b ? this : new C1732d1(this.f7670a, j, this.f7672c, this.f7673d, this.f7674e, this.f7675f, this.f7676g, this.f7677h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1732d1.class != obj.getClass()) {
            return false;
        }
        C1732d1 c1732d1 = (C1732d1) obj;
        return this.f7671b == c1732d1.f7671b && this.f7672c == c1732d1.f7672c && this.f7673d == c1732d1.f7673d && this.f7674e == c1732d1.f7674e && this.f7675f == c1732d1.f7675f && this.f7676g == c1732d1.f7676g && this.f7677h == c1732d1.f7677h && C2458p0.m11948b(this.f7670a, c1732d1.f7670a);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f7670a.hashCode()) * 31) + ((int) this.f7671b)) * 31) + ((int) this.f7672c)) * 31) + ((int) this.f7673d)) * 31) + ((int) this.f7674e)) * 31) + (this.f7675f ? 1 : 0)) * 31) + (this.f7676g ? 1 : 0)) * 31) + (this.f7677h ? 1 : 0);
    }
}
