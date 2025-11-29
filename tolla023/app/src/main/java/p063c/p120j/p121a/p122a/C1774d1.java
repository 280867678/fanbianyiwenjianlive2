package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.d1 */
/* loaded from: classes.dex */
final class C1774d1 {

    /* renamed from: a */
    public final AbstractC2240e0.C2241a f7704a;

    /* renamed from: b */
    public final long f7705b;

    /* renamed from: c */
    public final long f7706c;

    /* renamed from: d */
    public final long f7707d;

    /* renamed from: e */
    public final long f7708e;

    /* renamed from: f */
    public final boolean f7709f;

    /* renamed from: g */
    public final boolean f7710g;

    /* renamed from: h */
    public final boolean f7711h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1774d1(AbstractC2240e0.C2241a c2241a, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        this.f7704a = c2241a;
        this.f7705b = j;
        this.f7706c = j2;
        this.f7707d = j3;
        this.f7708e = j4;
        this.f7709f = z;
        this.f7710g = z2;
        this.f7711h = z3;
    }

    /* renamed from: a */
    public C1774d1 m20898a(long j) {
        return j == this.f7706c ? this : new C1774d1(this.f7704a, this.f7705b, j, this.f7707d, this.f7708e, this.f7709f, this.f7710g, this.f7711h);
    }

    /* renamed from: b */
    public C1774d1 m20897b(long j) {
        return j == this.f7705b ? this : new C1774d1(this.f7704a, j, this.f7706c, this.f7707d, this.f7708e, this.f7709f, this.f7710g, this.f7711h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1774d1.class != obj.getClass()) {
            return false;
        }
        C1774d1 c1774d1 = (C1774d1) obj;
        return this.f7705b == c1774d1.f7705b && this.f7706c == c1774d1.f7706c && this.f7707d == c1774d1.f7707d && this.f7708e == c1774d1.f7708e && this.f7709f == c1774d1.f7709f && this.f7710g == c1774d1.f7710g && this.f7711h == c1774d1.f7711h && C2500p0.m18408b(this.f7704a, c1774d1.f7704a);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f7704a.hashCode()) * 31) + ((int) this.f7705b)) * 31) + ((int) this.f7706c)) * 31) + ((int) this.f7707d)) * 31) + ((int) this.f7708e)) * 31) + (this.f7709f ? 1 : 0)) * 31) + (this.f7710g ? 1 : 0)) * 31) + (this.f7711h ? 1 : 0);
    }
}
