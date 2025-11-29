package p063c.p118i.p119a.p120a.p129i2.p139n0;

import com.p380uc.crashsdk.export.LogType;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1704k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.C1903i;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.n0.k */
/* loaded from: classes.dex */
public final class C2012k implements AbstractC2017o {

    /* renamed from: a */
    private static final byte[] f8728a = {73, 68, 51};

    /* renamed from: b */
    private final boolean f8729b;

    /* renamed from: c */
    private final C2435a0 f8730c;

    /* renamed from: d */
    private final C2437b0 f8731d;

    /* renamed from: e */
    private final String f8732e;

    /* renamed from: f */
    private String f8733f;

    /* renamed from: g */
    private AbstractC1867b0 f8734g;

    /* renamed from: h */
    private AbstractC1867b0 f8735h;

    /* renamed from: i */
    private int f8736i;

    /* renamed from: j */
    private int f8737j;

    /* renamed from: k */
    private int f8738k;

    /* renamed from: l */
    private boolean f8739l;

    /* renamed from: m */
    private boolean f8740m;

    /* renamed from: n */
    private int f8741n;

    /* renamed from: o */
    private int f8742o;

    /* renamed from: p */
    private int f8743p;

    /* renamed from: q */
    private boolean f8744q;

    /* renamed from: r */
    private long f8745r;

    /* renamed from: s */
    private int f8746s;

    /* renamed from: t */
    private long f8747t;

    /* renamed from: u */
    private AbstractC1867b0 f8748u;

    /* renamed from: v */
    private long f8749v;

    public C2012k(boolean z) {
        this(z, null);
    }

    public C2012k(boolean z, String str) {
        this.f8730c = new C2435a0(new byte[7]);
        this.f8731d = new C2437b0(Arrays.copyOf(f8728a, 10));
        m19047s();
        this.f8741n = -1;
        this.f8742o = -1;
        this.f8745r = -9223372036854775807L;
        this.f8729b = z;
        this.f8732e = str;
    }

    @EnsuresNonNull({"output", "currentOutput", "id3Output"})
    /* renamed from: a */
    private void m19060a() {
        C2445f.m17560e(this.f8734g);
        C2476p0.m17387i(this.f8748u);
        C2476p0.m17387i(this.f8735h);
    }

    /* renamed from: g */
    private void m19059g(C2437b0 c2437b0) {
        if (c2437b0.m17607a() == 0) {
            return;
        }
        this.f8730c.f10397a[0] = c2437b0.m17604d()[c2437b0.m17603e()];
        this.f8730c.m17628p(2);
        int m17636h = this.f8730c.m17636h(4);
        int i = this.f8742o;
        if (i != -1 && m17636h != i) {
            m19049q();
            return;
        }
        if (!this.f8740m) {
            this.f8740m = true;
            this.f8741n = this.f8743p;
            this.f8742o = m17636h;
        }
        m19046t();
    }

    /* renamed from: h */
    private boolean m19058h(C2437b0 c2437b0, int i) {
        c2437b0.m17609P(i + 1);
        if (!m19043w(c2437b0, this.f8730c.f10397a, 1)) {
            return false;
        }
        this.f8730c.m17628p(4);
        int m17636h = this.f8730c.m17636h(1);
        int i2 = this.f8741n;
        if (i2 != -1 && m17636h != i2) {
            return false;
        }
        if (this.f8742o != -1) {
            if (!m19043w(c2437b0, this.f8730c.f10397a, 1)) {
                return true;
            }
            this.f8730c.m17628p(2);
            if (this.f8730c.m17636h(4) != this.f8742o) {
                return false;
            }
            c2437b0.m17609P(i + 2);
        }
        if (!m19043w(c2437b0, this.f8730c.f10397a, 4)) {
            return true;
        }
        this.f8730c.m17628p(14);
        int m17636h2 = this.f8730c.m17636h(13);
        if (m17636h2 < 7) {
            return false;
        }
        byte[] m17604d = c2437b0.m17604d();
        int m17602f = c2437b0.m17602f();
        int i3 = i + m17636h2;
        if (i3 >= m17602f) {
            return true;
        }
        if (m17604d[i3] == -1) {
            int i4 = i3 + 1;
            if (i4 == m17602f) {
                return true;
            }
            return m19054l((byte) -1, m17604d[i4]) && ((m17604d[i4] & 8) >> 3) == m17636h;
        } else if (m17604d[i3] != 73) {
            return false;
        } else {
            int i5 = i3 + 1;
            if (i5 == m17602f) {
                return true;
            }
            if (m17604d[i5] != 68) {
                return false;
            }
            int i6 = i3 + 2;
            return i6 == m17602f || m17604d[i6] == 51;
        }
    }

    /* renamed from: i */
    private boolean m19057i(C2437b0 c2437b0, byte[] bArr, int i) {
        int min = Math.min(c2437b0.m17607a(), i - this.f8737j);
        c2437b0.m17598j(bArr, this.f8737j, min);
        int i2 = this.f8737j + min;
        this.f8737j = i2;
        return i2 == i;
    }

    /* renamed from: j */
    private void m19056j(C2437b0 c2437b0) {
        int i;
        byte[] m17604d = c2437b0.m17604d();
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        while (m17603e < m17602f) {
            int i2 = m17603e + 1;
            int i3 = m17604d[m17603e] & 255;
            if (this.f8738k == 512 && m19054l((byte) -1, (byte) i3) && (this.f8740m || m19058h(c2437b0, i2 - 2))) {
                this.f8743p = (i3 & 8) >> 3;
                boolean z = true;
                if ((i3 & 1) != 0) {
                    z = false;
                }
                this.f8739l = z;
                if (!this.f8740m) {
                    m19048r();
                } else {
                    m19046t();
                }
                c2437b0.m17609P(i2);
                return;
            }
            int i4 = this.f8738k;
            int i5 = i3 | i4;
            if (i5 != 329) {
                if (i5 == 511) {
                    this.f8738k = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                } else if (i5 == 836) {
                    i = 1024;
                } else if (i5 == 1075) {
                    m19045u();
                    c2437b0.m17609P(i2);
                    return;
                } else if (i4 != 256) {
                    this.f8738k = LogType.UNEXP;
                    i2--;
                }
                m17603e = i2;
            } else {
                i = LogType.UNEXP_OTHER;
            }
            this.f8738k = i;
            m17603e = i2;
        }
        c2437b0.m17609P(m17603e);
    }

    /* renamed from: l */
    private boolean m19054l(byte b, byte b2) {
        return m19053m(((b & 255) << 8) | (b2 & 255));
    }

    /* renamed from: m */
    public static boolean m19053m(int i) {
        return (i & 65526) == 65520;
    }

    @RequiresNonNull({"output"})
    /* renamed from: n */
    private void m19052n() {
        this.f8730c.m17628p(0);
        if (!this.f8744q) {
            int m17636h = this.f8730c.m17636h(2) + 1;
            if (m17636h != 2) {
                StringBuilder sb = new StringBuilder(61);
                sb.append("Detected audio object type: ");
                sb.append(m17636h);
                sb.append(", but assuming AAC LC.");
                C2485u.m17296h("AdtsReader", sb.toString());
                m17636h = 2;
            }
            this.f8730c.m17626r(5);
            byte[] m20111b = C1704k.m20111b(m17636h, this.f8742o, this.f8730c.m17636h(3));
            C1704k.C1706b m20106g = C1704k.m20106g(m20111b);
            C2521v0 m17038E = new C2521v0.C2523b().m17024S(this.f8733f).m17007e0("audio/mp4a-latm").m17034I(m20106g.f7490c).m17035H(m20106g.f7489b).m17005f0(m20106g.f7488a).m17023T(Collections.singletonList(m20111b)).m17021V(this.f8732e).m17038E();
            this.f8745r = 1024000000 / m17038E.f10682z;
            this.f8734g.mo11880e(m17038E);
            this.f8744q = true;
        } else {
            this.f8730c.m17626r(10);
        }
        this.f8730c.m17626r(4);
        int m17636h2 = (this.f8730c.m17636h(13) - 2) - 5;
        if (this.f8739l) {
            m17636h2 -= 2;
        }
        m19044v(this.f8734g, this.f8745r, 0, m17636h2);
    }

    @RequiresNonNull({"id3Output"})
    /* renamed from: o */
    private void m19051o() {
        this.f8735h.mo11881c(this.f8731d, 10);
        this.f8731d.m17609P(6);
        m19044v(this.f8735h, 0L, 10, this.f8731d.m17622C() + 10);
    }

    @RequiresNonNull({"currentOutput"})
    /* renamed from: p */
    private void m19050p(C2437b0 c2437b0) {
        int min = Math.min(c2437b0.m17607a(), this.f8746s - this.f8737j);
        this.f8748u.mo11881c(c2437b0, min);
        int i = this.f8737j + min;
        this.f8737j = i;
        int i2 = this.f8746s;
        if (i == i2) {
            this.f8748u.mo11875d(this.f8747t, 1, i2, 0, null);
            this.f8747t += this.f8749v;
            m19047s();
        }
    }

    /* renamed from: q */
    private void m19049q() {
        this.f8740m = false;
        m19047s();
    }

    /* renamed from: r */
    private void m19048r() {
        this.f8736i = 1;
        this.f8737j = 0;
    }

    /* renamed from: s */
    private void m19047s() {
        this.f8736i = 0;
        this.f8737j = 0;
        this.f8738k = LogType.UNEXP;
    }

    /* renamed from: t */
    private void m19046t() {
        this.f8736i = 3;
        this.f8737j = 0;
    }

    /* renamed from: u */
    private void m19045u() {
        this.f8736i = 2;
        this.f8737j = f8728a.length;
        this.f8746s = 0;
        this.f8731d.m17609P(0);
    }

    /* renamed from: v */
    private void m19044v(AbstractC1867b0 abstractC1867b0, long j, int i, int i2) {
        this.f8736i = 4;
        this.f8737j = i;
        this.f8748u = abstractC1867b0;
        this.f8749v = j;
        this.f8746s = i2;
    }

    /* renamed from: w */
    private boolean m19043w(C2437b0 c2437b0, byte[] bArr, int i) {
        if (c2437b0.m17607a() < i) {
            return false;
        }
        c2437b0.m17598j(bArr, 0, i);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        m19060a();
        while (c2437b0.m17607a() > 0) {
            int i = this.f8736i;
            if (i == 0) {
                m19056j(c2437b0);
            } else if (i == 1) {
                m19059g(c2437b0);
            } else if (i != 2) {
                if (i == 3) {
                    if (m19057i(c2437b0, this.f8730c.f10397a, this.f8739l ? 7 : 5)) {
                        m19052n();
                    }
                } else if (i != 4) {
                    throw new IllegalStateException();
                } else {
                    m19050p(c2437b0);
                }
            } else if (m19057i(c2437b0, this.f8731d.m17604d(), 10)) {
                m19051o();
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        m19049q();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8733f = c2009d.m19072b();
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 1);
        this.f8734g = mo11906f;
        this.f8748u = mo11906f;
        if (!this.f8729b) {
            this.f8735h = new C1903i();
            return;
        }
        c2009d.m19073a();
        AbstractC1867b0 mo11906f2 = abstractC1962l.mo11906f(c2009d.m19071c(), 5);
        this.f8735h = mo11906f2;
        mo11906f2.mo11880e(new C2521v0.C2523b().m17024S(c2009d.m19072b()).m17007e0("application/id3").m17038E());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8747t = j;
    }

    /* renamed from: k */
    public long m19055k() {
        return this.f8745r;
    }
}
