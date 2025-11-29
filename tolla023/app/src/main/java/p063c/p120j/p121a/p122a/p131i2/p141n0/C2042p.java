package p063c.p120j.p121a.p122a.p131i2.p141n0;

import android.util.Pair;
import com.umeng.analytics.pro.C6879cb;
import java.util.Arrays;
import java.util.Collections;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: c.j.a.a.i2.n0.p */
/* loaded from: classes.dex */
public final class C2042p implements AbstractC2041o {

    /* renamed from: a */
    private static final double[] f8799a = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: b */
    private String f8800b;

    /* renamed from: c */
    private AbstractC1891b0 f8801c;

    /* renamed from: d */
    private final C2037k0 f8802d;

    /* renamed from: e */
    private final C2461b0 f8803e;

    /* renamed from: f */
    private final C2056w f8804f;

    /* renamed from: g */
    private final boolean[] f8805g;

    /* renamed from: h */
    private final C2043a f8806h;

    /* renamed from: i */
    private long f8807i;

    /* renamed from: j */
    private boolean f8808j;

    /* renamed from: k */
    private boolean f8809k;

    /* renamed from: l */
    private long f8810l;

    /* renamed from: m */
    private long f8811m;

    /* renamed from: n */
    private long f8812n;

    /* renamed from: o */
    private long f8813o;

    /* renamed from: p */
    private boolean f8814p;

    /* renamed from: q */
    private boolean f8815q;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.n0.p$a */
    /* loaded from: classes.dex */
    public static final class C2043a {

        /* renamed from: a */
        private static final byte[] f8816a = {0, 0, 1};

        /* renamed from: b */
        private boolean f8817b;

        /* renamed from: c */
        public int f8818c;

        /* renamed from: d */
        public int f8819d;

        /* renamed from: e */
        public byte[] f8820e;

        public C2043a(int i) {
            this.f8820e = new byte[i];
        }

        /* renamed from: a */
        public void m20036a(byte[] bArr, int i, int i2) {
            if (!this.f8817b) {
                return;
            }
            int i3 = i2 - i;
            byte[] bArr2 = this.f8820e;
            int length = bArr2.length;
            int i4 = this.f8818c;
            if (length < i4 + i3) {
                this.f8820e = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f8820e, this.f8818c, i3);
            this.f8818c += i3;
        }

        /* renamed from: b */
        public boolean m20035b(int i, int i2) {
            if (this.f8817b) {
                int i3 = this.f8818c - i2;
                this.f8818c = i3;
                if (this.f8819d != 0 || i != 181) {
                    this.f8817b = false;
                    return true;
                }
                this.f8819d = i3;
            } else if (i == 179) {
                this.f8817b = true;
            }
            byte[] bArr = f8816a;
            m20036a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void m20034c() {
            this.f8817b = false;
            this.f8818c = 0;
            this.f8819d = 0;
        }
    }

    public C2042p() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2042p(C2037k0 c2037k0) {
        C2461b0 c2461b0;
        this.f8802d = c2037k0;
        this.f8805g = new boolean[4];
        this.f8806h = new C2043a(128);
        if (c2037k0 != null) {
            this.f8804f = new C2056w(178, 128);
            c2461b0 = new C2461b0();
        } else {
            c2461b0 = null;
            this.f8804f = null;
        }
        this.f8803e = c2461b0;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Pair<C2545v0, Long> m20037a(C2043a c2043a, String str) {
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        byte[] copyOf = Arrays.copyOf(c2043a.f8820e, c2043a.f8818c);
        int i4 = copyOf[5] & 255;
        int i5 = ((copyOf[4] & 255) << 4) | (i4 >> 4);
        int i6 = ((i4 & 15) << 8) | (copyOf[6] & 255);
        int i7 = (copyOf[7] & 240) >> 4;
        if (i7 == 2) {
            f = i6 * 4;
            i = i5 * 3;
        } else if (i7 == 3) {
            f = i6 * 16;
            i = i5 * 9;
        } else if (i7 != 4) {
            f2 = 1.0f;
            C2545v0 m18045E = new C2545v0.C2547b().m18031S(str).m18014e0("video/mpeg2").m18004j0(i5).m18033Q(i6).m18022a0(f2).m18030T(Collections.singletonList(copyOf)).m18045E();
            long j = 0;
            i2 = (copyOf[7] & C6879cb.f27188m) - 1;
            if (i2 >= 0) {
                double[] dArr = f8799a;
                if (i2 < dArr.length) {
                    double d = dArr[i2];
                    int i8 = c2043a.f8819d + 9;
                    int i9 = (copyOf[i8] & 96) >> 5;
                    if (i9 != (copyOf[i8] & 31)) {
                        d *= (i9 + 1.0d) / (i3 + 1);
                    }
                    j = (long) (1000000.0d / d);
                }
            }
            return Pair.create(m18045E, Long.valueOf(j));
        } else {
            f = i6 * 121;
            i = i5 * 100;
        }
        f2 = f / i;
        C2545v0 m18045E2 = new C2545v0.C2547b().m18031S(str).m18014e0("video/mpeg2").m18004j0(i5).m18033Q(i6).m18022a0(f2).m18030T(Collections.singletonList(copyOf)).m18045E();
        long j2 = 0;
        i2 = (copyOf[7] & C6879cb.f27188m) - 1;
        if (i2 >= 0) {
        }
        return Pair.create(m18045E2, Long.valueOf(j2));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        int i;
        C2469f.m18564h(this.f8801c);
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        byte[] m18611d = c2461b0.m18611d();
        this.f8807i += c2461b0.m18614a();
        this.f8801c.mo12791c(c2461b0, c2461b0.m18614a());
        while (true) {
            int m18267c = C2516z.m18267c(m18611d, m18610e, m18609f, this.f8805g);
            if (m18267c == m18609f) {
                break;
            }
            int i2 = m18267c + 3;
            int i3 = c2461b0.m18611d()[i2] & 255;
            int i4 = m18267c - m18610e;
            boolean z = false;
            if (!this.f8809k) {
                if (i4 > 0) {
                    this.f8806h.m20036a(m18611d, m18610e, m18267c);
                }
                if (this.f8806h.m20035b(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<C2545v0, Long> m20037a = m20037a(this.f8806h, (String) C2469f.m18567e(this.f8800b));
                    this.f8801c.mo12790e((C2545v0) m20037a.first);
                    this.f8810l = ((Long) m20037a.second).longValue();
                    this.f8809k = true;
                }
            }
            C2056w c2056w = this.f8804f;
            if (c2056w != null) {
                if (i4 > 0) {
                    c2056w.m19977a(m18611d, m18610e, m18267c);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f8804f.m19976b(i)) {
                    C2056w c2056w2 = this.f8804f;
                    ((C2461b0) C2500p0.m18394i(this.f8803e)).m18618N(this.f8804f.f8965d, C2516z.m18259k(c2056w2.f8965d, c2056w2.f8966e));
                    ((C2037k0) C2500p0.m18394i(this.f8802d)).m20049a(this.f8813o, this.f8803e);
                }
                if (i3 == 178 && c2461b0.m18611d()[m18267c + 2] == 1) {
                    this.f8804f.m19973e(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = m18609f - m18267c;
                if (this.f8808j && this.f8815q && this.f8809k) {
                    this.f8801c.mo12785d(this.f8813o, this.f8814p ? 1 : 0, ((int) (this.f8807i - this.f8812n)) - i5, i5, null);
                }
                boolean z2 = this.f8808j;
                if (!z2 || this.f8815q) {
                    this.f8812n = this.f8807i - i5;
                    long j = this.f8811m;
                    if (j == -9223372036854775807L) {
                        j = z2 ? this.f8813o + this.f8810l : 0L;
                    }
                    this.f8813o = j;
                    this.f8814p = false;
                    this.f8811m = -9223372036854775807L;
                    this.f8808j = true;
                }
                if (i3 == 0) {
                    z = true;
                }
                this.f8815q = z;
            } else if (i3 == 184) {
                this.f8814p = true;
            }
            m18610e = i2;
        }
        if (!this.f8809k) {
            this.f8806h.m20036a(m18611d, m18610e, m18609f);
        }
        C2056w c2056w3 = this.f8804f;
        if (c2056w3 != null) {
            c2056w3.m19977a(m18611d, m18610e, m18609f);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        C2516z.m18269a(this.f8805g);
        this.f8806h.m20034c();
        C2056w c2056w = this.f8804f;
        if (c2056w != null) {
            c2056w.m19974d();
        }
        this.f8807i = 0L;
        this.f8808j = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8800b = c2033d.m20079b();
        this.f8801c = abstractC1986l.mo12816f(c2033d.m20078c(), 2);
        C2037k0 c2037k0 = this.f8802d;
        if (c2037k0 != null) {
            c2037k0.m20048b(abstractC1986l, c2033d);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8811m = j;
    }
}
