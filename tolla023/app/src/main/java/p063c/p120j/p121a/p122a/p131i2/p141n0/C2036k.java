package p063c.p120j.p121a.p122a.p131i2.p141n0;

import com.p385uc.crashsdk.export.LogType;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1728k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.C1927i;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.i2.n0.k */
/* loaded from: classes.dex */
public final class C2036k implements AbstractC2041o {

    /* renamed from: a */
    private static final byte[] f8756a = {73, 68, 51};

    /* renamed from: b */
    private final boolean f8757b;

    /* renamed from: c */
    private final C2459a0 f8758c;

    /* renamed from: d */
    private final C2461b0 f8759d;

    /* renamed from: e */
    private final String f8760e;

    /* renamed from: f */
    private String f8761f;

    /* renamed from: g */
    private AbstractC1891b0 f8762g;

    /* renamed from: h */
    private AbstractC1891b0 f8763h;

    /* renamed from: i */
    private int f8764i;

    /* renamed from: j */
    private int f8765j;

    /* renamed from: k */
    private int f8766k;

    /* renamed from: l */
    private boolean f8767l;

    /* renamed from: m */
    private boolean f8768m;

    /* renamed from: n */
    private int f8769n;

    /* renamed from: o */
    private int f8770o;

    /* renamed from: p */
    private int f8771p;

    /* renamed from: q */
    private boolean f8772q;

    /* renamed from: r */
    private long f8773r;

    /* renamed from: s */
    private int f8774s;

    /* renamed from: t */
    private long f8775t;

    /* renamed from: u */
    private AbstractC1891b0 f8776u;

    /* renamed from: v */
    private long f8777v;

    public C2036k(boolean z) {
        this(z, null);
    }

    public C2036k(boolean z, String str) {
        this.f8758c = new C2459a0(new byte[7]);
        this.f8759d = new C2461b0(Arrays.copyOf(f8756a, 10));
        m20054s();
        this.f8769n = -1;
        this.f8770o = -1;
        this.f8773r = -9223372036854775807L;
        this.f8757b = z;
        this.f8760e = str;
    }

    @EnsuresNonNull({"output", "currentOutput", "id3Output"})
    /* renamed from: a */
    private void m20067a() {
        C2469f.m18567e(this.f8762g);
        C2500p0.m18394i(this.f8776u);
        C2500p0.m18394i(this.f8763h);
    }

    /* renamed from: g */
    private void m20066g(C2461b0 c2461b0) {
        if (c2461b0.m18614a() == 0) {
            return;
        }
        this.f8758c.f10425a[0] = c2461b0.m18611d()[c2461b0.m18610e()];
        this.f8758c.m18635p(2);
        int m18643h = this.f8758c.m18643h(4);
        int i = this.f8770o;
        if (i != -1 && m18643h != i) {
            m20056q();
            return;
        }
        if (!this.f8768m) {
            this.f8768m = true;
            this.f8769n = this.f8771p;
            this.f8770o = m18643h;
        }
        m20053t();
    }

    /* renamed from: h */
    private boolean m20065h(C2461b0 c2461b0, int i) {
        c2461b0.m18616P(i + 1);
        if (!m20050w(c2461b0, this.f8758c.f10425a, 1)) {
            return false;
        }
        this.f8758c.m18635p(4);
        int m18643h = this.f8758c.m18643h(1);
        int i2 = this.f8769n;
        if (i2 != -1 && m18643h != i2) {
            return false;
        }
        if (this.f8770o != -1) {
            if (!m20050w(c2461b0, this.f8758c.f10425a, 1)) {
                return true;
            }
            this.f8758c.m18635p(2);
            if (this.f8758c.m18643h(4) != this.f8770o) {
                return false;
            }
            c2461b0.m18616P(i + 2);
        }
        if (!m20050w(c2461b0, this.f8758c.f10425a, 4)) {
            return true;
        }
        this.f8758c.m18635p(14);
        int m18643h2 = this.f8758c.m18643h(13);
        if (m18643h2 < 7) {
            return false;
        }
        byte[] m18611d = c2461b0.m18611d();
        int m18609f = c2461b0.m18609f();
        int i3 = i + m18643h2;
        if (i3 >= m18609f) {
            return true;
        }
        if (m18611d[i3] == -1) {
            int i4 = i3 + 1;
            if (i4 == m18609f) {
                return true;
            }
            return m20061l((byte) -1, m18611d[i4]) && ((m18611d[i4] & 8) >> 3) == m18643h;
        } else if (m18611d[i3] != 73) {
            return false;
        } else {
            int i5 = i3 + 1;
            if (i5 == m18609f) {
                return true;
            }
            if (m18611d[i5] != 68) {
                return false;
            }
            int i6 = i3 + 2;
            return i6 == m18609f || m18611d[i6] == 51;
        }
    }

    /* renamed from: i */
    private boolean m20064i(C2461b0 c2461b0, byte[] bArr, int i) {
        int min = Math.min(c2461b0.m18614a(), i - this.f8765j);
        c2461b0.m18605j(bArr, this.f8765j, min);
        int i2 = this.f8765j + min;
        this.f8765j = i2;
        return i2 == i;
    }

    /* renamed from: j */
    private void m20063j(C2461b0 c2461b0) {
        int i;
        byte[] m18611d = c2461b0.m18611d();
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        while (m18610e < m18609f) {
            int i2 = m18610e + 1;
            int i3 = m18611d[m18610e] & 255;
            if (this.f8766k == 512 && m20061l((byte) -1, (byte) i3) && (this.f8768m || m20065h(c2461b0, i2 - 2))) {
                this.f8771p = (i3 & 8) >> 3;
                boolean z = true;
                if ((i3 & 1) != 0) {
                    z = false;
                }
                this.f8767l = z;
                if (!this.f8768m) {
                    m20055r();
                } else {
                    m20053t();
                }
                c2461b0.m18616P(i2);
                return;
            }
            int i4 = this.f8766k;
            int i5 = i3 | i4;
            if (i5 != 329) {
                if (i5 == 511) {
                    this.f8766k = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                } else if (i5 == 836) {
                    i = 1024;
                } else if (i5 == 1075) {
                    m20052u();
                    c2461b0.m18616P(i2);
                    return;
                } else if (i4 != 256) {
                    this.f8766k = LogType.UNEXP;
                    i2--;
                }
                m18610e = i2;
            } else {
                i = LogType.UNEXP_OTHER;
            }
            this.f8766k = i;
            m18610e = i2;
        }
        c2461b0.m18616P(m18610e);
    }

    /* renamed from: l */
    private boolean m20061l(byte b, byte b2) {
        return m20060m(((b & 255) << 8) | (b2 & 255));
    }

    /* renamed from: m */
    public static boolean m20060m(int i) {
        return (i & 65526) == 65520;
    }

    @RequiresNonNull({"output"})
    /* renamed from: n */
    private void m20059n() {
        this.f8758c.m18635p(0);
        if (!this.f8772q) {
            int m18643h = this.f8758c.m18643h(2) + 1;
            if (m18643h != 2) {
                StringBuilder sb = new StringBuilder(61);
                sb.append("Detected audio object type: ");
                sb.append(m18643h);
                sb.append(", but assuming AAC LC.");
                C2509u.m18303h("AdtsReader", sb.toString());
                m18643h = 2;
            }
            this.f8758c.m18633r(5);
            byte[] m21118b = C1728k.m21118b(m18643h, this.f8770o, this.f8758c.m18643h(3));
            C1728k.C1730b m21113g = C1728k.m21113g(m21118b);
            C2545v0 m18045E = new C2545v0.C2547b().m18031S(this.f8761f).m18014e0("audio/mp4a-latm").m18041I(m21113g.f7518c).m18042H(m21113g.f7517b).m18012f0(m21113g.f7516a).m18030T(Collections.singletonList(m21118b)).m18028V(this.f8760e).m18045E();
            this.f8773r = 1024000000 / m18045E.f10710z;
            this.f8762g.mo12790e(m18045E);
            this.f8772q = true;
        } else {
            this.f8758c.m18633r(10);
        }
        this.f8758c.m18633r(4);
        int m18643h2 = (this.f8758c.m18643h(13) - 2) - 5;
        if (this.f8767l) {
            m18643h2 -= 2;
        }
        m20051v(this.f8762g, this.f8773r, 0, m18643h2);
    }

    @RequiresNonNull({"id3Output"})
    /* renamed from: o */
    private void m20058o() {
        this.f8763h.mo12791c(this.f8759d, 10);
        this.f8759d.m18616P(6);
        m20051v(this.f8763h, 0L, 10, this.f8759d.m18629C() + 10);
    }

    @RequiresNonNull({"currentOutput"})
    /* renamed from: p */
    private void m20057p(C2461b0 c2461b0) {
        int min = Math.min(c2461b0.m18614a(), this.f8774s - this.f8765j);
        this.f8776u.mo12791c(c2461b0, min);
        int i = this.f8765j + min;
        this.f8765j = i;
        int i2 = this.f8774s;
        if (i == i2) {
            this.f8776u.mo12785d(this.f8775t, 1, i2, 0, null);
            this.f8775t += this.f8777v;
            m20054s();
        }
    }

    /* renamed from: q */
    private void m20056q() {
        this.f8768m = false;
        m20054s();
    }

    /* renamed from: r */
    private void m20055r() {
        this.f8764i = 1;
        this.f8765j = 0;
    }

    /* renamed from: s */
    private void m20054s() {
        this.f8764i = 0;
        this.f8765j = 0;
        this.f8766k = LogType.UNEXP;
    }

    /* renamed from: t */
    private void m20053t() {
        this.f8764i = 3;
        this.f8765j = 0;
    }

    /* renamed from: u */
    private void m20052u() {
        this.f8764i = 2;
        this.f8765j = f8756a.length;
        this.f8774s = 0;
        this.f8759d.m18616P(0);
    }

    /* renamed from: v */
    private void m20051v(AbstractC1891b0 abstractC1891b0, long j, int i, int i2) {
        this.f8764i = 4;
        this.f8765j = i;
        this.f8776u = abstractC1891b0;
        this.f8777v = j;
        this.f8774s = i2;
    }

    /* renamed from: w */
    private boolean m20050w(C2461b0 c2461b0, byte[] bArr, int i) {
        if (c2461b0.m18614a() < i) {
            return false;
        }
        c2461b0.m18605j(bArr, 0, i);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        m20067a();
        while (c2461b0.m18614a() > 0) {
            int i = this.f8764i;
            if (i == 0) {
                m20063j(c2461b0);
            } else if (i == 1) {
                m20066g(c2461b0);
            } else if (i != 2) {
                if (i == 3) {
                    if (m20064i(c2461b0, this.f8758c.f10425a, this.f8767l ? 7 : 5)) {
                        m20059n();
                    }
                } else if (i != 4) {
                    throw new IllegalStateException();
                } else {
                    m20057p(c2461b0);
                }
            } else if (m20064i(c2461b0, this.f8759d.m18611d(), 10)) {
                m20058o();
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        m20056q();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8761f = c2033d.m20079b();
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 1);
        this.f8762g = mo12816f;
        this.f8776u = mo12816f;
        if (!this.f8757b) {
            this.f8763h = new C1927i();
            return;
        }
        c2033d.m20080a();
        AbstractC1891b0 mo12816f2 = abstractC1986l.mo12816f(c2033d.m20078c(), 5);
        this.f8763h = mo12816f2;
        mo12816f2.mo12790e(new C2545v0.C2547b().m18031S(c2033d.m20079b()).m18014e0("application/id3").m18045E());
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8775t = j;
    }

    /* renamed from: k */
    public long m20062k() {
        return this.f8773r;
    }
}
