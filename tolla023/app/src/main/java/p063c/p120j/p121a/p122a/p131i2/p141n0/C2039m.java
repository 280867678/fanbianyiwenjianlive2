package p063c.p120j.p121a.p122a.p131i2.p141n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1706a0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.n0.m */
/* loaded from: classes.dex */
public final class C2039m implements AbstractC2041o {

    /* renamed from: b */
    private final String f8783b;

    /* renamed from: c */
    private String f8784c;

    /* renamed from: d */
    private AbstractC1891b0 f8785d;

    /* renamed from: f */
    private int f8787f;

    /* renamed from: g */
    private int f8788g;

    /* renamed from: h */
    private long f8789h;

    /* renamed from: i */
    private C2545v0 f8790i;

    /* renamed from: j */
    private int f8791j;

    /* renamed from: k */
    private long f8792k;

    /* renamed from: a */
    private final C2461b0 f8782a = new C2461b0(new byte[18]);

    /* renamed from: e */
    private int f8786e = 0;

    public C2039m(String str) {
        this.f8783b = str;
    }

    /* renamed from: a */
    private boolean m20041a(C2461b0 c2461b0, byte[] bArr, int i) {
        int min = Math.min(c2461b0.m18614a(), i - this.f8787f);
        c2461b0.m18605j(bArr, this.f8787f, min);
        int i2 = this.f8787f + min;
        this.f8787f = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m20040g() {
        byte[] m18611d = this.f8782a.m18611d();
        if (this.f8790i == null) {
            C2545v0 m21189g = C1706a0.m21189g(m18611d, this.f8784c, this.f8783b, null);
            this.f8790i = m21189g;
            this.f8785d.mo12790e(m21189g);
        }
        this.f8791j = C1706a0.m21195a(m18611d);
        this.f8789h = (int) ((C1706a0.m21190f(m18611d) * 1000000) / this.f8790i.f10710z);
    }

    /* renamed from: h */
    private boolean m20039h(C2461b0 c2461b0) {
        while (c2461b0.m18614a() > 0) {
            int i = this.f8788g << 8;
            this.f8788g = i;
            int m18628D = i | c2461b0.m18628D();
            this.f8788g = m18628D;
            if (C1706a0.m21192d(m18628D)) {
                byte[] m18611d = this.f8782a.m18611d();
                int i2 = this.f8788g;
                m18611d[0] = (byte) ((i2 >> 24) & 255);
                m18611d[1] = (byte) ((i2 >> 16) & 255);
                m18611d[2] = (byte) ((i2 >> 8) & 255);
                m18611d[3] = (byte) (i2 & 255);
                this.f8787f = 4;
                this.f8788g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        C2469f.m18564h(this.f8785d);
        while (c2461b0.m18614a() > 0) {
            int i = this.f8786e;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    int min = Math.min(c2461b0.m18614a(), this.f8791j - this.f8787f);
                    this.f8785d.mo12791c(c2461b0, min);
                    int i2 = this.f8787f + min;
                    this.f8787f = i2;
                    int i3 = this.f8791j;
                    if (i2 == i3) {
                        this.f8785d.mo12785d(this.f8792k, 1, i3, 0, null);
                        this.f8792k += this.f8789h;
                        this.f8786e = 0;
                    }
                } else if (m20041a(c2461b0, this.f8782a.m18611d(), 18)) {
                    m20040g();
                    this.f8782a.m18616P(0);
                    this.f8785d.mo12791c(this.f8782a, 18);
                    this.f8786e = 2;
                }
            } else if (m20039h(c2461b0)) {
                this.f8786e = 1;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8786e = 0;
        this.f8787f = 0;
        this.f8788g = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8784c = c2033d.m20079b();
        this.f8785d = abstractC1986l.mo12816f(c2033d.m20078c(), 1);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8792k = j;
    }
}
