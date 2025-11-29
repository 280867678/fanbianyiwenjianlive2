package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Arrays;
import java.util.Collections;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: c.i.a.a.i2.n0.q */
/* loaded from: classes.dex */
public final class C2020q implements AbstractC2017o {

    /* renamed from: a */
    private static final float[] f8793a = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: b */
    private final C2013k0 f8794b;

    /* renamed from: c */
    private final C2437b0 f8795c;

    /* renamed from: d */
    private final boolean[] f8796d = new boolean[4];

    /* renamed from: e */
    private final C2021a f8797e = new C2021a(128);

    /* renamed from: f */
    private final C2032w f8798f;

    /* renamed from: g */
    private C2022b f8799g;

    /* renamed from: h */
    private long f8800h;

    /* renamed from: i */
    private String f8801i;

    /* renamed from: j */
    private AbstractC1867b0 f8802j;

    /* renamed from: k */
    private boolean f8803k;

    /* renamed from: l */
    private long f8804l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.q$a */
    /* loaded from: classes.dex */
    public static final class C2021a {

        /* renamed from: a */
        private static final byte[] f8805a = {0, 0, 1};

        /* renamed from: b */
        private boolean f8806b;

        /* renamed from: c */
        private int f8807c;

        /* renamed from: d */
        public int f8808d;

        /* renamed from: e */
        public int f8809e;

        /* renamed from: f */
        public byte[] f8810f;

        public C2021a(int i) {
            this.f8810f = new byte[i];
        }

        /* renamed from: a */
        public void m19025a(byte[] bArr, int i, int i2) {
            if (!this.f8806b) {
                return;
            }
            int i3 = i2 - i;
            byte[] bArr2 = this.f8810f;
            int length = bArr2.length;
            int i4 = this.f8808d;
            if (length < i4 + i3) {
                this.f8810f = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f8810f, this.f8808d, i3);
            this.f8808d += i3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
            if (r9 != 181) goto L24;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m19024b(int i, int i2) {
            int i3 = this.f8807c;
            if (i3 != 0) {
                int i4 = 2;
                if (i3 != 1) {
                    if (i3 != 2) {
                        i4 = 4;
                        if (i3 == 3) {
                            if ((i & 240) == 32) {
                                this.f8809e = this.f8808d;
                                this.f8807c = i4;
                            }
                            C2485u.m17296h("H263Reader", "Unexpected start code value");
                            m19023c();
                        } else if (i3 != 4) {
                            throw new IllegalStateException();
                        } else {
                            if (i == 179 || i == 181) {
                                this.f8808d -= i2;
                                this.f8806b = false;
                                return true;
                            }
                        }
                    } else {
                        if (i <= 31) {
                            this.f8807c = 3;
                        }
                        C2485u.m17296h("H263Reader", "Unexpected start code value");
                        m19023c();
                    }
                }
            } else if (i == 176) {
                this.f8807c = 1;
                this.f8806b = true;
            }
            byte[] bArr = f8805a;
            m19025a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void m19023c() {
            this.f8806b = false;
            this.f8808d = 0;
            this.f8807c = 0;
        }
    }

    /* renamed from: c.i.a.a.i2.n0.q$b */
    /* loaded from: classes.dex */
    private static final class C2022b {

        /* renamed from: a */
        private final AbstractC1867b0 f8811a;

        /* renamed from: b */
        private boolean f8812b;

        /* renamed from: c */
        private boolean f8813c;

        /* renamed from: d */
        private boolean f8814d;

        /* renamed from: e */
        private int f8815e;

        /* renamed from: f */
        private int f8816f;

        /* renamed from: g */
        private long f8817g;

        /* renamed from: h */
        private long f8818h;

        public C2022b(AbstractC1867b0 abstractC1867b0) {
            this.f8811a = abstractC1867b0;
        }

        /* renamed from: a */
        public void m19022a(byte[] bArr, int i, int i2) {
            if (this.f8813c) {
                int i3 = this.f8816f;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f8816f = i3 + (i2 - i);
                    return;
                }
                this.f8814d = ((bArr[i4] & 192) >> 6) == 0;
                this.f8813c = false;
            }
        }

        /* renamed from: b */
        public void m19021b(long j, int i, boolean z) {
            if (this.f8815e == 182 && z && this.f8812b) {
                boolean z2 = this.f8814d;
                this.f8811a.mo11875d(this.f8818h, z2 ? 1 : 0, (int) (j - this.f8817g), i, null);
            }
            if (this.f8815e != 179) {
                this.f8817g = j;
            }
        }

        /* renamed from: c */
        public void m19020c(int i, long j) {
            this.f8815e = i;
            this.f8814d = false;
            boolean z = true;
            this.f8812b = i == 182 || i == 179;
            if (i != 182) {
                z = false;
            }
            this.f8813c = z;
            this.f8816f = 0;
            this.f8818h = j;
        }

        /* renamed from: d */
        public void m19019d() {
            this.f8812b = false;
            this.f8813c = false;
            this.f8814d = false;
            this.f8815e = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2020q(C2013k0 c2013k0) {
        C2437b0 c2437b0;
        this.f8794b = c2013k0;
        if (c2013k0 != null) {
            this.f8798f = new C2032w(178, 128);
            c2437b0 = new C2437b0();
        } else {
            c2437b0 = null;
            this.f8798f = null;
        }
        this.f8795c = c2437b0;
    }

    /* renamed from: a */
    private static C2521v0 m19026a(C2021a c2021a, int i, String str) {
        byte[] copyOf = Arrays.copyOf(c2021a.f8810f, c2021a.f8808d);
        C2435a0 c2435a0 = new C2435a0(copyOf);
        c2435a0.m17625s(i);
        c2435a0.m17625s(4);
        c2435a0.m17627q();
        c2435a0.m17626r(8);
        if (c2435a0.m17637g()) {
            c2435a0.m17626r(4);
            c2435a0.m17626r(3);
        }
        int m17636h = c2435a0.m17636h(4);
        float f = 1.0f;
        if (m17636h == 15) {
            int m17636h2 = c2435a0.m17636h(8);
            int m17636h3 = c2435a0.m17636h(8);
            if (m17636h3 != 0) {
                f = m17636h2 / m17636h3;
            }
            C2485u.m17296h("H263Reader", "Invalid aspect ratio");
        } else {
            float[] fArr = f8793a;
            if (m17636h < fArr.length) {
                f = fArr[m17636h];
            }
            C2485u.m17296h("H263Reader", "Invalid aspect ratio");
        }
        if (c2435a0.m17637g()) {
            c2435a0.m17626r(2);
            c2435a0.m17626r(1);
            if (c2435a0.m17637g()) {
                c2435a0.m17626r(15);
                c2435a0.m17627q();
                c2435a0.m17626r(15);
                c2435a0.m17627q();
                c2435a0.m17626r(15);
                c2435a0.m17627q();
                c2435a0.m17626r(3);
                c2435a0.m17626r(11);
                c2435a0.m17627q();
                c2435a0.m17626r(15);
                c2435a0.m17627q();
            }
        }
        if (c2435a0.m17636h(2) != 0) {
            C2485u.m17296h("H263Reader", "Unhandled video object layer shape");
        }
        c2435a0.m17627q();
        int m17636h4 = c2435a0.m17636h(16);
        c2435a0.m17627q();
        if (c2435a0.m17637g()) {
            if (m17636h4 == 0) {
                C2485u.m17296h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = m17636h4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                c2435a0.m17626r(i2);
            }
        }
        c2435a0.m17627q();
        int m17636h5 = c2435a0.m17636h(13);
        c2435a0.m17627q();
        int m17636h6 = c2435a0.m17636h(13);
        c2435a0.m17627q();
        c2435a0.m17627q();
        return new C2521v0.C2523b().m17024S(str).m17007e0("video/mp4v-es").m16997j0(m17636h5).m17026Q(m17636h6).m17015a0(f).m17023T(Collections.singletonList(copyOf)).m17038E();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        C2445f.m17557h(this.f8799g);
        C2445f.m17557h(this.f8802j);
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        byte[] m17604d = c2437b0.m17604d();
        this.f8800h += c2437b0.m17607a();
        this.f8802j.mo11881c(c2437b0, c2437b0.m17607a());
        while (true) {
            int m17260c = C2492z.m17260c(m17604d, m17603e, m17602f, this.f8796d);
            if (m17260c == m17602f) {
                break;
            }
            int i = m17260c + 3;
            int i2 = c2437b0.m17604d()[i] & 255;
            int i3 = m17260c - m17603e;
            int i4 = 0;
            if (!this.f8803k) {
                if (i3 > 0) {
                    this.f8797e.m19025a(m17604d, m17603e, m17260c);
                }
                if (this.f8797e.m19024b(i2, i3 < 0 ? -i3 : 0)) {
                    AbstractC1867b0 abstractC1867b0 = this.f8802j;
                    C2021a c2021a = this.f8797e;
                    abstractC1867b0.mo11880e(m19026a(c2021a, c2021a.f8809e, (String) C2445f.m17560e(this.f8801i)));
                    this.f8803k = true;
                }
            }
            this.f8799g.m19022a(m17604d, m17603e, m17260c);
            C2032w c2032w = this.f8798f;
            if (c2032w != null) {
                if (i3 > 0) {
                    c2032w.m18970a(m17604d, m17603e, m17260c);
                } else {
                    i4 = -i3;
                }
                if (this.f8798f.m18969b(i4)) {
                    C2032w c2032w2 = this.f8798f;
                    ((C2437b0) C2476p0.m17387i(this.f8795c)).m17611N(this.f8798f.f8937d, C2492z.m17252k(c2032w2.f8937d, c2032w2.f8938e));
                    ((C2013k0) C2476p0.m17387i(this.f8794b)).m19042a(this.f8804l, this.f8795c);
                }
                if (i2 == 178 && c2437b0.m17604d()[m17260c + 2] == 1) {
                    this.f8798f.m18966e(i2);
                }
            }
            int i5 = m17602f - m17260c;
            this.f8799g.m19021b(this.f8800h - i5, i5, this.f8803k);
            this.f8799g.m19020c(i2, this.f8804l);
            m17603e = i;
        }
        if (!this.f8803k) {
            this.f8797e.m19025a(m17604d, m17603e, m17602f);
        }
        this.f8799g.m19022a(m17604d, m17603e, m17602f);
        C2032w c2032w3 = this.f8798f;
        if (c2032w3 != null) {
            c2032w3.m18970a(m17604d, m17603e, m17602f);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        C2492z.m17262a(this.f8796d);
        this.f8797e.m19023c();
        C2022b c2022b = this.f8799g;
        if (c2022b != null) {
            c2022b.m19019d();
        }
        C2032w c2032w = this.f8798f;
        if (c2032w != null) {
            c2032w.m18967d();
        }
        this.f8800h = 0L;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8801i = c2009d.m19072b();
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 2);
        this.f8802j = mo11906f;
        this.f8799g = new C2022b(mo11906f);
        C2013k0 c2013k0 = this.f8794b;
        if (c2013k0 != null) {
            c2013k0.m19041b(abstractC1962l, c2009d);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8804l = j;
    }
}
