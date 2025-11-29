package p063c.p118i.p119a.p120a.p129i2.p140o0;

import android.util.Pair;
import com.arialyy.aria.core.listener.ISchedulers;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1689k0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.o0.b */
/* loaded from: classes.dex */
public final class C2022b implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8952a = C2021a.f8951b;

    /* renamed from: b */
    private AbstractC1944l f8953b;

    /* renamed from: c */
    private AbstractC1849b0 f8954c;

    /* renamed from: d */
    private AbstractC2024b f8955d;

    /* renamed from: e */
    private int f8956e = -1;

    /* renamed from: f */
    private long f8957f = -1;

    /* renamed from: c.i.a.a.i2.o0.b$a */
    /* loaded from: classes.dex */
    private static final class C2023a implements AbstractC2024b {

        /* renamed from: a */
        private static final int[] f8958a = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: b */
        private static final int[] f8959b = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, ISchedulers.IS_SUB_TASK, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: c */
        private final AbstractC1944l f8960c;

        /* renamed from: d */
        private final AbstractC1849b0 f8961d;

        /* renamed from: e */
        private final C2026c f8962e;

        /* renamed from: f */
        private final int f8963f;

        /* renamed from: g */
        private final byte[] f8964g;

        /* renamed from: h */
        private final C2419b0 f8965h;

        /* renamed from: i */
        private final int f8966i;

        /* renamed from: j */
        private final C2503v0 f8967j;

        /* renamed from: k */
        private int f8968k;

        /* renamed from: l */
        private long f8969l;

        /* renamed from: m */
        private int f8970m;

        /* renamed from: n */
        private long f8971n;

        public C2023a(AbstractC1944l abstractC1944l, AbstractC1849b0 abstractC1849b0, C2026c c2026c) {
            this.f8960c = abstractC1944l;
            this.f8961d = abstractC1849b0;
            this.f8962e = c2026c;
            int max = Math.max(1, c2026c.f8982c / 10);
            this.f8966i = max;
            C2419b0 c2419b0 = new C2419b0(c2026c.f8986g);
            c2419b0.mo8888v();
            int mo8888v = c2419b0.mo8888v();
            this.f8963f = mo8888v;
            int i = c2026c.f8981b;
            int i2 = (((c2026c.f8984e - (i * 4)) * 8) / (c2026c.f8985f * i)) + 1;
            if (mo8888v == i2) {
                int m11966k = C2458p0.m11966k(max, mo8888v);
                this.f8964g = new byte[c2026c.f8984e * m11966k];
                this.f8965h = new C2419b0(m11966k * m9786h(mo8888v, i));
                int i3 = ((c2026c.f8982c * c2026c.f8984e) * 8) / mo8888v;
                this.f8967j = new C2503v0.C2505b().mo9076e0("audio/raw").mo9052G(i3).mo9071Z(i3).mo9068W(m9786h(max, i)).mo9053H(c2026c.f8981b).mo9077f0(c2026c.f8982c).mo9070Y(2).mo9050E();
                return;
            }
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(mo8888v);
            throw new C1834h1(sb.toString());
        }

        /* renamed from: d */
        private void m9782d(byte[] bArr, int i, C2419b0 c2419b0) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f8962e.f8981b; i3++) {
                    m9783e(bArr, i2, i3, c2419b0.mo8870d());
                }
            }
            int m9785g = m9785g(this.f8963f * i);
            c2419b0.mo8865P(0);
            c2419b0.mo8864O(m9785g);
        }

        /* renamed from: e */
        private void m9783e(byte[] bArr, int i, int i2, byte[] bArr2) {
            C2026c c2026c = this.f8962e;
            int i3 = c2026c.f8984e;
            int i4 = c2026c.f8981b;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int i8 = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int min = Math.min(bArr[i5 + 2] & 255, 88);
            int i9 = f8959b[min];
            int i10 = ((i * this.f8963f * i4) + i2) * 2;
            bArr2[i10] = (byte) (i8 & 255);
            bArr2[i10 + 1] = (byte) (i8 >> 8);
            for (int i11 = 0; i11 < i7 * 2; i11++) {
                int i12 = bArr[((i11 / 8) * i4 * 4) + i6 + ((i11 / 2) % 4)] & 255;
                int i13 = i11 % 2 == 0 ? i12 & 15 : i12 >> 4;
                int i14 = ((((i13 & 7) * 2) + 1) * i9) >> 3;
                if ((i13 & 8) != 0) {
                    i14 = -i14;
                }
                i8 = C2458p0.m11978q(i8 + i14, -32768, 32767);
                i10 += i4 * 2;
                bArr2[i10] = (byte) (i8 & 255);
                bArr2[i10 + 1] = (byte) (i8 >> 8);
                int i15 = min + f8958a[i13];
                int[] iArr = f8959b;
                min = C2458p0.m11978q(i15, 0, iArr.length - 1);
                i9 = iArr[min];
            }
        }

        /* renamed from: f */
        private int m9784f(int i) {
            return i / (this.f8962e.f8981b * 2);
        }

        /* renamed from: g */
        private int m9785g(int i) {
            return m9786h(i, this.f8962e.f8981b);
        }

        /* renamed from: h */
        private static int m9786h(int i, int i2) {
            return i * 2 * i2;
        }

        /* renamed from: i */
        private void m9787i(int i) {
            long m11911I0 = this.f8969l + C2458p0.m11911I0(this.f8971n, 1000000L, this.f8962e.f8982c);
            int m9785g = m9785g(i);
            this.f8961d.mo7625d(m11911I0, 1, m9785g, this.f8970m - m9785g, null);
            this.f8971n += i;
            this.f8970m -= m9785g;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2022b.AbstractC2024b
        /* renamed from: a */
        public void mo7825a(long j) {
            this.f8968k = 0;
            this.f8969l = j;
            this.f8970m = 0;
            this.f8971n = 0L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2022b.AbstractC2024b
        /* renamed from: b */
        public void mo7826b(int i, long j) {
            this.f8960c.mo7664i(new C2029e(this.f8962e, this.f8963f, i, j));
            this.f8961d.mo7626e(this.f8967j);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0036 -> B:3:0x001c). Please submit an issue!!! */
        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2022b.AbstractC2024b
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo7827c(AbstractC1910k abstractC1910k, long j) {
            boolean z;
            int i;
            int m9784f;
            int i2;
            int m11966k = C2458p0.m11966k(this.f8966i - m9784f(this.f8970m), this.f8963f) * this.f8962e.f8984e;
            if (j != 0) {
                z = false;
                while (!z) {
                    if (this.f8968k >= m11966k) {
                        break;
                    }
                    int read = abstractC1910k.read(this.f8964g, this.f8968k, (int) Math.min(m11966k - i2, j));
                    if (read != -1) {
                        this.f8968k += read;
                    }
                }
                i = this.f8968k / this.f8962e.f8984e;
                if (i > 0) {
                    m9782d(this.f8964g, i, this.f8965h);
                    this.f8968k -= i * this.f8962e.f8984e;
                    int mo8872f = this.f8965h.mo8872f();
                    this.f8961d.mo7624c(this.f8965h, mo8872f);
                    int i3 = this.f8970m + mo8872f;
                    this.f8970m = i3;
                    int m9784f2 = m9784f(i3);
                    int i4 = this.f8966i;
                    if (m9784f2 >= i4) {
                        m9787i(i4);
                    }
                }
                if (z && (m9784f = m9784f(this.f8970m)) > 0) {
                    m9787i(m9784f);
                }
                return z;
            }
            z = true;
            while (!z) {
            }
            i = this.f8968k / this.f8962e.f8984e;
            if (i > 0) {
            }
            if (z) {
                m9787i(m9784f);
            }
            return z;
        }
    }

    /* renamed from: c.i.a.a.i2.o0.b$b */
    /* loaded from: classes.dex */
    private interface AbstractC2024b {
        /* renamed from: a */
        void mo7825a(long j);

        /* renamed from: b */
        void mo7826b(int i, long j);

        /* renamed from: c */
        boolean mo7827c(AbstractC1910k abstractC1910k, long j);
    }

    /* renamed from: c.i.a.a.i2.o0.b$c */
    /* loaded from: classes.dex */
    private static final class C2025c implements AbstractC2024b {

        /* renamed from: a */
        private final AbstractC1944l f8972a;

        /* renamed from: b */
        private final AbstractC1849b0 f8973b;

        /* renamed from: c */
        private final C2026c f8974c;

        /* renamed from: d */
        private final C2503v0 f8975d;

        /* renamed from: e */
        private final int f8976e;

        /* renamed from: f */
        private long f8977f;

        /* renamed from: g */
        private int f8978g;

        /* renamed from: h */
        private long f8979h;

        public C2025c(AbstractC1944l abstractC1944l, AbstractC1849b0 abstractC1849b0, C2026c c2026c, String str, int i) {
            this.f8972a = abstractC1944l;
            this.f8973b = abstractC1849b0;
            this.f8974c = c2026c;
            int i2 = (c2026c.f8981b * c2026c.f8985f) / 8;
            if (c2026c.f8984e == i2) {
                int i3 = c2026c.f8982c;
                int i4 = i3 * i2 * 8;
                int max = Math.max(i2, (i3 * i2) / 10);
                this.f8976e = max;
                this.f8975d = new C2503v0.C2505b().mo9076e0(str).mo9052G(i4).mo9071Z(i4).mo9068W(max).mo9053H(c2026c.f8981b).mo9077f0(c2026c.f8982c).mo9070Y(i).mo9050E();
                return;
            }
            int i5 = c2026c.f8984e;
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(i5);
            throw new C1834h1(sb.toString());
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2022b.AbstractC2024b
        /* renamed from: a */
        public void mo7825a(long j) {
            this.f8977f = j;
            this.f8978g = 0;
            this.f8979h = 0L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2022b.AbstractC2024b
        /* renamed from: b */
        public void mo7826b(int i, long j) {
            this.f8972a.mo7664i(new C2029e(this.f8974c, 1, i, j));
            this.f8973b.mo7626e(this.f8975d);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2022b.AbstractC2024b
        /* renamed from: c */
        public boolean mo7827c(AbstractC1910k abstractC1910k, long j) {
            int i;
            C2026c c2026c;
            int i2;
            int i3;
            long j2 = j;
            while (true) {
                i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i <= 0 || (i2 = this.f8978g) >= (i3 = this.f8976e)) {
                    break;
                }
                int mo7623b = this.f8973b.mo7623b(abstractC1910k, (int) Math.min(i3 - i2, j2), true);
                if (mo7623b == -1) {
                    j2 = 0;
                } else {
                    this.f8978g += mo7623b;
                    j2 -= mo7623b;
                }
            }
            int i4 = this.f8974c.f8984e;
            int i5 = this.f8978g / i4;
            if (i5 > 0) {
                int i6 = i5 * i4;
                int i7 = this.f8978g - i6;
                this.f8973b.mo7625d(this.f8977f + C2458p0.m11911I0(this.f8979h, 1000000L, c2026c.f8982c), 1, i6, i7, null);
                this.f8979h += i5;
                this.f8978g = i7;
            }
            return i <= 0;
        }
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    /* renamed from: a */
    private void m9776a() {
        C2427f.m11769h(this.f8954c);
        C2458p0.m11962i(this.f8953b);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC1899j[] m9777d() {
        return new AbstractC1899j[]{new C2022b()};
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8953b = abstractC1944l;
        this.f8954c = abstractC1944l.mo7663f(0, 1);
        abstractC1944l.mo7665o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        AbstractC2024b abstractC2024b = this.f8955d;
        if (abstractC2024b != null) {
            abstractC2024b.mo7825a(j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        return C2027d.m9797a(abstractC1910k) != null;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        AbstractC2024b c2025c;
        m9776a();
        if (this.f8955d == null) {
            C2026c m9797a = C2027d.m9797a(abstractC1910k);
            if (m9797a == null) {
                throw new C1834h1("Unsupported or unrecognized wav header.");
            }
            int i = m9797a.f8980a;
            if (i == 17) {
                c2025c = new C2023a(this.f8953b, this.f8954c, m9797a);
            } else if (i == 6) {
                c2025c = new C2025c(this.f8953b, this.f8954c, m9797a, "audio/g711-alaw", -1);
            } else if (i == 7) {
                c2025c = new C2025c(this.f8953b, this.f8954c, m9797a, "audio/g711-mlaw", -1);
            } else {
                int m8130a = C1689k0.m8130a(i, m9797a.f8985f);
                if (m8130a == 0) {
                    int i2 = m9797a.f8980a;
                    StringBuilder sb = new StringBuilder(40);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i2);
                    throw new C1834h1(sb.toString());
                }
                c2025c = new C2025c(this.f8953b, this.f8954c, m9797a, "audio/raw", m8130a);
            }
            this.f8955d = c2025c;
        }
        if (this.f8956e == -1) {
            Pair<Long, Long> m9798b = C2027d.m9798b(abstractC1910k);
            this.f8956e = ((Long) m9798b.first).intValue();
            long longValue = ((Long) m9798b.second).longValue();
            this.f8957f = longValue;
            this.f8955d.mo7826b(this.f8956e, longValue);
        } else if (abstractC1910k.getPosition() == 0) {
            abstractC1910k.mo7651l(this.f8956e);
        }
        C2427f.m11767f(this.f8957f != -1);
        return this.f8955d.mo7827c(abstractC1910k, this.f8957f - abstractC1910k.getPosition()) ? -1 : 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
