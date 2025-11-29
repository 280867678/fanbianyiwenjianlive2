package p063c.p120j.p121a.p122a.p131i2.p141n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1714d0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.n0.v */
/* loaded from: classes.dex */
public final class C2055v implements AbstractC2041o {

    /* renamed from: a */
    private final C2461b0 f8950a;

    /* renamed from: b */
    private final C1714d0.C1715a f8951b;

    /* renamed from: c */
    private final String f8952c;

    /* renamed from: d */
    private AbstractC1891b0 f8953d;

    /* renamed from: e */
    private String f8954e;

    /* renamed from: f */
    private int f8955f;

    /* renamed from: g */
    private int f8956g;

    /* renamed from: h */
    private boolean f8957h;

    /* renamed from: i */
    private boolean f8958i;

    /* renamed from: j */
    private long f8959j;

    /* renamed from: k */
    private int f8960k;

    /* renamed from: l */
    private long f8961l;

    public C2055v() {
        this(null);
    }

    public C2055v(String str) {
        this.f8955f = 0;
        C2461b0 c2461b0 = new C2461b0(4);
        this.f8950a = c2461b0;
        c2461b0.m18611d()[0] = -1;
        this.f8951b = new C1714d0.C1715a();
        this.f8952c = str;
    }

    /* renamed from: a */
    private void m19985a(C2461b0 c2461b0) {
        byte[] m18611d = c2461b0.m18611d();
        int m18609f = c2461b0.m18609f();
        for (int m18610e = c2461b0.m18610e(); m18610e < m18609f; m18610e++) {
            boolean z = (m18611d[m18610e] & 255) == 255;
            boolean z2 = this.f8958i && (m18611d[m18610e] & 224) == 224;
            this.f8958i = z;
            if (z2) {
                c2461b0.m18616P(m18610e + 1);
                this.f8958i = false;
                this.f8950a.m18611d()[1] = m18611d[m18610e];
                this.f8956g = 2;
                this.f8955f = 1;
                return;
            }
        }
        c2461b0.m18616P(m18609f);
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m19979g(C2461b0 c2461b0) {
        int min = Math.min(c2461b0.m18614a(), this.f8960k - this.f8956g);
        this.f8953d.mo12791c(c2461b0, min);
        int i = this.f8956g + min;
        this.f8956g = i;
        int i2 = this.f8960k;
        if (i < i2) {
            return;
        }
        this.f8953d.mo12785d(this.f8961l, 1, i2, 0, null);
        this.f8961l += this.f8959j;
        this.f8956g = 0;
        this.f8955f = 0;
    }

    @RequiresNonNull({"output"})
    /* renamed from: h */
    private void m19978h(C2461b0 c2461b0) {
        int min = Math.min(c2461b0.m18614a(), 4 - this.f8956g);
        c2461b0.m18605j(this.f8950a.m18611d(), this.f8956g, min);
        int i = this.f8956g + min;
        this.f8956g = i;
        if (i < 4) {
            return;
        }
        this.f8950a.m18616P(0);
        if (!this.f8951b.m21165a(this.f8950a.m18601n())) {
            this.f8956g = 0;
            this.f8955f = 1;
            return;
        }
        C1714d0.C1715a c1715a = this.f8951b;
        this.f8960k = c1715a.f7438c;
        if (!this.f8957h) {
            this.f8959j = (c1715a.f7442g * 1000000) / c1715a.f7439d;
            this.f8953d.mo12790e(new C2545v0.C2547b().m18031S(this.f8954e).m18014e0(this.f8951b.f7437b).m18027W(4096).m18042H(this.f8951b.f7440e).m18012f0(this.f8951b.f7439d).m18028V(this.f8952c).m18045E());
            this.f8957h = true;
        }
        this.f8950a.m18616P(0);
        this.f8953d.mo12791c(this.f8950a, 4);
        this.f8955f = 2;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        C2469f.m18564h(this.f8953d);
        while (c2461b0.m18614a() > 0) {
            int i = this.f8955f;
            if (i == 0) {
                m19985a(c2461b0);
            } else if (i == 1) {
                m19978h(c2461b0);
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                m19979g(c2461b0);
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8955f = 0;
        this.f8956g = 0;
        this.f8958i = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8954e = c2033d.m20079b();
        this.f8953d = abstractC1986l.mo12816f(c2033d.m20078c(), 1);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8961l = j;
    }
}
