package p063c.p118i.p119a.p120a.p129i2.p139n0;

import com.p381uc.crashsdk.export.LogType;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1686k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.C1885i;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.n0.k */
/* loaded from: classes.dex */
public final class C1994k implements AbstractC1999o {

    /* renamed from: a */
    private static final byte[] f8722a = {73, 68, 51};

    /* renamed from: b */
    private final boolean f8723b;

    /* renamed from: c */
    private final C2417a0 f8724c;

    /* renamed from: d */
    private final C2419b0 f8725d;

    /* renamed from: e */
    private final String f8726e;

    /* renamed from: f */
    private String f8727f;

    /* renamed from: g */
    private AbstractC1849b0 f8728g;

    /* renamed from: h */
    private AbstractC1849b0 f8729h;

    /* renamed from: i */
    private int f8730i;

    /* renamed from: j */
    private int f8731j;

    /* renamed from: k */
    private int f8732k;

    /* renamed from: l */
    private boolean f8733l;

    /* renamed from: m */
    private boolean f8734m;

    /* renamed from: n */
    private int f8735n;

    /* renamed from: o */
    private int f8736o;

    /* renamed from: p */
    private int f8737p;

    /* renamed from: q */
    private boolean f8738q;

    /* renamed from: r */
    private long f8739r;

    /* renamed from: s */
    private int f8740s;

    /* renamed from: t */
    private long f8741t;

    /* renamed from: u */
    private AbstractC1849b0 f8742u;

    /* renamed from: v */
    private long f8743v;

    public C1994k(boolean z) {
        this(z, null);
    }

    public C1994k(boolean z, String str) {
        this.f8724c = new C2417a0(new byte[7]);
        this.f8725d = new C2419b0(Arrays.copyOf(f8722a, 10));
        m9623s();
        this.f8735n = -1;
        this.f8736o = -1;
        this.f8739r = -9223372036854775807L;
        this.f8723b = z;
        this.f8726e = str;
    }

    @EnsuresNonNull({"output", "currentOutput", "id3Output"})
    /* renamed from: a */
    private void m9611a() {
        C2427f.m11766e(this.f8728g);
        C2458p0.m11962i(this.f8742u);
        C2458p0.m11962i(this.f8729h);
    }

    /* renamed from: g */
    private void m9612g(C2419b0 c2419b0) {
        if (c2419b0.mo8867a() == 0) {
            return;
        }
        this.f8724c.f10391a[0] = c2419b0.mo8870d()[c2419b0.mo8871e()];
        this.f8724c.mo8845p(2);
        int mo8837h = this.f8724c.mo8837h(4);
        int i = this.f8736o;
        if (i != -1 && mo8837h != i) {
            m9621q();
            return;
        }
        if (!this.f8734m) {
            this.f8734m = true;
            this.f8735n = this.f8737p;
            this.f8736o = mo8837h;
        }
        m9624t();
    }

    /* renamed from: h */
    private boolean m9613h(C2419b0 c2419b0, int i) {
        c2419b0.mo8865P(i + 1);
        if (!m9627w(c2419b0, this.f8724c.f10391a, 1)) {
            return false;
        }
        this.f8724c.mo8845p(4);
        int mo8837h = this.f8724c.mo8837h(1);
        int i2 = this.f8735n;
        if (i2 != -1 && mo8837h != i2) {
            return false;
        }
        if (this.f8736o != -1) {
            if (!m9627w(c2419b0, this.f8724c.f10391a, 1)) {
                return true;
            }
            this.f8724c.mo8845p(2);
            if (this.f8724c.mo8837h(4) != this.f8736o) {
                return false;
            }
            c2419b0.mo8865P(i + 2);
        }
        if (!m9627w(c2419b0, this.f8724c.f10391a, 4)) {
            return true;
        }
        this.f8724c.mo8845p(14);
        int mo8837h2 = this.f8724c.mo8837h(13);
        if (mo8837h2 < 7) {
            return false;
        }
        byte[] mo8870d = c2419b0.mo8870d();
        int mo8872f = c2419b0.mo8872f();
        int i3 = i + mo8837h2;
        if (i3 >= mo8872f) {
            return true;
        }
        if (mo8870d[i3] == -1) {
            int i4 = i3 + 1;
            if (i4 == mo8872f) {
                return true;
            }
            return m9616l((byte) -1, mo8870d[i4]) && ((mo8870d[i4] & 8) >> 3) == mo8837h;
        } else if (mo8870d[i3] != 73) {
            return false;
        } else {
            int i5 = i3 + 1;
            if (i5 == mo8872f) {
                return true;
            }
            if (mo8870d[i5] != 68) {
                return false;
            }
            int i6 = i3 + 2;
            return i6 == mo8872f || mo8870d[i6] == 51;
        }
    }

    /* renamed from: i */
    private boolean m9614i(C2419b0 c2419b0, byte[] bArr, int i) {
        int min = Math.min(c2419b0.mo8867a(), i - this.f8731j);
        c2419b0.mo8876j(bArr, this.f8731j, min);
        int i2 = this.f8731j + min;
        this.f8731j = i2;
        return i2 == i;
    }

    /* renamed from: j */
    private void m9615j(C2419b0 c2419b0) {
        int i;
        byte[] mo8870d = c2419b0.mo8870d();
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        while (mo8871e < mo8872f) {
            int i2 = mo8871e + 1;
            int i3 = mo8870d[mo8871e] & 255;
            if (this.f8732k == 512 && m9616l((byte) -1, (byte) i3) && (this.f8734m || m9613h(c2419b0, i2 - 2))) {
                this.f8737p = (i3 & 8) >> 3;
                boolean z = true;
                if ((i3 & 1) != 0) {
                    z = false;
                }
                this.f8733l = z;
                if (!this.f8734m) {
                    m9622r();
                } else {
                    m9624t();
                }
                c2419b0.mo8865P(i2);
                return;
            }
            int i4 = this.f8732k;
            int i5 = i3 | i4;
            if (i5 != 329) {
                if (i5 == 511) {
                    this.f8732k = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                } else if (i5 == 836) {
                    i = 1024;
                } else if (i5 == 1075) {
                    m9625u();
                    c2419b0.mo8865P(i2);
                    return;
                } else if (i4 != 256) {
                    this.f8732k = LogType.UNEXP;
                    i2--;
                }
                mo8871e = i2;
            } else {
                i = LogType.UNEXP_OTHER;
            }
            this.f8732k = i;
            mo8871e = i2;
        }
        c2419b0.mo8865P(mo8871e);
    }

    /* renamed from: l */
    private boolean m9616l(byte b, byte b2) {
        return m9617m(((b & 255) << 8) | (b2 & 255));
    }

    /* renamed from: m */
    public static boolean m9617m(int i) {
        return (i & 65526) == 65520;
    }

    @RequiresNonNull({"output"})
    /* renamed from: n */
    private void m9618n() {
        this.f8724c.mo8845p(0);
        if (!this.f8738q) {
            int mo8837h = this.f8724c.mo8837h(2) + 1;
            if (mo8837h != 2) {
                StringBuilder sb = new StringBuilder(61);
                sb.append("Detected audio object type: ");
                sb.append(mo8837h);
                sb.append(", but assuming AAC LC.");
                C2467u.m12054h("AdtsReader", sb.toString());
                mo8837h = 2;
            }
            this.f8724c.mo8847r(5);
            byte[] m8123b = C1686k.m8123b(mo8837h, this.f8736o, this.f8724c.mo8837h(3));
            C1686k.C1688b m8128g = C1686k.m8128g(m8123b);
            C2503v0 mo9050E = new C2503v0.C2505b().mo9064S(this.f8727f).mo9076e0("audio/mp4a-latm").mo9054I(m8128g.f7484c).mo9053H(m8128g.f7483b).mo9077f0(m8128g.f7482a).mo9065T(Collections.singletonList(m8123b)).mo9067V(this.f8726e).mo9050E();
            this.f8739r = 1024000000 / mo9050E.f10676z;
            this.f8728g.mo7626e(mo9050E);
            this.f8738q = true;
        } else {
            this.f8724c.mo8847r(10);
        }
        this.f8724c.mo8847r(4);
        int mo8837h2 = (this.f8724c.mo8837h(13) - 2) - 5;
        if (this.f8733l) {
            mo8837h2 -= 2;
        }
        m9626v(this.f8728g, this.f8739r, 0, mo8837h2);
    }

    @RequiresNonNull({"id3Output"})
    /* renamed from: o */
    private void m9619o() {
        this.f8729h.mo7624c(this.f8725d, 10);
        this.f8725d.mo8865P(6);
        m9626v(this.f8729h, 0L, 10, this.f8725d.mo8852C() + 10);
    }

    @RequiresNonNull({"currentOutput"})
    /* renamed from: p */
    private void m9620p(C2419b0 c2419b0) {
        int min = Math.min(c2419b0.mo8867a(), this.f8740s - this.f8731j);
        this.f8742u.mo7624c(c2419b0, min);
        int i = this.f8731j + min;
        this.f8731j = i;
        int i2 = this.f8740s;
        if (i == i2) {
            this.f8742u.mo7625d(this.f8741t, 1, i2, 0, null);
            this.f8741t += this.f8743v;
            m9623s();
        }
    }

    /* renamed from: q */
    private void m9621q() {
        this.f8734m = false;
        m9623s();
    }

    /* renamed from: r */
    private void m9622r() {
        this.f8730i = 1;
        this.f8731j = 0;
    }

    /* renamed from: s */
    private void m9623s() {
        this.f8730i = 0;
        this.f8731j = 0;
        this.f8732k = LogType.UNEXP;
    }

    /* renamed from: t */
    private void m9624t() {
        this.f8730i = 3;
        this.f8731j = 0;
    }

    /* renamed from: u */
    private void m9625u() {
        this.f8730i = 2;
        this.f8731j = f8722a.length;
        this.f8740s = 0;
        this.f8725d.mo8865P(0);
    }

    /* renamed from: v */
    private void m9626v(AbstractC1849b0 abstractC1849b0, long j, int i, int i2) {
        this.f8730i = 4;
        this.f8731j = i;
        this.f8742u = abstractC1849b0;
        this.f8743v = j;
        this.f8740s = i2;
    }

    /* renamed from: w */
    private boolean m9627w(C2419b0 c2419b0, byte[] bArr, int i) {
        if (c2419b0.mo8867a() < i) {
            return false;
        }
        c2419b0.mo8876j(bArr, 0, i);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        m9611a();
        while (c2419b0.mo8867a() > 0) {
            int i = this.f8730i;
            if (i == 0) {
                m9615j(c2419b0);
            } else if (i == 1) {
                m9612g(c2419b0);
            } else if (i != 2) {
                if (i == 3) {
                    if (m9614i(c2419b0, this.f8724c.f10391a, this.f8733l ? 7 : 5)) {
                        m9618n();
                    }
                } else if (i != 4) {
                    throw new IllegalStateException();
                } else {
                    m9620p(c2419b0);
                }
            } else if (m9614i(c2419b0, this.f8725d.mo8870d(), 10)) {
                m9619o();
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        m9621q();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8727f = c1991d.mo7790b();
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 1);
        this.f8728g = mo7663f;
        this.f8742u = mo7663f;
        if (!this.f8723b) {
            this.f8729h = new C1885i();
            return;
        }
        c1991d.mo7789a();
        AbstractC1849b0 mo7663f2 = abstractC1944l.mo7663f(c1991d.mo7791c(), 5);
        this.f8729h = mo7663f2;
        mo7663f2.mo7626e(new C2503v0.C2505b().mo9064S(c1991d.mo7790b()).mo9076e0("application/id3").mo9050E());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8741t = j;
    }

    /* renamed from: k */
    public long mo7792k() {
        return this.f8739r;
    }
}
