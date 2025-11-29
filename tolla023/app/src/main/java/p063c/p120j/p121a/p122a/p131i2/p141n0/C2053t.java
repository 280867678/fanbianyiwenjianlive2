package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.i2.n0.t */
/* loaded from: classes.dex */
public final class C2053t implements AbstractC2041o {

    /* renamed from: a */
    private final C2461b0 f8923a = new C2461b0(10);

    /* renamed from: b */
    private AbstractC1891b0 f8924b;

    /* renamed from: c */
    private boolean f8925c;

    /* renamed from: d */
    private long f8926d;

    /* renamed from: e */
    private int f8927e;

    /* renamed from: f */
    private int f8928f;

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        C2469f.m18564h(this.f8924b);
        if (!this.f8925c) {
            return;
        }
        int m18614a = c2461b0.m18614a();
        int i = this.f8928f;
        if (i < 10) {
            int min = Math.min(m18614a, 10 - i);
            System.arraycopy(c2461b0.m18611d(), c2461b0.m18610e(), this.f8923a.m18611d(), this.f8928f, min);
            if (this.f8928f + min == 10) {
                this.f8923a.m18616P(0);
                if (73 != this.f8923a.m18628D() || 68 != this.f8923a.m18628D() || 51 != this.f8923a.m18628D()) {
                    C2509u.m18303h("Id3Reader", "Discarding invalid ID3 tag");
                    this.f8925c = false;
                    return;
                }
                this.f8923a.m18615Q(3);
                this.f8927e = this.f8923a.m18629C() + 10;
            }
        }
        int min2 = Math.min(m18614a, this.f8927e - this.f8928f);
        this.f8924b.mo12791c(c2461b0, min2);
        this.f8928f += min2;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8925c = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
        int i;
        C2469f.m18564h(this.f8924b);
        if (!this.f8925c || (i = this.f8927e) == 0 || this.f8928f != i) {
            return;
        }
        this.f8924b.mo12785d(this.f8926d, 1, i, 0, null);
        this.f8925c = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 5);
        this.f8924b = mo12816f;
        mo12816f.mo12790e(new C2545v0.C2547b().m18031S(c2033d.m20079b()).m18014e0("application/id3").m18045E());
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f8925c = true;
        this.f8926d = j;
        this.f8927e = 0;
        this.f8928f = 0;
    }
}
