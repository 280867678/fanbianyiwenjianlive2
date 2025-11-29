package p063c.p120j.p121a.p122a.p131i2.p141n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1735m;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.n0.i */
/* loaded from: classes.dex */
public final class C2028i implements AbstractC2041o {

    /* renamed from: a */
    private final C2459a0 f8718a;

    /* renamed from: b */
    private final C2461b0 f8719b;

    /* renamed from: c */
    private final String f8720c;

    /* renamed from: d */
    private String f8721d;

    /* renamed from: e */
    private AbstractC1891b0 f8722e;

    /* renamed from: f */
    private int f8723f;

    /* renamed from: g */
    private int f8724g;

    /* renamed from: h */
    private boolean f8725h;

    /* renamed from: i */
    private boolean f8726i;

    /* renamed from: j */
    private long f8727j;

    /* renamed from: k */
    private C2545v0 f8728k;

    /* renamed from: l */
    private int f8729l;

    /* renamed from: m */
    private long f8730m;

    public C2028i() {
        this(null);
    }

    public C2028i(String str) {
        C2459a0 c2459a0 = new C2459a0(new byte[16]);
        this.f8718a = c2459a0;
        this.f8719b = new C2461b0(c2459a0.f10425a);
        this.f8723f = 0;
        this.f8724g = 0;
        this.f8725h = false;
        this.f8726i = false;
        this.f8720c = str;
    }

    /* renamed from: a */
    private boolean m20083a(C2461b0 c2461b0, byte[] bArr, int i) {
        int min = Math.min(c2461b0.m18614a(), i - this.f8724g);
        c2461b0.m18605j(bArr, this.f8724g, min);
        int i2 = this.f8724g + min;
        this.f8724g = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m20082g() {
        this.f8718a.m18635p(0);
        C1735m.C1737b m21098d = C1735m.m21098d(this.f8718a);
        C2545v0 c2545v0 = this.f8728k;
        if (c2545v0 == null || m21098d.f7534c != c2545v0.f10709y || m21098d.f7533b != c2545v0.f10710z || !"audio/ac4".equals(c2545v0.f10696l)) {
            C2545v0 m18045E = new C2545v0.C2547b().m18031S(this.f8721d).m18014e0("audio/ac4").m18042H(m21098d.f7534c).m18012f0(m21098d.f7533b).m18028V(this.f8720c).m18045E();
            this.f8728k = m18045E;
            this.f8722e.mo12790e(m18045E);
        }
        this.f8729l = m21098d.f7535d;
        this.f8727j = (m21098d.f7536e * 1000000) / this.f8728k.f10710z;
    }

    /* renamed from: h */
    private boolean m20081h(C2461b0 c2461b0) {
        boolean z;
        int m18628D;
        while (true) {
            z = false;
            if (c2461b0.m18614a() <= 0) {
                return false;
            }
            if (!this.f8725h) {
                if (c2461b0.m18628D() == 172) {
                    z = true;
                }
                this.f8725h = z;
            } else {
                m18628D = c2461b0.m18628D();
                this.f8725h = m18628D == 172;
                if (m18628D == 64 || m18628D == 65) {
                    break;
                }
            }
        }
        if (m18628D == 65) {
            z = true;
        }
        this.f8726i = z;
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        C2469f.m18564h(this.f8722e);
        while (c2461b0.m18614a() > 0) {
            int i = this.f8723f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(c2461b0.m18614a(), this.f8729l - this.f8724g);
                        this.f8722e.mo12791c(c2461b0, min);
                        int i2 = this.f8724g + min;
                        this.f8724g = i2;
                        int i3 = this.f8729l;
                        if (i2 == i3) {
                            this.f8722e.mo12785d(this.f8730m, 1, i3, 0, null);
                            this.f8730m += this.f8727j;
                            this.f8723f = 0;
                        }
                    }
                } else if (m20083a(c2461b0, this.f8719b.m18611d(), 16)) {
                    m20082g();
                    this.f8719b.m18616P(0);
                    this.f8722e.mo12791c(this.f8719b, 16);
                    this.f8723f = 2;
                }
            } else if (m20081h(c2461b0)) {
                this.f8723f = 1;
                this.f8719b.m18611d()[0] = -84;
                this.f8719b.m18611d()[1] = (byte) (this.f8726i ? 65 : 64);
                this.f8724g = 2;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8723f = 0;
        this.f8724g = 0;
        this.f8725h = false;
        this.f8726i = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8721d = c2033d.m20079b();
        this.f8722e = abstractC1986l.mo12816f(c2033d.m20078c(), 1);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8730m = j;
    }
}
