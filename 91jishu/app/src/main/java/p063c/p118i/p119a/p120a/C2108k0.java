package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.AbstractC2539y1;

/* renamed from: c.i.a.a.k0 */
/* loaded from: classes.dex */
public class C2108k0 implements AbstractC2065j0 {

    /* renamed from: a */
    private final AbstractC2539y1.C2542c f9205a;

    /* renamed from: b */
    private long f9206b;

    /* renamed from: c */
    private long f9207c;

    public C2108k0() {
        this(15000L, 5000L);
    }

    public C2108k0(long j, long j2) {
        this.f9207c = j;
        this.f9206b = j2;
        this.f9205a = new AbstractC2539y1.C2542c();
    }

    /* renamed from: o */
    private static void m18644o(AbstractC2201m1 abstractC2201m1, long j) {
        long currentPosition = abstractC2201m1.getCurrentPosition() + j;
        long duration = abstractC2201m1.getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        abstractC2201m1.mo16915h(abstractC2201m1.mo16882y(), Math.max(currentPosition, 0L));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: a */
    public boolean mo18658a(AbstractC2201m1 abstractC2201m1, C2066j1 c2066j1) {
        abstractC2201m1.mo16921d(c2066j1);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: b */
    public boolean mo18657b(AbstractC2201m1 abstractC2201m1, int i) {
        abstractC2201m1.mo16958K(i);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: c */
    public boolean mo18656c(AbstractC2201m1 abstractC2201m1) {
        if (!mo18648k() || !abstractC2201m1.mo18479r()) {
            return true;
        }
        m18644o(abstractC2201m1, this.f9207c);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: d */
    public boolean mo18655d() {
        return this.f9206b > 0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: e */
    public boolean mo18654e(AbstractC2201m1 abstractC2201m1) {
        if (!mo18655d() || !abstractC2201m1.mo18479r()) {
            return true;
        }
        m18644o(abstractC2201m1, -this.f9206b);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: f */
    public boolean mo18653f(AbstractC2201m1 abstractC2201m1, int i, long j) {
        abstractC2201m1.mo16915h(i, j);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: g */
    public boolean mo18652g(AbstractC2201m1 abstractC2201m1, boolean z) {
        abstractC2201m1.mo16907l(z);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: h */
    public boolean mo18651h(AbstractC2201m1 abstractC2201m1) {
        abstractC2201m1.mo16920e();
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: i */
    public boolean mo18650i(AbstractC2201m1 abstractC2201m1) {
        AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
        if (!mo16945R.m16822q() && !abstractC2201m1.mo16919f()) {
            int mo16882y = abstractC2201m1.mo16882y();
            mo16945R.m16823n(mo16882y, this.f9205a);
            int mo18481E = abstractC2201m1.mo18481E();
            boolean z = this.f9205a.m16799f() && !this.f9205a.f10819j;
            if (mo18481E != -1 && (abstractC2201m1.getCurrentPosition() <= 3000 || z)) {
                abstractC2201m1.mo16915h(mo18481E, -9223372036854775807L);
            } else if (!z) {
                abstractC2201m1.mo16915h(mo16882y, 0L);
            }
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: j */
    public boolean mo18649j(AbstractC2201m1 abstractC2201m1) {
        AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
        if (!mo16945R.m16822q() && !abstractC2201m1.mo16919f()) {
            int mo16882y = abstractC2201m1.mo16882y();
            mo16945R.m16823n(mo16882y, this.f9205a);
            int mo18480L = abstractC2201m1.mo18480L();
            if (mo18480L != -1) {
                abstractC2201m1.mo16915h(mo18480L, -9223372036854775807L);
            } else if (this.f9205a.m16799f() && this.f9205a.f10820k) {
                abstractC2201m1.mo16915h(mo16882y, -9223372036854775807L);
            }
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: k */
    public boolean mo18648k() {
        return this.f9207c > 0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2065j0
    /* renamed from: l */
    public boolean mo18647l(AbstractC2201m1 abstractC2201m1, boolean z) {
        abstractC2201m1.mo16975B(z);
        return true;
    }

    /* renamed from: m */
    public long m18646m() {
        return this.f9207c;
    }

    /* renamed from: n */
    public long m18645n() {
        return this.f9206b;
    }

    @Deprecated
    /* renamed from: p */
    public void m18643p(long j) {
        this.f9207c = j;
    }

    @Deprecated
    /* renamed from: q */
    public void m18642q(long j) {
        this.f9206b = j;
    }
}
