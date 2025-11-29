package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2421c0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: c.i.a.a.i2.n0.s */
/* loaded from: classes.dex */
public final class C2009s implements AbstractC1999o {

    /* renamed from: a */
    private final C1976e0 f8862a;

    /* renamed from: b */
    private String f8863b;

    /* renamed from: c */
    private AbstractC1849b0 f8864c;

    /* renamed from: d */
    private C2010a f8865d;

    /* renamed from: e */
    private boolean f8866e;

    /* renamed from: l */
    private long f8873l;

    /* renamed from: m */
    private long f8874m;

    /* renamed from: f */
    private final boolean[] f8867f = new boolean[3];

    /* renamed from: g */
    private final C2014w f8868g = new C2014w(32, 128);

    /* renamed from: h */
    private final C2014w f8869h = new C2014w(33, 128);

    /* renamed from: i */
    private final C2014w f8870i = new C2014w(34, 128);

    /* renamed from: j */
    private final C2014w f8871j = new C2014w(39, 128);

    /* renamed from: k */
    private final C2014w f8872k = new C2014w(40, 128);

    /* renamed from: n */
    private final C2419b0 f8875n = new C2419b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.s$a */
    /* loaded from: classes.dex */
    public static final class C2010a {

        /* renamed from: a */
        private final AbstractC1849b0 f8876a;

        /* renamed from: b */
        private long f8877b;

        /* renamed from: c */
        private boolean f8878c;

        /* renamed from: d */
        private int f8879d;

        /* renamed from: e */
        private long f8880e;

        /* renamed from: f */
        private boolean f8881f;

        /* renamed from: g */
        private boolean f8882g;

        /* renamed from: h */
        private boolean f8883h;

        /* renamed from: i */
        private boolean f8884i;

        /* renamed from: j */
        private boolean f8885j;

        /* renamed from: k */
        private long f8886k;

        /* renamed from: l */
        private long f8887l;

        /* renamed from: m */
        private boolean f8888m;

        public C2010a(AbstractC1849b0 abstractC1849b0) {
            this.f8876a = abstractC1849b0;
        }

        /* renamed from: b */
        private static boolean m9718b(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        /* renamed from: c */
        private static boolean m9719c(int i) {
            return i < 32 || i == 40;
        }

        /* renamed from: d */
        private void m9720d(int i) {
            boolean z = this.f8888m;
            this.f8876a.mo7625d(this.f8887l, z ? 1 : 0, (int) (this.f8877b - this.f8886k), i, null);
        }

        /* renamed from: a */
        public void mo7816a(long j, int i, boolean z) {
            if (this.f8885j && this.f8882g) {
                this.f8888m = this.f8878c;
                this.f8885j = false;
            } else if (!this.f8883h && !this.f8882g) {
            } else {
                if (z && this.f8884i) {
                    m9720d(i + ((int) (j - this.f8877b)));
                }
                this.f8886k = this.f8877b;
                this.f8887l = this.f8880e;
                this.f8888m = this.f8878c;
                this.f8884i = true;
            }
        }

        /* renamed from: e */
        public void mo7817e(byte[] bArr, int i, int i2) {
            if (this.f8881f) {
                int i3 = this.f8879d;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.f8879d = i3 + (i2 - i);
                    return;
                }
                this.f8882g = (bArr[i4] & 128) != 0;
                this.f8881f = false;
            }
        }

        /* renamed from: f */
        public void mo7818f() {
            this.f8881f = false;
            this.f8882g = false;
            this.f8883h = false;
            this.f8884i = false;
            this.f8885j = false;
        }

        /* renamed from: g */
        public void mo7819g(long j, int i, int i2, long j2, boolean z) {
            boolean z2 = false;
            this.f8882g = false;
            this.f8883h = false;
            this.f8880e = j2;
            this.f8879d = 0;
            this.f8877b = j;
            if (!m9719c(i2)) {
                if (this.f8884i && !this.f8885j) {
                    if (z) {
                        m9720d(i);
                    }
                    this.f8884i = false;
                }
                if (m9718b(i2)) {
                    this.f8883h = !this.f8885j;
                    this.f8885j = true;
                }
            }
            boolean z3 = i2 >= 16 && i2 <= 21;
            this.f8878c = z3;
            if (z3 || i2 <= 9) {
                z2 = true;
            }
            this.f8881f = z2;
        }
    }

    public C2009s(C1976e0 c1976e0) {
        this.f8862a = c1976e0;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    /* renamed from: a */
    private void m9706a() {
        C2427f.m11769h(this.f8864c);
        C2458p0.m11962i(this.f8865d);
    }

    @RequiresNonNull({"output", "sampleReader"})
    /* renamed from: g */
    private void m9707g(long j, int i, int i2, long j2) {
        this.f8865d.mo7816a(j, i, this.f8866e);
        if (!this.f8866e) {
            this.f8868g.mo7821b(i2);
            this.f8869h.mo7821b(i2);
            this.f8870i.mo7821b(i2);
            if (this.f8868g.mo7822c() && this.f8869h.mo7822c() && this.f8870i.mo7822c()) {
                this.f8864c.mo7626e(m9709i(this.f8863b, this.f8868g, this.f8869h, this.f8870i));
                this.f8866e = true;
            }
        }
        if (this.f8871j.mo7821b(i2)) {
            C2014w c2014w = this.f8871j;
            this.f8875n.mo8863N(this.f8871j.f8931d, C2474z.m12098k(c2014w.f8931d, c2014w.f8932e));
            this.f8875n.mo8866Q(5);
            this.f8862a.mo7776a(j2, this.f8875n);
        }
        if (this.f8872k.mo7821b(i2)) {
            C2014w c2014w2 = this.f8872k;
            this.f8875n.mo8863N(this.f8872k.f8931d, C2474z.m12098k(c2014w2.f8931d, c2014w2.f8932e));
            this.f8875n.mo8866Q(5);
            this.f8862a.mo7776a(j2, this.f8875n);
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: h */
    private void m9708h(byte[] bArr, int i, int i2) {
        this.f8865d.mo7817e(bArr, i, i2);
        if (!this.f8866e) {
            this.f8868g.mo7820a(bArr, i, i2);
            this.f8869h.mo7820a(bArr, i, i2);
            this.f8870i.mo7820a(bArr, i, i2);
        }
        this.f8871j.mo7820a(bArr, i, i2);
        this.f8872k.mo7820a(bArr, i, i2);
    }

    /* renamed from: i */
    private static C2503v0 m9709i(String str, C2014w c2014w, C2014w c2014w2, C2014w c2014w3) {
        int i = c2014w.f8932e;
        byte[] bArr = new byte[c2014w2.f8932e + i + c2014w3.f8932e];
        System.arraycopy(c2014w.f8931d, 0, bArr, 0, i);
        System.arraycopy(c2014w2.f8931d, 0, bArr, c2014w.f8932e, c2014w2.f8932e);
        System.arraycopy(c2014w3.f8931d, 0, bArr, c2014w.f8932e + c2014w2.f8932e, c2014w3.f8932e);
        C2421c0 c2421c0 = new C2421c0(c2014w2.f8931d, 0, c2014w2.f8932e);
        c2421c0.mo8902l(44);
        int mo8897e = c2421c0.mo8897e(3);
        c2421c0.mo8901k();
        c2421c0.mo8902l(88);
        c2421c0.mo8902l(8);
        int i2 = 0;
        for (int i3 = 0; i3 < mo8897e; i3++) {
            if (c2421c0.mo8896d()) {
                i2 += 89;
            }
            if (c2421c0.mo8896d()) {
                i2 += 8;
            }
        }
        c2421c0.mo8902l(i2);
        if (mo8897e > 0) {
            c2421c0.mo8902l((8 - mo8897e) * 2);
        }
        c2421c0.mo8899h();
        int mo8899h = c2421c0.mo8899h();
        if (mo8899h == 3) {
            c2421c0.mo8901k();
        }
        int mo8899h2 = c2421c0.mo8899h();
        int mo8899h3 = c2421c0.mo8899h();
        if (c2421c0.mo8896d()) {
            int mo8899h4 = c2421c0.mo8899h();
            int mo8899h5 = c2421c0.mo8899h();
            int mo8899h6 = c2421c0.mo8899h();
            int mo8899h7 = c2421c0.mo8899h();
            mo8899h2 -= ((mo8899h == 1 || mo8899h == 2) ? 2 : 1) * (mo8899h4 + mo8899h5);
            mo8899h3 -= (mo8899h == 1 ? 2 : 1) * (mo8899h6 + mo8899h7);
        }
        c2421c0.mo8899h();
        c2421c0.mo8899h();
        int mo8899h8 = c2421c0.mo8899h();
        int i4 = c2421c0.mo8896d() ? 0 : mo8897e;
        while (true) {
            c2421c0.mo8899h();
            c2421c0.mo8899h();
            c2421c0.mo8899h();
            if (i4 > mo8897e) {
                break;
            }
            i4++;
        }
        c2421c0.mo8899h();
        c2421c0.mo8899h();
        c2421c0.mo8899h();
        if (c2421c0.mo8896d() && c2421c0.mo8896d()) {
            m9710j(c2421c0);
        }
        c2421c0.mo8902l(2);
        if (c2421c0.mo8896d()) {
            c2421c0.mo8902l(8);
            c2421c0.mo8899h();
            c2421c0.mo8899h();
            c2421c0.mo8901k();
        }
        m9711k(c2421c0);
        if (c2421c0.mo8896d()) {
            for (int i5 = 0; i5 < c2421c0.mo8899h(); i5++) {
                c2421c0.mo8902l(mo8899h8 + 4 + 1);
            }
        }
        c2421c0.mo8902l(2);
        float f = 1.0f;
        if (c2421c0.mo8896d()) {
            if (c2421c0.mo8896d()) {
                int mo8897e2 = c2421c0.mo8897e(8);
                if (mo8897e2 == 255) {
                    int mo8897e3 = c2421c0.mo8897e(16);
                    int mo8897e4 = c2421c0.mo8897e(16);
                    if (mo8897e3 != 0 && mo8897e4 != 0) {
                        f = mo8897e3 / mo8897e4;
                    }
                } else {
                    float[] fArr = C2474z.f10511b;
                    if (mo8897e2 < fArr.length) {
                        f = fArr[mo8897e2];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(mo8897e2);
                        C2467u.m12054h("H265Reader", sb.toString());
                    }
                }
            }
            if (c2421c0.mo8896d()) {
                c2421c0.mo8901k();
            }
            if (c2421c0.mo8896d()) {
                c2421c0.mo8902l(4);
                if (c2421c0.mo8896d()) {
                    c2421c0.mo8902l(24);
                }
            }
            if (c2421c0.mo8896d()) {
                c2421c0.mo8899h();
                c2421c0.mo8899h();
            }
            c2421c0.mo8901k();
            if (c2421c0.mo8896d()) {
                mo8899h3 *= 2;
            }
        }
        c2421c0.mo8900i(c2014w2.f8931d, 0, c2014w2.f8932e);
        c2421c0.mo8902l(24);
        return new C2503v0.C2505b().mo9064S(str).mo9076e0("video/hevc").mo9054I(C2440i.m11812c(c2421c0)).mo9081j0(mo8899h2).mo9062Q(mo8899h3).mo9072a0(f).mo9065T(Collections.singletonList(bArr)).mo9050E();
    }

    /* renamed from: j */
    private static void m9710j(C2421c0 c2421c0) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (!c2421c0.mo8896d()) {
                    c2421c0.mo8899h();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        c2421c0.mo8898g();
                    }
                    for (int i4 = 0; i4 < min; i4++) {
                        c2421c0.mo8898g();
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
    private static void m9711k(C2421c0 c2421c0) {
        int mo8899h = c2421c0.mo8899h();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < mo8899h; i2++) {
            if (i2 != 0) {
                z = c2421c0.mo8896d();
            }
            if (z) {
                c2421c0.mo8901k();
                c2421c0.mo8899h();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (c2421c0.mo8896d()) {
                        c2421c0.mo8901k();
                    }
                }
            } else {
                int mo8899h2 = c2421c0.mo8899h();
                int mo8899h3 = c2421c0.mo8899h();
                int i4 = mo8899h2 + mo8899h3;
                for (int i5 = 0; i5 < mo8899h2; i5++) {
                    c2421c0.mo8899h();
                    c2421c0.mo8901k();
                }
                for (int i6 = 0; i6 < mo8899h3; i6++) {
                    c2421c0.mo8899h();
                    c2421c0.mo8901k();
                }
                i = i4;
            }
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: l */
    private void m9712l(long j, int i, int i2, long j2) {
        this.f8865d.mo7819g(j, i, i2, j2, this.f8866e);
        if (!this.f8866e) {
            this.f8868g.mo7824e(i2);
            this.f8869h.mo7824e(i2);
            this.f8870i.mo7824e(i2);
        }
        this.f8871j.mo7824e(i2);
        this.f8872k.mo7824e(i2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        m9706a();
        while (c2419b0.mo8867a() > 0) {
            int mo8871e = c2419b0.mo8871e();
            int mo8872f = c2419b0.mo8872f();
            byte[] mo8870d = c2419b0.mo8870d();
            this.f8873l += c2419b0.mo8867a();
            this.f8864c.mo7624c(c2419b0, c2419b0.mo8867a());
            while (mo8871e < mo8872f) {
                int m12090c = C2474z.m12090c(mo8870d, mo8871e, mo8872f, this.f8867f);
                if (m12090c == mo8872f) {
                    m9708h(mo8870d, mo8871e, mo8872f);
                    return;
                }
                int m12092e = C2474z.m12092e(mo8870d, m12090c);
                int i = m12090c - mo8871e;
                if (i > 0) {
                    m9708h(mo8870d, mo8871e, m12090c);
                }
                int i2 = mo8872f - m12090c;
                long j = this.f8873l - i2;
                m9707g(j, i2, i < 0 ? -i : 0, this.f8874m);
                m9712l(j, i2, m12092e, this.f8874m);
                mo8871e = m12090c + 3;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8873l = 0L;
        C2474z.m12088a(this.f8867f);
        this.f8868g.mo7823d();
        this.f8869h.mo7823d();
        this.f8870i.mo7823d();
        this.f8871j.mo7823d();
        this.f8872k.mo7823d();
        C2010a c2010a = this.f8865d;
        if (c2010a != null) {
            c2010a.mo7818f();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8863b = c1991d.mo7790b();
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 2);
        this.f8864c = mo7663f;
        this.f8865d = new C2010a(mo7663f);
        this.f8862a.mo7777b(abstractC1944l, c1991d);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8874m = j;
    }
}
