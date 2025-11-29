package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.d1 */
/* loaded from: classes.dex */
final class C1750d1 {

    /* renamed from: a */
    public final AbstractC2216e0.C2217a f7676a;

    /* renamed from: b */
    public final long f7677b;

    /* renamed from: c */
    public final long f7678c;

    /* renamed from: d */
    public final long f7679d;

    /* renamed from: e */
    public final long f7680e;

    /* renamed from: f */
    public final boolean f7681f;

    /* renamed from: g */
    public final boolean f7682g;

    /* renamed from: h */
    public final boolean f7683h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1750d1(AbstractC2216e0.C2217a c2217a, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        this.f7676a = c2217a;
        this.f7677b = j;
        this.f7678c = j2;
        this.f7679d = j3;
        this.f7680e = j4;
        this.f7681f = z;
        this.f7682g = z2;
        this.f7683h = z3;
    }

    /* renamed from: a */
    public C1750d1 m19891a(long j) {
        return j == this.f7678c ? this : new C1750d1(this.f7676a, this.f7677b, j, this.f7679d, this.f7680e, this.f7681f, this.f7682g, this.f7683h);
    }

    /* renamed from: b */
    public C1750d1 m19890b(long j) {
        return j == this.f7677b ? this : new C1750d1(this.f7676a, j, this.f7678c, this.f7679d, this.f7680e, this.f7681f, this.f7682g, this.f7683h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1750d1.class != obj.getClass()) {
            return false;
        }
        C1750d1 c1750d1 = (C1750d1) obj;
        return this.f7677b == c1750d1.f7677b && this.f7678c == c1750d1.f7678c && this.f7679d == c1750d1.f7679d && this.f7680e == c1750d1.f7680e && this.f7681f == c1750d1.f7681f && this.f7682g == c1750d1.f7682g && this.f7683h == c1750d1.f7683h && C2476p0.m17401b(this.f7676a, c1750d1.f7676a);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f7676a.hashCode()) * 31) + ((int) this.f7677b)) * 31) + ((int) this.f7678c)) * 31) + ((int) this.f7679d)) * 31) + ((int) this.f7680e)) * 31) + (this.f7681f ? 1 : 0)) * 31) + (this.f7682g ? 1 : 0)) * 31) + (this.f7683h ? 1 : 0);
    }
}
