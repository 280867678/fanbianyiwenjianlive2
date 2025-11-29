package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.Pair;
import com.umeng.analytics.pro.C6537cb;
import java.util.Arrays;
import java.util.Collections;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: c.i.a.a.i2.n0.p */
/* loaded from: classes.dex */
public final class C2018p implements AbstractC2017o {

    /* renamed from: a */
    private static final double[] f8771a = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: b */
    private String f8772b;

    /* renamed from: c */
    private AbstractC1867b0 f8773c;

    /* renamed from: d */
    private final C2013k0 f8774d;

    /* renamed from: e */
    private final C2437b0 f8775e;

    /* renamed from: f */
    private final C2032w f8776f;

    /* renamed from: g */
    private final boolean[] f8777g;

    /* renamed from: h */
    private final C2019a f8778h;

    /* renamed from: i */
    private long f8779i;

    /* renamed from: j */
    private boolean f8780j;

    /* renamed from: k */
    private boolean f8781k;

    /* renamed from: l */
    private long f8782l;

    /* renamed from: m */
    private long f8783m;

    /* renamed from: n */
    private long f8784n;

    /* renamed from: o */
    private long f8785o;

    /* renamed from: p */
    private boolean f8786p;

    /* renamed from: q */
    private boolean f8787q;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.p$a */
    /* loaded from: classes.dex */
    public static final class C2019a {

        /* renamed from: a */
        private static final byte[] f8788a = {0, 0, 1};

        /* renamed from: b */
        private boolean f8789b;

        /* renamed from: c */
        public int f8790c;

        /* renamed from: d */
        public int f8791d;

        /* renamed from: e */
        public byte[] f8792e;

        public C2019a(int i) {
            this.f8792e = new byte[i];
        }

        /* renamed from: a */
        public void m19029a(byte[] bArr, int i, int i2) {
            if (!this.f8789b) {
                return;
            }
            int i3 = i2 - i;
            byte[] bArr2 = this.f8792e;
            int length = bArr2.length;
            int i4 = this.f8790c;
            if (length < i4 + i3) {
                this.f8792e = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f8792e, this.f8790c, i3);
            this.f8790c += i3;
        }

        /* renamed from: b */
        public boolean m19028b(int i, int i2) {
            if (this.f8789b) {
                int i3 = this.f8790c - i2;
                this.f8790c = i3;
                if (this.f8791d != 0 || i != 181) {
                    this.f8789b = false;
                    return true;
                }
                this.f8791d = i3;
            } else if (i == 179) {
                this.f8789b = true;
            }
            byte[] bArr = f8788a;
            m19029a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void m19027c() {
            this.f8789b = false;
            this.f8790c = 0;
            this.f8791d = 0;
        }
    }

    public C2018p() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2018p(C2013k0 c2013k0) {
        C2437b0 c2437b0;
        this.f8774d = c2013k0;
        this.f8777g = new boolean[4];
        this.f8778h = new C2019a(128);
        if (c2013k0 != null) {
            this.f8776f = new C2032w(178, 128);
            c2437b0 = new C2437b0();
        } else {
            c2437b0 = null;
            this.f8776f = null;
        }
        this.f8775e = c2437b0;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Pair<C2521v0, Long> m19030a(C2019a c2019a, String str) {
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        byte[] copyOf = Arrays.copyOf(c2019a.f8792e, c2019a.f8790c);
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
            C2521v0 m17038E = new C2521v0.C2523b().m17024S(str).m17007e0("video/mpeg2").m16997j0(i5).m17026Q(i6).m17015a0(f2).m17023T(Collections.singletonList(copyOf)).m17038E();
            long j = 0;
            i2 = (copyOf[7] & C6537cb.f26430m) - 1;
            if (i2 >= 0) {
                double[] dArr = f8771a;
                if (i2 < dArr.length) {
                    double d = dArr[i2];
                    int i8 = c2019a.f8791d + 9;
                    int i9 = (copyOf[i8] & 96) >> 5;
                    if (i9 != (copyOf[i8] & 31)) {
                        d *= (i9 + 1.0d) / (i3 + 1);
                    }
                    j = (long) (1000000.0d / d);
                }
            }
            return Pair.create(m17038E, Long.valueOf(j));
        } else {
            f = i6 * 121;
            i = i5 * 100;
        }
        f2 = f / i;
        C2521v0 m17038E2 = new C2521v0.C2523b().m17024S(str).m17007e0("video/mpeg2").m16997j0(i5).m17026Q(i6).m17015a0(f2).m17023T(Collections.singletonList(copyOf)).m17038E();
        long j2 = 0;
        i2 = (copyOf[7] & C6537cb.f26430m) - 1;
        if (i2 >= 0) {
        }
        return Pair.create(m17038E2, Long.valueOf(j2));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        int i;
        C2445f.m17557h(this.f8773c);
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        byte[] m17604d = c2437b0.m17604d();
        this.f8779i += c2437b0.m17607a();
        this.f8773c.mo11881c(c2437b0, c2437b0.m17607a());
        while (true) {
            int m17260c = C2492z.m17260c(m17604d, m17603e, m17602f, this.f8777g);
            if (m17260c == m17602f) {
                break;
            }
            int i2 = m17260c + 3;
            int i3 = c2437b0.m17604d()[i2] & 255;
            int i4 = m17260c - m17603e;
            boolean z = false;
            if (!this.f8781k) {
                if (i4 > 0) {
                    this.f8778h.m19029a(m17604d, m17603e, m17260c);
                }
                if (this.f8778h.m19028b(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<C2521v0, Long> m19030a = m19030a(this.f8778h, (String) C2445f.m17560e(this.f8772b));
                    this.f8773c.mo11880e((C2521v0) m19030a.first);
                    this.f8782l = ((Long) m19030a.second).longValue();
                    this.f8781k = true;
                }
            }
            C2032w c2032w = this.f8776f;
            if (c2032w != null) {
                if (i4 > 0) {
                    c2032w.m18970a(m17604d, m17603e, m17260c);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f8776f.m18969b(i)) {
                    C2032w c2032w2 = this.f8776f;
                    ((C2437b0) C2476p0.m17387i(this.f8775e)).m17611N(this.f8776f.f8937d, C2492z.m17252k(c2032w2.f8937d, c2032w2.f8938e));
                    ((C2013k0) C2476p0.m17387i(this.f8774d)).m19042a(this.f8785o, this.f8775e);
                }
                if (i3 == 178 && c2437b0.m17604d()[m17260c + 2] == 1) {
                    this.f8776f.m18966e(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = m17602f - m17260c;
                if (this.f8780j && this.f8787q && this.f8781k) {
                    this.f8773c.mo11875d(this.f8785o, this.f8786p ? 1 : 0, ((int) (this.f8779i - this.f8784n)) - i5, i5, null);
                }
                boolean z2 = this.f8780j;
                if (!z2 || this.f8787q) {
                    this.f8784n = this.f8779i - i5;
                    long j = this.f8783m;
                    if (j == -9223372036854775807L) {
                        j = z2 ? this.f8785o + this.f8782l : 0L;
                    }
                    this.f8785o = j;
                    this.f8786p = false;
                    this.f8783m = -9223372036854775807L;
                    this.f8780j = true;
                }
                if (i3 == 0) {
                    z = true;
                }
                this.f8787q = z;
            } else if (i3 == 184) {
                this.f8786p = true;
            }
            m17603e = i2;
        }
        if (!this.f8781k) {
            this.f8778h.m19029a(m17604d, m17603e, m17602f);
        }
        C2032w c2032w3 = this.f8776f;
        if (c2032w3 != null) {
            c2032w3.m18970a(m17604d, m17603e, m17602f);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        C2492z.m17262a(this.f8777g);
        this.f8778h.m19027c();
        C2032w c2032w = this.f8776f;
        if (c2032w != null) {
            c2032w.m18967d();
        }
        this.f8779i = 0L;
        this.f8780j = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8772b = c2009d.m19072b();
        this.f8773c = abstractC1962l.mo11906f(c2009d.m19071c(), 2);
        C2013k0 c2013k0 = this.f8774d;
        if (c2013k0 != null) {
            c2013k0.m19041b(abstractC1962l, c2009d);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8783m = j;
    }
}
