package p063c.p120j.p121a.p122a.p131i2.p141n0;

import java.util.Arrays;
import java.util.Collections;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: c.j.a.a.i2.n0.q */
/* loaded from: classes.dex */
public final class C2044q implements AbstractC2041o {

    /* renamed from: a */
    private static final float[] f8821a = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: b */
    private final C2037k0 f8822b;

    /* renamed from: c */
    private final C2461b0 f8823c;

    /* renamed from: d */
    private final boolean[] f8824d = new boolean[4];

    /* renamed from: e */
    private final C2045a f8825e = new C2045a(128);

    /* renamed from: f */
    private final C2056w f8826f;

    /* renamed from: g */
    private C2046b f8827g;

    /* renamed from: h */
    private long f8828h;

    /* renamed from: i */
    private String f8829i;

    /* renamed from: j */
    private AbstractC1891b0 f8830j;

    /* renamed from: k */
    private boolean f8831k;

    /* renamed from: l */
    private long f8832l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.n0.q$a */
    /* loaded from: classes.dex */
    public static final class C2045a {

        /* renamed from: a */
        private static final byte[] f8833a = {0, 0, 1};

        /* renamed from: b */
        private boolean f8834b;

        /* renamed from: c */
        private int f8835c;

        /* renamed from: d */
        public int f8836d;

        /* renamed from: e */
        public int f8837e;

        /* renamed from: f */
        public byte[] f8838f;

        public C2045a(int i) {
            this.f8838f = new byte[i];
        }

        /* renamed from: a */
        public void m20032a(byte[] bArr, int i, int i2) {
            if (!this.f8834b) {
                return;
            }
            int i3 = i2 - i;
            byte[] bArr2 = this.f8838f;
            int length = bArr2.length;
            int i4 = this.f8836d;
            if (length < i4 + i3) {
                this.f8838f = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f8838f, this.f8836d, i3);
            this.f8836d += i3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
            if (r9 != 181) goto L24;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m20031b(int i, int i2) {
            int i3 = this.f8835c;
            if (i3 != 0) {
                int i4 = 2;
                if (i3 != 1) {
                    if (i3 != 2) {
                        i4 = 4;
                        if (i3 == 3) {
                            if ((i & 240) == 32) {
                                this.f8837e = this.f8836d;
                                this.f8835c = i4;
                            }
                            C2509u.m18303h("H263Reader", "Unexpected start code value");
                            m20030c();
                        } else if (i3 != 4) {
                            throw new IllegalStateException();
                        } else {
                            if (i == 179 || i == 181) {
                                this.f8836d -= i2;
                                this.f8834b = false;
                                return true;
                            }
                        }
                    } else {
                        if (i <= 31) {
                            this.f8835c = 3;
                        }
                        C2509u.m18303h("H263Reader", "Unexpected start code value");
                        m20030c();
                    }
                }
            } else if (i == 176) {
                this.f8835c = 1;
                this.f8834b = true;
            }
            byte[] bArr = f8833a;
            m20032a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void m20030c() {
            this.f8834b = false;
            this.f8836d = 0;
            this.f8835c = 0;
        }
    }

    /* renamed from: c.j.a.a.i2.n0.q$b */
    /* loaded from: classes.dex */
    private static final class C2046b {

        /* renamed from: a */
        private final AbstractC1891b0 f8839a;

        /* renamed from: b */
        private boolean f8840b;

        /* renamed from: c */
        private boolean f8841c;

        /* renamed from: d */
        private boolean f8842d;

        /* renamed from: e */
        private int f8843e;

        /* renamed from: f */
        private int f8844f;

        /* renamed from: g */
        private long f8845g;

        /* renamed from: h */
        private long f8846h;

        public C2046b(AbstractC1891b0 abstractC1891b0) {
            this.f8839a = abstractC1891b0;
        }

        /* renamed from: a */
        public void m20029a(byte[] bArr, int i, int i2) {
            if (this.f8841c) {
                int i3 = this.f8844f;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f8844f = i3 + (i2 - i);
                    return;
                }
                this.f8842d = ((bArr[i4] & 192) >> 6) == 0;
                this.f8841c = false;
            }
        }

        /* renamed from: b */
        public void m20028b(long j, int i, boolean z) {
            if (this.f8843e == 182 && z && this.f8840b) {
                boolean z2 = this.f8842d;
                this.f8839a.mo12785d(this.f8846h, z2 ? 1 : 0, (int) (j - this.f8845g), i, null);
            }
            if (this.f8843e != 179) {
                this.f8845g = j;
            }
        }

        /* renamed from: c */
        public void m20027c(int i, long j) {
            this.f8843e = i;
            this.f8842d = false;
            boolean z = true;
            this.f8840b = i == 182 || i == 179;
            if (i != 182) {
                z = false;
            }
            this.f8841c = z;
            this.f8844f = 0;
            this.f8846h = j;
        }

        /* renamed from: d */
        public void m20026d() {
            this.f8840b = false;
            this.f8841c = false;
            this.f8842d = false;
            this.f8843e = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2044q(C2037k0 c2037k0) {
        C2461b0 c2461b0;
        this.f8822b = c2037k0;
        if (c2037k0 != null) {
            this.f8826f = new C2056w(178, 128);
            c2461b0 = new C2461b0();
        } else {
            c2461b0 = null;
            this.f8826f = null;
        }
        this.f8823c = c2461b0;
    }

    /* renamed from: a */
    private static C2545v0 m20033a(C2045a c2045a, int i, String str) {
        byte[] copyOf = Arrays.copyOf(c2045a.f8838f, c2045a.f8836d);
        C2459a0 c2459a0 = new C2459a0(copyOf);
        c2459a0.m18632s(i);
        c2459a0.m18632s(4);
        c2459a0.m18634q();
        c2459a0.m18633r(8);
        if (c2459a0.m18644g()) {
            c2459a0.m18633r(4);
            c2459a0.m18633r(3);
        }
        int m18643h = c2459a0.m18643h(4);
        float f = 1.0f;
        if (m18643h == 15) {
            int m18643h2 = c2459a0.m18643h(8);
            int m18643h3 = c2459a0.m18643h(8);
            if (m18643h3 != 0) {
                f = m18643h2 / m18643h3;
            }
            C2509u.m18303h("H263Reader", "Invalid aspect ratio");
        } else {
            float[] fArr = f8821a;
            if (m18643h < fArr.length) {
                f = fArr[m18643h];
            }
            C2509u.m18303h("H263Reader", "Invalid aspect ratio");
        }
        if (c2459a0.m18644g()) {
            c2459a0.m18633r(2);
            c2459a0.m18633r(1);
            if (c2459a0.m18644g()) {
                c2459a0.m18633r(15);
                c2459a0.m18634q();
                c2459a0.m18633r(15);
                c2459a0.m18634q();
                c2459a0.m18633r(15);
                c2459a0.m18634q();
                c2459a0.m18633r(3);
                c2459a0.m18633r(11);
                c2459a0.m18634q();
                c2459a0.m18633r(15);
                c2459a0.m18634q();
            }
        }
        if (c2459a0.m18643h(2) != 0) {
            C2509u.m18303h("H263Reader", "Unhandled video object layer shape");
        }
        c2459a0.m18634q();
        int m18643h4 = c2459a0.m18643h(16);
        c2459a0.m18634q();
        if (c2459a0.m18644g()) {
            if (m18643h4 == 0) {
                C2509u.m18303h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = m18643h4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                c2459a0.m18633r(i2);
            }
        }
        c2459a0.m18634q();
        int m18643h5 = c2459a0.m18643h(13);
        c2459a0.m18634q();
        int m18643h6 = c2459a0.m18643h(13);
        c2459a0.m18634q();
        c2459a0.m18634q();
        return new C2545v0.C2547b().m18031S(str).m18014e0("video/mp4v-es").m18004j0(m18643h5).m18033Q(m18643h6).m18022a0(f).m18030T(Collections.singletonList(copyOf)).m18045E();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        C2469f.m18564h(this.f8827g);
        C2469f.m18564h(this.f8830j);
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        byte[] m18611d = c2461b0.m18611d();
        this.f8828h += c2461b0.m18614a();
        this.f8830j.mo12791c(c2461b0, c2461b0.m18614a());
        while (true) {
            int m18267c = C2516z.m18267c(m18611d, m18610e, m18609f, this.f8824d);
            if (m18267c == m18609f) {
                break;
            }
            int i = m18267c + 3;
            int i2 = c2461b0.m18611d()[i] & 255;
            int i3 = m18267c - m18610e;
            int i4 = 0;
            if (!this.f8831k) {
                if (i3 > 0) {
                    this.f8825e.m20032a(m18611d, m18610e, m18267c);
                }
                if (this.f8825e.m20031b(i2, i3 < 0 ? -i3 : 0)) {
                    AbstractC1891b0 abstractC1891b0 = this.f8830j;
                    C2045a c2045a = this.f8825e;
                    abstractC1891b0.mo12790e(m20033a(c2045a, c2045a.f8837e, (String) C2469f.m18567e(this.f8829i)));
                    this.f8831k = true;
                }
            }
            this.f8827g.m20029a(m18611d, m18610e, m18267c);
            C2056w c2056w = this.f8826f;
            if (c2056w != null) {
                if (i3 > 0) {
                    c2056w.m19977a(m18611d, m18610e, m18267c);
                } else {
                    i4 = -i3;
                }
                if (this.f8826f.m19976b(i4)) {
                    C2056w c2056w2 = this.f8826f;
                    ((C2461b0) C2500p0.m18394i(this.f8823c)).m18618N(this.f8826f.f8965d, C2516z.m18259k(c2056w2.f8965d, c2056w2.f8966e));
                    ((C2037k0) C2500p0.m18394i(this.f8822b)).m20049a(this.f8832l, this.f8823c);
                }
                if (i2 == 178 && c2461b0.m18611d()[m18267c + 2] == 1) {
                    this.f8826f.m19973e(i2);
                }
            }
            int i5 = m18609f - m18267c;
            this.f8827g.m20028b(this.f8828h - i5, i5, this.f8831k);
            this.f8827g.m20027c(i2, this.f8832l);
            m18610e = i;
        }
        if (!this.f8831k) {
            this.f8825e.m20032a(m18611d, m18610e, m18609f);
        }
        this.f8827g.m20029a(m18611d, m18610e, m18609f);
        C2056w c2056w3 = this.f8826f;
        if (c2056w3 != null) {
            c2056w3.m19977a(m18611d, m18610e, m18609f);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        C2516z.m18269a(this.f8824d);
        this.f8825e.m20030c();
        C2046b c2046b = this.f8827g;
        if (c2046b != null) {
            c2046b.m20026d();
        }
        C2056w c2056w = this.f8826f;
        if (c2056w != null) {
            c2056w.m19974d();
        }
        this.f8828h = 0L;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8829i = c2033d.m20079b();
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 2);
        this.f8830j = mo12816f;
        this.f8827g = new C2046b(mo12816f);
        C2037k0 c2037k0 = this.f8822b;
        if (c2037k0 != null) {
            c2037k0.m20048b(abstractC1986l, c2033d);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8832l = j;
    }
}
