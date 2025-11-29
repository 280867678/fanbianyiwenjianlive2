package p063c.p120j.p121a.p122a.p131i2.p141n0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.n0.x */
/* loaded from: classes.dex */
public final class C2057x implements AbstractC2014c0 {

    /* renamed from: a */
    private C2545v0 f8967a;

    /* renamed from: b */
    private C2491m0 f8968b;

    /* renamed from: c */
    private AbstractC1891b0 f8969c;

    public C2057x(String str) {
        this.f8967a = new C2545v0.C2547b().m18014e0(str).m18045E();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    /* renamed from: c */
    private void m19970c() {
        C2469f.m18564h(this.f8968b);
        C2500p0.m18394i(this.f8969c);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2014c0
    /* renamed from: a */
    public void mo19972a(C2491m0 c2491m0, AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        this.f8968b = c2491m0;
        c2033d.m20080a();
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 5);
        this.f8969c = mo12816f;
        mo12816f.mo12790e(this.f8967a);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2014c0
    /* renamed from: b */
    public void mo19971b(C2461b0 c2461b0) {
        m19970c();
        long m18491e = this.f8968b.m18491e();
        if (m18491e == -9223372036854775807L) {
            return;
        }
        C2545v0 c2545v0 = this.f8967a;
        if (m18491e != c2545v0.f10700p) {
            C2545v0 m18045E = c2545v0.m18052n().m18006i0(m18491e).m18045E();
            this.f8967a = m18045E;
            this.f8969c.mo12790e(m18045E);
        }
        int m18614a = c2461b0.m18614a();
        this.f8969c.mo12791c(c2461b0, m18614a);
        this.f8969c.mo12785d(this.f8968b.m18492d(), 1, m18614a, 0, null);
    }
}
