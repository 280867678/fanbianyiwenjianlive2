package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.Pair;
import com.umeng.analytics.pro.C6510cb;
import java.util.Arrays;
import java.util.Collections;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: c.i.a.a.i2.n0.p */
/* loaded from: classes.dex */
public final class C2000p implements AbstractC1999o {

    /* renamed from: a */
    private static final double[] f8765a = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: b */
    private String f8766b;

    /* renamed from: c */
    private AbstractC1849b0 f8767c;

    /* renamed from: d */
    private final C1995k0 f8768d;

    /* renamed from: e */
    private final C2419b0 f8769e;

    /* renamed from: f */
    private final C2014w f8770f;

    /* renamed from: g */
    private final boolean[] f8771g;

    /* renamed from: h */
    private final C2001a f8772h;

    /* renamed from: i */
    private long f8773i;

    /* renamed from: j */
    private boolean f8774j;

    /* renamed from: k */
    private boolean f8775k;

    /* renamed from: l */
    private long f8776l;

    /* renamed from: m */
    private long f8777m;

    /* renamed from: n */
    private long f8778n;

    /* renamed from: o */
    private long f8779o;

    /* renamed from: p */
    private boolean f8780p;

    /* renamed from: q */
    private boolean f8781q;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.p$a */
    /* loaded from: classes.dex */
    public static final class C2001a {

        /* renamed from: a */
        private static final byte[] f8782a = {0, 0, 1};

        /* renamed from: b */
        private boolean f8783b;

        /* renamed from: c */
        public int f8784c;

        /* renamed from: d */
        public int f8785d;

        /* renamed from: e */
        public byte[] f8786e;

        public C2001a(int i) {
            this.f8786e = new byte[i];
        }

        /* renamed from: a */
        public void mo7795a(byte[] bArr, int i, int i2) {
            if (!this.f8783b) {
                return;
            }
            int i3 = i2 - i;
            byte[] bArr2 = this.f8786e;
            int length = bArr2.length;
            int i4 = this.f8784c;
            if (length < i4 + i3) {
                this.f8786e = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f8786e, this.f8784c, i3);
            this.f8784c += i3;
        }

        /* renamed from: b */
        public boolean mo7796b(int i, int i2) {
            if (this.f8783b) {
                int i3 = this.f8784c - i2;
                this.f8784c = i3;
                if (this.f8785d != 0 || i != 181) {
                    this.f8783b = false;
                    return true;
                }
                this.f8785d = i3;
            } else if (i == 179) {
                this.f8783b = true;
            }
            byte[] bArr = f8782a;
            mo7795a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void mo7797c() {
            this.f8783b = false;
            this.f8784c = 0;
            this.f8785d = 0;
        }
    }

    public C2000p() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2000p(C1995k0 c1995k0) {
        C2419b0 c2419b0;
        this.f8768d = c1995k0;
        this.f8771g = new boolean[4];
        this.f8772h = new C2001a(128);
        if (c1995k0 != null) {
            this.f8770f = new C2014w(178, 128);
            c2419b0 = new C2419b0();
        } else {
            c2419b0 = null;
            this.f8770f = null;
        }
        this.f8769e = c2419b0;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Pair<C2503v0, Long> m9661a(C2001a c2001a, String str) {
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        byte[] copyOf = Arrays.copyOf(c2001a.f8786e, c2001a.f8784c);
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
            C2503v0 mo9050E = new C2503v0.C2505b().mo9064S(str).mo9076e0("video/mpeg2").mo9081j0(i5).mo9062Q(i6).mo9072a0(f2).mo9065T(Collections.singletonList(copyOf)).mo9050E();
            long j = 0;
            i2 = (copyOf[7] & C6510cb.f24269m) - 1;
            if (i2 >= 0) {
                double[] dArr = f8765a;
                if (i2 < dArr.length) {
                    double d = dArr[i2];
                    int i8 = c2001a.f8785d + 9;
                    int i9 = (copyOf[i8] & 96) >> 5;
                    if (i9 != (copyOf[i8] & 31)) {
                        d *= (i9 + 1.0d) / (i3 + 1);
                    }
                    j = (long) (1000000.0d / d);
                }
            }
            return Pair.create(mo9050E, Long.valueOf(j));
        } else {
            f = i6 * 121;
            i = i5 * 100;
        }
        f2 = f / i;
        C2503v0 mo9050E2 = new C2503v0.C2505b().mo9064S(str).mo9076e0("video/mpeg2").mo9081j0(i5).mo9062Q(i6).mo9072a0(f2).mo9065T(Collections.singletonList(copyOf)).mo9050E();
        long j2 = 0;
        i2 = (copyOf[7] & C6510cb.f24269m) - 1;
        if (i2 >= 0) {
        }
        return Pair.create(mo9050E2, Long.valueOf(j2));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        int i;
        C2427f.m11769h(this.f8767c);
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        byte[] mo8870d = c2419b0.mo8870d();
        this.f8773i += c2419b0.mo8867a();
        this.f8767c.mo7624c(c2419b0, c2419b0.mo8867a());
        while (true) {
            int m12090c = C2474z.m12090c(mo8870d, mo8871e, mo8872f, this.f8771g);
            if (m12090c == mo8872f) {
                break;
            }
            int i2 = m12090c + 3;
            int i3 = c2419b0.mo8870d()[i2] & 255;
            int i4 = m12090c - mo8871e;
            boolean z = false;
            if (!this.f8775k) {
                if (i4 > 0) {
                    this.f8772h.mo7795a(mo8870d, mo8871e, m12090c);
                }
                if (this.f8772h.mo7796b(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<C2503v0, Long> m9661a = m9661a(this.f8772h, (String) C2427f.m11766e(this.f8766b));
                    this.f8767c.mo7626e((C2503v0) m9661a.first);
                    this.f8776l = ((Long) m9661a.second).longValue();
                    this.f8775k = true;
                }
            }
            C2014w c2014w = this.f8770f;
            if (c2014w != null) {
                if (i4 > 0) {
                    c2014w.mo7820a(mo8870d, mo8871e, m12090c);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f8770f.mo7821b(i)) {
                    C2014w c2014w2 = this.f8770f;
                    ((C2419b0) C2458p0.m11962i(this.f8769e)).mo8863N(this.f8770f.f8931d, C2474z.m12098k(c2014w2.f8931d, c2014w2.f8932e));
                    ((C1995k0) C2458p0.m11962i(this.f8768d)).mo7793a(this.f8779o, this.f8769e);
                }
                if (i3 == 178 && c2419b0.mo8870d()[m12090c + 2] == 1) {
                    this.f8770f.mo7824e(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = mo8872f - m12090c;
                if (this.f8774j && this.f8781q && this.f8775k) {
                    this.f8767c.mo7625d(this.f8779o, this.f8780p ? 1 : 0, ((int) (this.f8773i - this.f8778n)) - i5, i5, null);
                }
                boolean z2 = this.f8774j;
                if (!z2 || this.f8781q) {
                    this.f8778n = this.f8773i - i5;
                    long j = this.f8777m;
                    if (j == -9223372036854775807L) {
                        j = z2 ? this.f8779o + this.f8776l : 0L;
                    }
                    this.f8779o = j;
                    this.f8780p = false;
                    this.f8777m = -9223372036854775807L;
                    this.f8774j = true;
                }
                if (i3 == 0) {
                    z = true;
                }
                this.f8781q = z;
            } else if (i3 == 184) {
                this.f8780p = true;
            }
            mo8871e = i2;
        }
        if (!this.f8775k) {
            this.f8772h.mo7795a(mo8870d, mo8871e, mo8872f);
        }
        C2014w c2014w3 = this.f8770f;
        if (c2014w3 != null) {
            c2014w3.mo7820a(mo8870d, mo8871e, mo8872f);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        C2474z.m12088a(this.f8771g);
        this.f8772h.mo7797c();
        C2014w c2014w = this.f8770f;
        if (c2014w != null) {
            c2014w.mo7823d();
        }
        this.f8773i = 0L;
        this.f8774j = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8766b = c1991d.mo7790b();
        this.f8767c = abstractC1944l.mo7663f(c1991d.mo7791c(), 2);
        C1995k0 c1995k0 = this.f8768d;
        if (c1995k0 != null) {
            c1995k0.mo7794b(abstractC1944l, c1991d);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8777m = j;
    }
}
