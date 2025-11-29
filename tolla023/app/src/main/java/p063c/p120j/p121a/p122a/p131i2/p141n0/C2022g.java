package p063c.p120j.p121a.p122a.p131i2.p141n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1732l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.n0.g */
/* loaded from: classes.dex */
public final class C2022g implements AbstractC2041o {

    /* renamed from: a */
    private final C2459a0 f8666a;

    /* renamed from: b */
    private final C2461b0 f8667b;

    /* renamed from: c */
    private final String f8668c;

    /* renamed from: d */
    private String f8669d;

    /* renamed from: e */
    private AbstractC1891b0 f8670e;

    /* renamed from: f */
    private int f8671f;

    /* renamed from: g */
    private int f8672g;

    /* renamed from: h */
    private boolean f8673h;

    /* renamed from: i */
    private long f8674i;

    /* renamed from: j */
    private C2545v0 f8675j;

    /* renamed from: k */
    private int f8676k;

    /* renamed from: l */
    private long f8677l;

    public C2022g() {
        this(null);
    }

    public C2022g(String str) {
        C2459a0 c2459a0 = new C2459a0(new byte[128]);
        this.f8666a = c2459a0;
        this.f8667b = new C2461b0(c2459a0.f10425a);
        this.f8671f = 0;
        this.f8668c = str;
    }

    /* renamed from: a */
    private boolean m20118a(C2461b0 c2461b0, byte[] bArr, int i) {
        int min = Math.min(c2461b0.m18614a(), i - this.f8672g);
        c2461b0.m18605j(bArr, this.f8672g, min);
        int i2 = this.f8672g + min;
        this.f8672g = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m20117g() {
        this.f8666a.m18635p(0);
        C1732l.C1734b m21106e = C1732l.m21106e(this.f8666a);
        C2545v0 c2545v0 = this.f8675j;
        if (c2545v0 == null || m21106e.f7528d != c2545v0.f10709y || m21106e.f7527c != c2545v0.f10710z || !C2500p0.m18408b(m21106e.f7525a, c2545v0.f10696l)) {
            C2545v0 m18045E = new C2545v0.C2547b().m18031S(this.f8669d).m18014e0(m21106e.f7525a).m18042H(m21106e.f7528d).m18012f0(m21106e.f7527c).m18028V(this.f8668c).m18045E();
            this.f8675j = m18045E;
            this.f8670e.mo12790e(m18045E);
        }
        this.f8676k = m21106e.f7529e;
        this.f8674i = (m21106e.f7530f * 1000000) / this.f8675j.f10710z;
    }

    /* renamed from: h */
    private boolean m20116h(C2461b0 c2461b0) {
        while (true) {
            boolean z = false;
            if (c2461b0.m18614a() > 0) {
                if (!this.f8673h) {
                    if (c2461b0.m18628D() != 11) {
                        this.f8673h = z;
                    }
                    z = true;
                    this.f8673h = z;
                } else {
                    int m18628D = c2461b0.m18628D();
                    if (m18628D == 119) {
                        this.f8673h = false;
                        return true;
                    }
                    if (m18628D != 11) {
                        this.f8673h = z;
                    }
                    z = true;
                    this.f8673h = z;
                }
            } else {
                return false;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        C2469f.m18564h(this.f8670e);
        while (c2461b0.m18614a() > 0) {
            int i = this.f8671f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(c2461b0.m18614a(), this.f8676k - this.f8672g);
                        this.f8670e.mo12791c(c2461b0, min);
                        int i2 = this.f8672g + min;
                        this.f8672g = i2;
                        int i3 = this.f8676k;
                        if (i2 == i3) {
                            this.f8670e.mo12785d(this.f8677l, 1, i3, 0, null);
                            this.f8677l += this.f8674i;
                            this.f8671f = 0;
                        }
                    }
                } else if (m20118a(c2461b0, this.f8667b.m18611d(), 128)) {
                    m20117g();
                    this.f8667b.m18616P(0);
                    this.f8670e.mo12791c(this.f8667b, 128);
                    this.f8671f = 2;
                }
            } else if (m20116h(c2461b0)) {
                this.f8671f = 1;
                this.f8667b.m18611d()[0] = 11;
                this.f8667b.m18611d()[1] = 119;
                this.f8672g = 2;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8671f = 0;
        this.f8672g = 0;
        this.f8673h = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8669d = c2033d.m20079b();
        this.f8670e = abstractC1986l.mo12816f(c2033d.m20078c(), 1);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8677l = j;
    }
}
