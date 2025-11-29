package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.AbstractC2521y1;

/* renamed from: c.i.a.a.k0 */
/* loaded from: classes.dex */
public class C2090k0 implements AbstractC2047j0 {

    /* renamed from: a */
    private final AbstractC2521y1.C2524c f9199a;

    /* renamed from: b */
    private long f9200b;

    /* renamed from: c */
    private long f9201c;

    public C2090k0() {
        this(15000L, 5000L);
    }

    public C2090k0(long j, long j2) {
        this.f9201c = j;
        this.f9200b = j2;
        this.f9199a = new AbstractC2521y1.C2524c();
    }

    /* renamed from: o */
    private static void m10177o(AbstractC2183m1 abstractC2183m1, long j) {
        long currentPosition = abstractC2183m1.getCurrentPosition() + j;
        long duration = abstractC2183m1.getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        abstractC2183m1.mo8252h(abstractC2183m1.mo8261y(), Math.max(currentPosition, 0L));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: a */
    public boolean mo7846a(AbstractC2183m1 abstractC2183m1, C2048j1 c2048j1) {
        abstractC2183m1.mo8246d(c2048j1);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: b */
    public boolean mo7847b(AbstractC2183m1 abstractC2183m1, int i) {
        abstractC2183m1.mo8234K(i);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: c */
    public boolean mo7848c(AbstractC2183m1 abstractC2183m1) {
        if (!mo7856k() || !abstractC2183m1.mo7437r()) {
            return true;
        }
        m10177o(abstractC2183m1, this.f9201c);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: d */
    public boolean mo7849d() {
        return this.f9200b > 0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: e */
    public boolean mo7850e(AbstractC2183m1 abstractC2183m1) {
        if (!mo7849d() || !abstractC2183m1.mo7437r()) {
            return true;
        }
        m10177o(abstractC2183m1, -this.f9200b);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: f */
    public boolean mo7851f(AbstractC2183m1 abstractC2183m1, int i, long j) {
        abstractC2183m1.mo8252h(i, j);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: g */
    public boolean mo7852g(AbstractC2183m1 abstractC2183m1, boolean z) {
        abstractC2183m1.mo8254l(z);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: h */
    public boolean mo7853h(AbstractC2183m1 abstractC2183m1) {
        abstractC2183m1.mo8247e();
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: i */
    public boolean mo7854i(AbstractC2183m1 abstractC2183m1) {
        AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
        if (!mo8238R.mo9122q() && !abstractC2183m1.mo8248f()) {
            int mo8261y = abstractC2183m1.mo8261y();
            mo8238R.mo9121n(mo8261y, this.f9199a);
            int mo7428E = abstractC2183m1.mo7428E();
            boolean z = this.f9199a.mo9148f() && !this.f9199a.f10813j;
            if (mo7428E != -1 && (abstractC2183m1.getCurrentPosition() <= 3000 || z)) {
                abstractC2183m1.mo8252h(mo7428E, -9223372036854775807L);
            } else if (!z) {
                abstractC2183m1.mo8252h(mo8261y, 0L);
            }
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: j */
    public boolean mo7855j(AbstractC2183m1 abstractC2183m1) {
        AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
        if (!mo8238R.mo9122q() && !abstractC2183m1.mo8248f()) {
            int mo8261y = abstractC2183m1.mo8261y();
            mo8238R.mo9121n(mo8261y, this.f9199a);
            int mo7429L = abstractC2183m1.mo7429L();
            if (mo7429L != -1) {
                abstractC2183m1.mo8252h(mo7429L, -9223372036854775807L);
            } else if (this.f9199a.mo9148f() && this.f9199a.f10814k) {
                abstractC2183m1.mo8252h(mo8261y, -9223372036854775807L);
            }
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: k */
    public boolean mo7856k() {
        return this.f9201c > 0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2047j0
    /* renamed from: l */
    public boolean mo7857l(AbstractC2183m1 abstractC2183m1, boolean z) {
        abstractC2183m1.mo8228B(z);
        return true;
    }

    /* renamed from: m */
    public long mo7963m() {
        return this.f9201c;
    }

    /* renamed from: n */
    public long mo7964n() {
        return this.f9200b;
    }

    @Deprecated
    /* renamed from: p */
    public void mo7965p(long j) {
        this.f9201c = j;
    }

    @Deprecated
    /* renamed from: q */
    public void mo7966q(long j) {
        this.f9200b = j;
    }
}
