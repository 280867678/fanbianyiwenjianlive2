package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2439c0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: c.i.a.a.i2.n0.s */
/* loaded from: classes.dex */
public final class C2027s implements AbstractC2017o {

    /* renamed from: a */
    private final C1994e0 f8868a;

    /* renamed from: b */
    private String f8869b;

    /* renamed from: c */
    private AbstractC1867b0 f8870c;

    /* renamed from: d */
    private C2028a f8871d;

    /* renamed from: e */
    private boolean f8872e;

    /* renamed from: l */
    private long f8879l;

    /* renamed from: m */
    private long f8880m;

    /* renamed from: f */
    private final boolean[] f8873f = new boolean[3];

    /* renamed from: g */
    private final C2032w f8874g = new C2032w(32, 128);

    /* renamed from: h */
    private final C2032w f8875h = new C2032w(33, 128);

    /* renamed from: i */
    private final C2032w f8876i = new C2032w(34, 128);

    /* renamed from: j */
    private final C2032w f8877j = new C2032w(39, 128);

    /* renamed from: k */
    private final C2032w f8878k = new C2032w(40, 128);

    /* renamed from: n */
    private final C2437b0 f8881n = new C2437b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.s$a */
    /* loaded from: classes.dex */
    public static final class C2028a {

        /* renamed from: a */
        private final AbstractC1867b0 f8882a;

        /* renamed from: b */
        private long f8883b;

        /* renamed from: c */
        private boolean f8884c;

        /* renamed from: d */
        private int f8885d;

        /* renamed from: e */
        private long f8886e;

        /* renamed from: f */
        private boolean f8887f;

        /* renamed from: g */
        private boolean f8888g;

        /* renamed from: h */
        private boolean f8889h;

        /* renamed from: i */
        private boolean f8890i;

        /* renamed from: j */
        private boolean f8891j;

        /* renamed from: k */
        private long f8892k;

        /* renamed from: l */
        private long f8893l;

        /* renamed from: m */
        private boolean f8894m;

        public C2028a(AbstractC1867b0 abstractC1867b0) {
            this.f8882a = abstractC1867b0;
        }

        /* renamed from: b */
        private static boolean m18992b(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        /* renamed from: c */
        private static boolean m18991c(int i) {
            return i < 32 || i == 40;
        }

        /* renamed from: d */
        private void m18990d(int i) {
            boolean z = this.f8894m;
            this.f8882a.mo11875d(this.f8893l, z ? 1 : 0, (int) (this.f8883b - this.f8892k), i, null);
        }

        /* renamed from: a */
        public void m18993a(long j, int i, boolean z) {
            if (this.f8891j && this.f8888g) {
                this.f8894m = this.f8884c;
                this.f8891j = false;
            } else if (!this.f8889h && !this.f8888g) {
            } else {
                if (z && this.f8890i) {
                    m18990d(i + ((int) (j - this.f8883b)));
                }
                this.f8892k = this.f8883b;
                this.f8893l = this.f8886e;
                this.f8894m = this.f8884c;
                this.f8890i = true;
            }
        }

        /* renamed from: e */
        public void m18989e(byte[] bArr, int i, int i2) {
            if (this.f8887f) {
                int i3 = this.f8885d;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.f8885d = i3 + (i2 - i);
                    return;
                }
                this.f8888g = (bArr[i4] & 128) != 0;
                this.f8887f = false;
            }
        }

        /* renamed from: f */
        public void m18988f() {
            this.f8887f = false;
            this.f8888g = false;
            this.f8889h = false;
            this.f8890i = false;
            this.f8891j = false;
        }

        /* renamed from: g */
        public void m18987g(long j, int i, int i2, long j2, boolean z) {
            boolean z2 = false;
            this.f8888g = false;
            this.f8889h = false;
            this.f8886e = j2;
            this.f8885d = 0;
            this.f8883b = j;
            if (!m18991c(i2)) {
                if (this.f8890i && !this.f8891j) {
                    if (z) {
                        m18990d(i);
                    }
                    this.f8890i = false;
                }
                if (m18992b(i2)) {
                    this.f8889h = !this.f8891j;
                    this.f8891j = true;
                }
            }
            boolean z3 = i2 >= 16 && i2 <= 21;
            this.f8884c = z3;
            if (z3 || i2 <= 9) {
                z2 = true;
            }
            this.f8887f = z2;
        }
    }

    public C2027s(C1994e0 c1994e0) {
        this.f8868a = c1994e0;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    /* renamed from: a */
    private void m19000a() {
        C2445f.m17557h(this.f8870c);
        C2476p0.m17387i(this.f8871d);
    }

    @RequiresNonNull({"output", "sampleReader"})
    /* renamed from: g */
    private void m18999g(long j, int i, int i2, long j2) {
        this.f8871d.m18993a(j, i, this.f8872e);
        if (!this.f8872e) {
            this.f8874g.m18969b(i2);
            this.f8875h.m18969b(i2);
            this.f8876i.m18969b(i2);
            if (this.f8874g.m18968c() && this.f8875h.m18968c() && this.f8876i.m18968c()) {
                this.f8870c.mo11880e(m18997i(this.f8869b, this.f8874g, this.f8875h, this.f8876i));
                this.f8872e = true;
            }
        }
        if (this.f8877j.m18969b(i2)) {
            C2032w c2032w = this.f8877j;
            this.f8881n.m17611N(this.f8877j.f8937d, C2492z.m17252k(c2032w.f8937d, c2032w.f8938e));
            this.f8881n.m17608Q(5);
            this.f8868a.m19115a(j2, this.f8881n);
        }
        if (this.f8878k.m18969b(i2)) {
            C2032w c2032w2 = this.f8878k;
            this.f8881n.m17611N(this.f8878k.f8937d, C2492z.m17252k(c2032w2.f8937d, c2032w2.f8938e));
            this.f8881n.m17608Q(5);
            this.f8868a.m19115a(j2, this.f8881n);
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: h */
    private void m18998h(byte[] bArr, int i, int i2) {
        this.f8871d.m18989e(bArr, i, i2);
        if (!this.f8872e) {
            this.f8874g.m18970a(bArr, i, i2);
            this.f8875h.m18970a(bArr, i, i2);
            this.f8876i.m18970a(bArr, i, i2);
        }
        this.f8877j.m18970a(bArr, i, i2);
        this.f8878k.m18970a(bArr, i, i2);
    }

    /* renamed from: i */
    private static C2521v0 m18997i(String str, C2032w c2032w, C2032w c2032w2, C2032w c2032w3) {
        int i = c2032w.f8938e;
        byte[] bArr = new byte[c2032w2.f8938e + i + c2032w3.f8938e];
        System.arraycopy(c2032w.f8937d, 0, bArr, 0, i);
        System.arraycopy(c2032w2.f8937d, 0, bArr, c2032w.f8938e, c2032w2.f8938e);
        System.arraycopy(c2032w3.f8937d, 0, bArr, c2032w.f8938e + c2032w2.f8938e, c2032w3.f8938e);
        C2439c0 c2439c0 = new C2439c0(c2032w2.f8937d, 0, c2032w2.f8938e);
        c2439c0.m17570l(44);
        int m17577e = c2439c0.m17577e(3);
        c2439c0.m17571k();
        c2439c0.m17570l(88);
        c2439c0.m17570l(8);
        int i2 = 0;
        for (int i3 = 0; i3 < m17577e; i3++) {
            if (c2439c0.m17578d()) {
                i2 += 89;
            }
            if (c2439c0.m17578d()) {
                i2 += 8;
            }
        }
        c2439c0.m17570l(i2);
        if (m17577e > 0) {
            c2439c0.m17570l((8 - m17577e) * 2);
        }
        c2439c0.m17574h();
        int m17574h = c2439c0.m17574h();
        if (m17574h == 3) {
            c2439c0.m17571k();
        }
        int m17574h2 = c2439c0.m17574h();
        int m17574h3 = c2439c0.m17574h();
        if (c2439c0.m17578d()) {
            int m17574h4 = c2439c0.m17574h();
            int m17574h5 = c2439c0.m17574h();
            int m17574h6 = c2439c0.m17574h();
            int m17574h7 = c2439c0.m17574h();
            m17574h2 -= ((m17574h == 1 || m17574h == 2) ? 2 : 1) * (m17574h4 + m17574h5);
            m17574h3 -= (m17574h == 1 ? 2 : 1) * (m17574h6 + m17574h7);
        }
        c2439c0.m17574h();
        c2439c0.m17574h();
        int m17574h8 = c2439c0.m17574h();
        int i4 = c2439c0.m17578d() ? 0 : m17577e;
        while (true) {
            c2439c0.m17574h();
            c2439c0.m17574h();
            c2439c0.m17574h();
            if (i4 > m17577e) {
                break;
            }
            i4++;
        }
        c2439c0.m17574h();
        c2439c0.m17574h();
        c2439c0.m17574h();
        if (c2439c0.m17578d() && c2439c0.m17578d()) {
            m18996j(c2439c0);
        }
        c2439c0.m17570l(2);
        if (c2439c0.m17578d()) {
            c2439c0.m17570l(8);
            c2439c0.m17574h();
            c2439c0.m17574h();
            c2439c0.m17571k();
        }
        m18995k(c2439c0);
        if (c2439c0.m17578d()) {
            for (int i5 = 0; i5 < c2439c0.m17574h(); i5++) {
                c2439c0.m17570l(m17574h8 + 4 + 1);
            }
        }
        c2439c0.m17570l(2);
        float f = 1.0f;
        if (c2439c0.m17578d()) {
            if (c2439c0.m17578d()) {
                int m17577e2 = c2439c0.m17577e(8);
                if (m17577e2 == 255) {
                    int m17577e3 = c2439c0.m17577e(16);
                    int m17577e4 = c2439c0.m17577e(16);
                    if (m17577e3 != 0 && m17577e4 != 0) {
                        f = m17577e3 / m17577e4;
                    }
                } else {
                    float[] fArr = C2492z.f10517b;
                    if (m17577e2 < fArr.length) {
                        f = fArr[m17577e2];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(m17577e2);
                        C2485u.m17296h("H265Reader", sb.toString());
                    }
                }
            }
            if (c2439c0.m17578d()) {
                c2439c0.m17571k();
            }
            if (c2439c0.m17578d()) {
                c2439c0.m17570l(4);
                if (c2439c0.m17578d()) {
                    c2439c0.m17570l(24);
                }
            }
            if (c2439c0.m17578d()) {
                c2439c0.m17574h();
                c2439c0.m17574h();
            }
            c2439c0.m17571k();
            if (c2439c0.m17578d()) {
                m17574h3 *= 2;
            }
        }
        c2439c0.m17573i(c2032w2.f8937d, 0, c2032w2.f8938e);
        c2439c0.m17570l(24);
        return new C2521v0.C2523b().m17024S(str).m17007e0("video/hevc").m17034I(C2458i.m17524c(c2439c0)).m16997j0(m17574h2).m17026Q(m17574h3).m17015a0(f).m17023T(Collections.singletonList(bArr)).m17038E();
    }

    /* renamed from: j */
    private static void m18996j(C2439c0 c2439c0) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (!c2439c0.m17578d()) {
                    c2439c0.m17574h();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        c2439c0.m17575g();
                    }
                    for (int i4 = 0; i4 < min; i4++) {
                        c2439c0.m17575g();
                    }
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    /* renamed from: k */
    private static void m18995k(C2439c0 c2439c0) {
        int m17574h = c2439c0.m17574h();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < m17574h; i2++) {
            if (i2 != 0) {
                z = c2439c0.m17578d();
            }
            if (z) {
                c2439c0.m17571k();
                c2439c0.m17574h();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (c2439c0.m17578d()) {
                        c2439c0.m17571k();
                    }
                }
            } else {
                int m17574h2 = c2439c0.m17574h();
                int m17574h3 = c2439c0.m17574h();
                int i4 = m17574h2 + m17574h3;
                for (int i5 = 0; i5 < m17574h2; i5++) {
                    c2439c0.m17574h();
                    c2439c0.m17571k();
                }
                for (int i6 = 0; i6 < m17574h3; i6++) {
                    c2439c0.m17574h();
                    c2439c0.m17571k();
                }
                i = i4;
            }
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: l */
    private void m18994l(long j, int i, int i2, long j2) {
        this.f8871d.m18987g(j, i, i2, j2, this.f8872e);
        if (!this.f8872e) {
            this.f8874g.m18966e(i2);
            this.f8875h.m18966e(i2);
            this.f8876i.m18966e(i2);
        }
        this.f8877j.m18966e(i2);
        this.f8878k.m18966e(i2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        m19000a();
        while (c2437b0.m17607a() > 0) {
            int m17603e = c2437b0.m17603e();
            int m17602f = c2437b0.m17602f();
            byte[] m17604d = c2437b0.m17604d();
            this.f8879l += c2437b0.m17607a();
            this.f8870c.mo11881c(c2437b0, c2437b0.m17607a());
            while (m17603e < m17602f) {
                int m17260c = C2492z.m17260c(m17604d, m17603e, m17602f, this.f8873f);
                if (m17260c == m17602f) {
                    m18998h(m17604d, m17603e, m17602f);
                    return;
                }
                int m17258e = C2492z.m17258e(m17604d, m17260c);
                int i = m17260c - m17603e;
                if (i > 0) {
                    m18998h(m17604d, m17603e, m17260c);
                }
                int i2 = m17602f - m17260c;
                long j = this.f8879l - i2;
                m18999g(j, i2, i < 0 ? -i : 0, this.f8880m);
                m18994l(j, i2, m17258e, this.f8880m);
                m17603e = m17260c + 3;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8879l = 0L;
        C2492z.m17262a(this.f8873f);
        this.f8874g.m18967d();
        this.f8875h.m18967d();
        this.f8876i.m18967d();
        this.f8877j.m18967d();
        this.f8878k.m18967d();
        C2028a c2028a = this.f8871d;
        if (c2028a != null) {
            c2028a.m18988f();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8869b = c2009d.m19072b();
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 2);
        this.f8870c = mo11906f;
        this.f8871d = new C2028a(mo11906f);
        this.f8868a.m19114b(abstractC1962l, c2009d);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8880m = j;
    }
}
