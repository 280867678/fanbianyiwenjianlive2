package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Arrays;
import java.util.Collections;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: c.i.a.a.i2.n0.q */
/* loaded from: classes.dex */
public final class C2002q implements AbstractC1999o {

    /* renamed from: a */
    private static final float[] f8787a = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: b */
    private final C1995k0 f8788b;

    /* renamed from: c */
    private final C2419b0 f8789c;

    /* renamed from: d */
    private final boolean[] f8790d = new boolean[4];

    /* renamed from: e */
    private final C2003a f8791e = new C2003a(128);

    /* renamed from: f */
    private final C2014w f8792f;

    /* renamed from: g */
    private C2004b f8793g;

    /* renamed from: h */
    private long f8794h;

    /* renamed from: i */
    private String f8795i;

    /* renamed from: j */
    private AbstractC1849b0 f8796j;

    /* renamed from: k */
    private boolean f8797k;

    /* renamed from: l */
    private long f8798l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.q$a */
    /* loaded from: classes.dex */
    public static final class C2003a {

        /* renamed from: a */
        private static final byte[] f8799a = {0, 0, 1};

        /* renamed from: b */
        private boolean f8800b;

        /* renamed from: c */
        private int f8801c;

        /* renamed from: d */
        public int f8802d;

        /* renamed from: e */
        public int f8803e;

        /* renamed from: f */
        public byte[] f8804f;

        public C2003a(int i) {
            this.f8804f = new byte[i];
        }

        /* renamed from: a */
        public void mo7798a(byte[] bArr, int i, int i2) {
            if (!this.f8800b) {
                return;
            }
            int i3 = i2 - i;
            byte[] bArr2 = this.f8804f;
            int length = bArr2.length;
            int i4 = this.f8802d;
            if (length < i4 + i3) {
                this.f8804f = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f8804f, this.f8802d, i3);
            this.f8802d += i3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
            if (r9 != 181) goto L24;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo7799b(int i, int i2) {
            int i3 = this.f8801c;
            if (i3 != 0) {
                int i4 = 2;
                if (i3 != 1) {
                    if (i3 != 2) {
                        i4 = 4;
                        if (i3 == 3) {
                            if ((i & 240) == 32) {
                                this.f8803e = this.f8802d;
                                this.f8801c = i4;
                            }
                            C2467u.m12054h("H263Reader", "Unexpected start code value");
                            mo7800c();
                        } else if (i3 != 4) {
                            throw new IllegalStateException();
                        } else {
                            if (i == 179 || i == 181) {
                                this.f8802d -= i2;
                                this.f8800b = false;
                                return true;
                            }
                        }
                    } else {
                        if (i <= 31) {
                            this.f8801c = 3;
                        }
                        C2467u.m12054h("H263Reader", "Unexpected start code value");
                        mo7800c();
                    }
                }
            } else if (i == 176) {
                this.f8801c = 1;
                this.f8800b = true;
            }
            byte[] bArr = f8799a;
            mo7798a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void mo7800c() {
            this.f8800b = false;
            this.f8802d = 0;
            this.f8801c = 0;
        }
    }

    /* renamed from: c.i.a.a.i2.n0.q$b */
    /* loaded from: classes.dex */
    private static final class C2004b {

        /* renamed from: a */
        private final AbstractC1849b0 f8805a;

        /* renamed from: b */
        private boolean f8806b;

        /* renamed from: c */
        private boolean f8807c;

        /* renamed from: d */
        private boolean f8808d;

        /* renamed from: e */
        private int f8809e;

        /* renamed from: f */
        private int f8810f;

        /* renamed from: g */
        private long f8811g;

        /* renamed from: h */
        private long f8812h;

        public C2004b(AbstractC1849b0 abstractC1849b0) {
            this.f8805a = abstractC1849b0;
        }

        /* renamed from: a */
        public void mo7801a(byte[] bArr, int i, int i2) {
            if (this.f8807c) {
                int i3 = this.f8810f;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f8810f = i3 + (i2 - i);
                    return;
                }
                this.f8808d = ((bArr[i4] & 192) >> 6) == 0;
                this.f8807c = false;
            }
        }

        /* renamed from: b */
        public void mo7802b(long j, int i, boolean z) {
            if (this.f8809e == 182 && z && this.f8806b) {
                boolean z2 = this.f8808d;
                this.f8805a.mo7625d(this.f8812h, z2 ? 1 : 0, (int) (j - this.f8811g), i, null);
            }
            if (this.f8809e != 179) {
                this.f8811g = j;
            }
        }

        /* renamed from: c */
        public void mo7803c(int i, long j) {
            this.f8809e = i;
            this.f8808d = false;
            boolean z = true;
            this.f8806b = i == 182 || i == 179;
            if (i != 182) {
                z = false;
            }
            this.f8807c = z;
            this.f8810f = 0;
            this.f8812h = j;
        }

        /* renamed from: d */
        public void mo7804d() {
            this.f8806b = false;
            this.f8807c = false;
            this.f8808d = false;
            this.f8809e = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2002q(C1995k0 c1995k0) {
        C2419b0 c2419b0;
        this.f8788b = c1995k0;
        if (c1995k0 != null) {
            this.f8792f = new C2014w(178, 128);
            c2419b0 = new C2419b0();
        } else {
            c2419b0 = null;
            this.f8792f = null;
        }
        this.f8789c = c2419b0;
    }

    /* renamed from: a */
    private static C2503v0 m9670a(C2003a c2003a, int i, String str) {
        byte[] copyOf = Arrays.copyOf(c2003a.f8804f, c2003a.f8802d);
        C2417a0 c2417a0 = new C2417a0(copyOf);
        c2417a0.mo8848s(i);
        c2417a0.mo8848s(4);
        c2417a0.mo8846q();
        c2417a0.mo8847r(8);
        if (c2417a0.mo8836g()) {
            c2417a0.mo8847r(4);
            c2417a0.mo8847r(3);
        }
        int mo8837h = c2417a0.mo8837h(4);
        float f = 1.0f;
        if (mo8837h == 15) {
            int mo8837h2 = c2417a0.mo8837h(8);
            int mo8837h3 = c2417a0.mo8837h(8);
            if (mo8837h3 != 0) {
                f = mo8837h2 / mo8837h3;
            }
            C2467u.m12054h("H263Reader", "Invalid aspect ratio");
        } else {
            float[] fArr = f8787a;
            if (mo8837h < fArr.length) {
                f = fArr[mo8837h];
            }
            C2467u.m12054h("H263Reader", "Invalid aspect ratio");
        }
        if (c2417a0.mo8836g()) {
            c2417a0.mo8847r(2);
            c2417a0.mo8847r(1);
            if (c2417a0.mo8836g()) {
                c2417a0.mo8847r(15);
                c2417a0.mo8846q();
                c2417a0.mo8847r(15);
                c2417a0.mo8846q();
                c2417a0.mo8847r(15);
                c2417a0.mo8846q();
                c2417a0.mo8847r(3);
                c2417a0.mo8847r(11);
                c2417a0.mo8846q();
                c2417a0.mo8847r(15);
                c2417a0.mo8846q();
            }
        }
        if (c2417a0.mo8837h(2) != 0) {
            C2467u.m12054h("H263Reader", "Unhandled video object layer shape");
        }
        c2417a0.mo8846q();
        int mo8837h4 = c2417a0.mo8837h(16);
        c2417a0.mo8846q();
        if (c2417a0.mo8836g()) {
            if (mo8837h4 == 0) {
                C2467u.m12054h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = mo8837h4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                c2417a0.mo8847r(i2);
            }
        }
        c2417a0.mo8846q();
        int mo8837h5 = c2417a0.mo8837h(13);
        c2417a0.mo8846q();
        int mo8837h6 = c2417a0.mo8837h(13);
        c2417a0.mo8846q();
        c2417a0.mo8846q();
        return new C2503v0.C2505b().mo9064S(str).mo9076e0("video/mp4v-es").mo9081j0(mo8837h5).mo9062Q(mo8837h6).mo9072a0(f).mo9065T(Collections.singletonList(copyOf)).mo9050E();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        C2427f.m11769h(this.f8793g);
        C2427f.m11769h(this.f8796j);
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        byte[] mo8870d = c2419b0.mo8870d();
        this.f8794h += c2419b0.mo8867a();
        this.f8796j.mo7624c(c2419b0, c2419b0.mo8867a());
        while (true) {
            int m12090c = C2474z.m12090c(mo8870d, mo8871e, mo8872f, this.f8790d);
            if (m12090c == mo8872f) {
                break;
            }
            int i = m12090c + 3;
            int i2 = c2419b0.mo8870d()[i] & 255;
            int i3 = m12090c - mo8871e;
            int i4 = 0;
            if (!this.f8797k) {
                if (i3 > 0) {
                    this.f8791e.mo7798a(mo8870d, mo8871e, m12090c);
                }
                if (this.f8791e.mo7799b(i2, i3 < 0 ? -i3 : 0)) {
                    AbstractC1849b0 abstractC1849b0 = this.f8796j;
                    C2003a c2003a = this.f8791e;
                    abstractC1849b0.mo7626e(m9670a(c2003a, c2003a.f8803e, (String) C2427f.m11766e(this.f8795i)));
                    this.f8797k = true;
                }
            }
            this.f8793g.mo7801a(mo8870d, mo8871e, m12090c);
            C2014w c2014w = this.f8792f;
            if (c2014w != null) {
                if (i3 > 0) {
                    c2014w.mo7820a(mo8870d, mo8871e, m12090c);
                } else {
                    i4 = -i3;
                }
                if (this.f8792f.mo7821b(i4)) {
                    C2014w c2014w2 = this.f8792f;
                    ((C2419b0) C2458p0.m11962i(this.f8789c)).mo8863N(this.f8792f.f8931d, C2474z.m12098k(c2014w2.f8931d, c2014w2.f8932e));
                    ((C1995k0) C2458p0.m11962i(this.f8788b)).mo7793a(this.f8798l, this.f8789c);
                }
                if (i2 == 178 && c2419b0.mo8870d()[m12090c + 2] == 1) {
                    this.f8792f.mo7824e(i2);
                }
            }
            int i5 = mo8872f - m12090c;
            this.f8793g.mo7802b(this.f8794h - i5, i5, this.f8797k);
            this.f8793g.mo7803c(i2, this.f8798l);
            mo8871e = i;
        }
        if (!this.f8797k) {
            this.f8791e.mo7798a(mo8870d, mo8871e, mo8872f);
        }
        this.f8793g.mo7801a(mo8870d, mo8871e, mo8872f);
        C2014w c2014w3 = this.f8792f;
        if (c2014w3 != null) {
            c2014w3.mo7820a(mo8870d, mo8871e, mo8872f);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        C2474z.m12088a(this.f8790d);
        this.f8791e.mo7800c();
        C2004b c2004b = this.f8793g;
        if (c2004b != null) {
            c2004b.mo7804d();
        }
        C2014w c2014w = this.f8792f;
        if (c2014w != null) {
            c2014w.mo7823d();
        }
        this.f8794h = 0L;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8795i = c1991d.mo7790b();
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 2);
        this.f8796j = mo7663f;
        this.f8793g = new C2004b(mo7663f);
        C1995k0 c1995k0 = this.f8788b;
        if (c1995k0 != null) {
            c1995k0.mo7794b(abstractC1944l, c1991d);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8798l = j;
    }
}
