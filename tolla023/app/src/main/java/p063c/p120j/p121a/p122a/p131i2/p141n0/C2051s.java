package p063c.p120j.p121a.p122a.p131i2.p141n0;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2463c0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: c.j.a.a.i2.n0.s */
/* loaded from: classes.dex */
public final class C2051s implements AbstractC2041o {

    /* renamed from: a */
    private final C2018e0 f8896a;

    /* renamed from: b */
    private String f8897b;

    /* renamed from: c */
    private AbstractC1891b0 f8898c;

    /* renamed from: d */
    private C2052a f8899d;

    /* renamed from: e */
    private boolean f8900e;

    /* renamed from: l */
    private long f8907l;

    /* renamed from: m */
    private long f8908m;

    /* renamed from: f */
    private final boolean[] f8901f = new boolean[3];

    /* renamed from: g */
    private final C2056w f8902g = new C2056w(32, 128);

    /* renamed from: h */
    private final C2056w f8903h = new C2056w(33, 128);

    /* renamed from: i */
    private final C2056w f8904i = new C2056w(34, 128);

    /* renamed from: j */
    private final C2056w f8905j = new C2056w(39, 128);

    /* renamed from: k */
    private final C2056w f8906k = new C2056w(40, 128);

    /* renamed from: n */
    private final C2461b0 f8909n = new C2461b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.n0.s$a */
    /* loaded from: classes.dex */
    public static final class C2052a {

        /* renamed from: a */
        private final AbstractC1891b0 f8910a;

        /* renamed from: b */
        private long f8911b;

        /* renamed from: c */
        private boolean f8912c;

        /* renamed from: d */
        private int f8913d;

        /* renamed from: e */
        private long f8914e;

        /* renamed from: f */
        private boolean f8915f;

        /* renamed from: g */
        private boolean f8916g;

        /* renamed from: h */
        private boolean f8917h;

        /* renamed from: i */
        private boolean f8918i;

        /* renamed from: j */
        private boolean f8919j;

        /* renamed from: k */
        private long f8920k;

        /* renamed from: l */
        private long f8921l;

        /* renamed from: m */
        private boolean f8922m;

        public C2052a(AbstractC1891b0 abstractC1891b0) {
            this.f8910a = abstractC1891b0;
        }

        /* renamed from: b */
        private static boolean m19999b(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        /* renamed from: c */
        private static boolean m19998c(int i) {
            return i < 32 || i == 40;
        }

        /* renamed from: d */
        private void m19997d(int i) {
            boolean z = this.f8922m;
            this.f8910a.mo12785d(this.f8921l, z ? 1 : 0, (int) (this.f8911b - this.f8920k), i, null);
        }

        /* renamed from: a */
        public void m20000a(long j, int i, boolean z) {
            if (this.f8919j && this.f8916g) {
                this.f8922m = this.f8912c;
                this.f8919j = false;
            } else if (!this.f8917h && !this.f8916g) {
            } else {
                if (z && this.f8918i) {
                    m19997d(i + ((int) (j - this.f8911b)));
                }
                this.f8920k = this.f8911b;
                this.f8921l = this.f8914e;
                this.f8922m = this.f8912c;
                this.f8918i = true;
            }
        }

        /* renamed from: e */
        public void m19996e(byte[] bArr, int i, int i2) {
            if (this.f8915f) {
                int i3 = this.f8913d;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.f8913d = i3 + (i2 - i);
                    return;
                }
                this.f8916g = (bArr[i4] & 128) != 0;
                this.f8915f = false;
            }
        }

        /* renamed from: f */
        public void m19995f() {
            this.f8915f = false;
            this.f8916g = false;
            this.f8917h = false;
            this.f8918i = false;
            this.f8919j = false;
        }

        /* renamed from: g */
        public void m19994g(long j, int i, int i2, long j2, boolean z) {
            boolean z2 = false;
            this.f8916g = false;
            this.f8917h = false;
            this.f8914e = j2;
            this.f8913d = 0;
            this.f8911b = j;
            if (!m19998c(i2)) {
                if (this.f8918i && !this.f8919j) {
                    if (z) {
                        m19997d(i);
                    }
                    this.f8918i = false;
                }
                if (m19999b(i2)) {
                    this.f8917h = !this.f8919j;
                    this.f8919j = true;
                }
            }
            boolean z3 = i2 >= 16 && i2 <= 21;
            this.f8912c = z3;
            if (z3 || i2 <= 9) {
                z2 = true;
            }
            this.f8915f = z2;
        }
    }

    public C2051s(C2018e0 c2018e0) {
        this.f8896a = c2018e0;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    /* renamed from: a */
    private void m20007a() {
        C2469f.m18564h(this.f8898c);
        C2500p0.m18394i(this.f8899d);
    }

    @RequiresNonNull({"output", "sampleReader"})
    /* renamed from: g */
    private void m20006g(long j, int i, int i2, long j2) {
        this.f8899d.m20000a(j, i, this.f8900e);
        if (!this.f8900e) {
            this.f8902g.m19976b(i2);
            this.f8903h.m19976b(i2);
            this.f8904i.m19976b(i2);
            if (this.f8902g.m19975c() && this.f8903h.m19975c() && this.f8904i.m19975c()) {
                this.f8898c.mo12790e(m20004i(this.f8897b, this.f8902g, this.f8903h, this.f8904i));
                this.f8900e = true;
            }
        }
        if (this.f8905j.m19976b(i2)) {
            C2056w c2056w = this.f8905j;
            this.f8909n.m18618N(this.f8905j.f8965d, C2516z.m18259k(c2056w.f8965d, c2056w.f8966e));
            this.f8909n.m18615Q(5);
            this.f8896a.m20122a(j2, this.f8909n);
        }
        if (this.f8906k.m19976b(i2)) {
            C2056w c2056w2 = this.f8906k;
            this.f8909n.m18618N(this.f8906k.f8965d, C2516z.m18259k(c2056w2.f8965d, c2056w2.f8966e));
            this.f8909n.m18615Q(5);
            this.f8896a.m20122a(j2, this.f8909n);
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: h */
    private void m20005h(byte[] bArr, int i, int i2) {
        this.f8899d.m19996e(bArr, i, i2);
        if (!this.f8900e) {
            this.f8902g.m19977a(bArr, i, i2);
            this.f8903h.m19977a(bArr, i, i2);
            this.f8904i.m19977a(bArr, i, i2);
        }
        this.f8905j.m19977a(bArr, i, i2);
        this.f8906k.m19977a(bArr, i, i2);
    }

    /* renamed from: i */
    private static C2545v0 m20004i(String str, C2056w c2056w, C2056w c2056w2, C2056w c2056w3) {
        int i = c2056w.f8966e;
        byte[] bArr = new byte[c2056w2.f8966e + i + c2056w3.f8966e];
        System.arraycopy(c2056w.f8965d, 0, bArr, 0, i);
        System.arraycopy(c2056w2.f8965d, 0, bArr, c2056w.f8966e, c2056w2.f8966e);
        System.arraycopy(c2056w3.f8965d, 0, bArr, c2056w.f8966e + c2056w2.f8966e, c2056w3.f8966e);
        C2463c0 c2463c0 = new C2463c0(c2056w2.f8965d, 0, c2056w2.f8966e);
        c2463c0.m18577l(44);
        int m18584e = c2463c0.m18584e(3);
        c2463c0.m18578k();
        c2463c0.m18577l(88);
        c2463c0.m18577l(8);
        int i2 = 0;
        for (int i3 = 0; i3 < m18584e; i3++) {
            if (c2463c0.m18585d()) {
                i2 += 89;
            }
            if (c2463c0.m18585d()) {
                i2 += 8;
            }
        }
        c2463c0.m18577l(i2);
        if (m18584e > 0) {
            c2463c0.m18577l((8 - m18584e) * 2);
        }
        c2463c0.m18581h();
        int m18581h = c2463c0.m18581h();
        if (m18581h == 3) {
            c2463c0.m18578k();
        }
        int m18581h2 = c2463c0.m18581h();
        int m18581h3 = c2463c0.m18581h();
        if (c2463c0.m18585d()) {
            int m18581h4 = c2463c0.m18581h();
            int m18581h5 = c2463c0.m18581h();
            int m18581h6 = c2463c0.m18581h();
            int m18581h7 = c2463c0.m18581h();
            m18581h2 -= ((m18581h == 1 || m18581h == 2) ? 2 : 1) * (m18581h4 + m18581h5);
            m18581h3 -= (m18581h == 1 ? 2 : 1) * (m18581h6 + m18581h7);
        }
        c2463c0.m18581h();
        c2463c0.m18581h();
        int m18581h8 = c2463c0.m18581h();
        int i4 = c2463c0.m18585d() ? 0 : m18584e;
        while (true) {
            c2463c0.m18581h();
            c2463c0.m18581h();
            c2463c0.m18581h();
            if (i4 > m18584e) {
                break;
            }
            i4++;
        }
        c2463c0.m18581h();
        c2463c0.m18581h();
        c2463c0.m18581h();
        if (c2463c0.m18585d() && c2463c0.m18585d()) {
            m20003j(c2463c0);
        }
        c2463c0.m18577l(2);
        if (c2463c0.m18585d()) {
            c2463c0.m18577l(8);
            c2463c0.m18581h();
            c2463c0.m18581h();
            c2463c0.m18578k();
        }
        m20002k(c2463c0);
        if (c2463c0.m18585d()) {
            for (int i5 = 0; i5 < c2463c0.m18581h(); i5++) {
                c2463c0.m18577l(m18581h8 + 4 + 1);
            }
        }
        c2463c0.m18577l(2);
        float f = 1.0f;
        if (c2463c0.m18585d()) {
            if (c2463c0.m18585d()) {
                int m18584e2 = c2463c0.m18584e(8);
                if (m18584e2 == 255) {
                    int m18584e3 = c2463c0.m18584e(16);
                    int m18584e4 = c2463c0.m18584e(16);
                    if (m18584e3 != 0 && m18584e4 != 0) {
                        f = m18584e3 / m18584e4;
                    }
                } else {
                    float[] fArr = C2516z.f10545b;
                    if (m18584e2 < fArr.length) {
                        f = fArr[m18584e2];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(m18584e2);
                        C2509u.m18303h("H265Reader", sb.toString());
                    }
                }
            }
            if (c2463c0.m18585d()) {
                c2463c0.m18578k();
            }
            if (c2463c0.m18585d()) {
                c2463c0.m18577l(4);
                if (c2463c0.m18585d()) {
                    c2463c0.m18577l(24);
                }
            }
            if (c2463c0.m18585d()) {
                c2463c0.m18581h();
                c2463c0.m18581h();
            }
            c2463c0.m18578k();
            if (c2463c0.m18585d()) {
                m18581h3 *= 2;
            }
        }
        c2463c0.m18580i(c2056w2.f8965d, 0, c2056w2.f8966e);
        c2463c0.m18577l(24);
        return new C2545v0.C2547b().m18031S(str).m18014e0("video/hevc").m18041I(C2482i.m18531c(c2463c0)).m18004j0(m18581h2).m18033Q(m18581h3).m18022a0(f).m18030T(Collections.singletonList(bArr)).m18045E();
    }

    /* renamed from: j */
    private static void m20003j(C2463c0 c2463c0) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (!c2463c0.m18585d()) {
                    c2463c0.m18581h();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        c2463c0.m18582g();
                    }
                    for (int i4 = 0; i4 < min; i4++) {
                        c2463c0.m18582g();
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
    private static void m20002k(C2463c0 c2463c0) {
        int m18581h = c2463c0.m18581h();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < m18581h; i2++) {
            if (i2 != 0) {
                z = c2463c0.m18585d();
            }
            if (z) {
                c2463c0.m18578k();
                c2463c0.m18581h();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (c2463c0.m18585d()) {
                        c2463c0.m18578k();
                    }
                }
            } else {
                int m18581h2 = c2463c0.m18581h();
                int m18581h3 = c2463c0.m18581h();
                int i4 = m18581h2 + m18581h3;
                for (int i5 = 0; i5 < m18581h2; i5++) {
                    c2463c0.m18581h();
                    c2463c0.m18578k();
                }
                for (int i6 = 0; i6 < m18581h3; i6++) {
                    c2463c0.m18581h();
                    c2463c0.m18578k();
                }
                i = i4;
            }
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: l */
    private void m20001l(long j, int i, int i2, long j2) {
        this.f8899d.m19994g(j, i, i2, j2, this.f8900e);
        if (!this.f8900e) {
            this.f8902g.m19973e(i2);
            this.f8903h.m19973e(i2);
            this.f8904i.m19973e(i2);
        }
        this.f8905j.m19973e(i2);
        this.f8906k.m19973e(i2);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        m20007a();
        while (c2461b0.m18614a() > 0) {
            int m18610e = c2461b0.m18610e();
            int m18609f = c2461b0.m18609f();
            byte[] m18611d = c2461b0.m18611d();
            this.f8907l += c2461b0.m18614a();
            this.f8898c.mo12791c(c2461b0, c2461b0.m18614a());
            while (m18610e < m18609f) {
                int m18267c = C2516z.m18267c(m18611d, m18610e, m18609f, this.f8901f);
                if (m18267c == m18609f) {
                    m20005h(m18611d, m18610e, m18609f);
                    return;
                }
                int m18265e = C2516z.m18265e(m18611d, m18267c);
                int i = m18267c - m18610e;
                if (i > 0) {
                    m20005h(m18611d, m18610e, m18267c);
                }
                int i2 = m18609f - m18267c;
                long j = this.f8907l - i2;
                m20006g(j, i2, i < 0 ? -i : 0, this.f8908m);
                m20001l(j, i2, m18265e, this.f8908m);
                m18610e = m18267c + 3;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8907l = 0L;
        C2516z.m18269a(this.f8901f);
        this.f8902g.m19974d();
        this.f8903h.m19974d();
        this.f8904i.m19974d();
        this.f8905j.m19974d();
        this.f8906k.m19974d();
        C2052a c2052a = this.f8899d;
        if (c2052a != null) {
            c2052a.m19995f();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8897b = c2033d.m20079b();
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 2);
        this.f8898c = mo12816f;
        this.f8899d = new C2052a(mo12816f);
        this.f8896a.m20121b(abstractC1986l, c2033d);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8908m = j;
    }
}
