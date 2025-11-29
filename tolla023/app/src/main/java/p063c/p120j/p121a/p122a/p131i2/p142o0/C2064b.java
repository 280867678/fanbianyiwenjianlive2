package p063c.p120j.p121a.p122a.p131i2.p142o0;

import android.util.Pair;
import com.arialyy.aria.core.listener.ISchedulers;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1731k0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.o0.b */
/* loaded from: classes.dex */
public final class C2064b implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8986a = C2063a.f8985b;

    /* renamed from: b */
    private AbstractC1986l f8987b;

    /* renamed from: c */
    private AbstractC1891b0 f8988c;

    /* renamed from: d */
    private AbstractC2066b f8989d;

    /* renamed from: e */
    private int f8990e = -1;

    /* renamed from: f */
    private long f8991f = -1;

    /* renamed from: c.j.a.a.i2.o0.b$a */
    /* loaded from: classes.dex */
    private static final class C2065a implements AbstractC2066b {

        /* renamed from: a */
        private static final int[] f8992a = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: b */
        private static final int[] f8993b = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, ISchedulers.IS_SUB_TASK, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: c */
        private final AbstractC1986l f8994c;

        /* renamed from: d */
        private final AbstractC1891b0 f8995d;

        /* renamed from: e */
        private final C2068c f8996e;

        /* renamed from: f */
        private final int f8997f;

        /* renamed from: g */
        private final byte[] f8998g;

        /* renamed from: h */
        private final C2461b0 f8999h;

        /* renamed from: i */
        private final int f9000i;

        /* renamed from: j */
        private final C2545v0 f9001j;

        /* renamed from: k */
        private int f9002k;

        /* renamed from: l */
        private long f9003l;

        /* renamed from: m */
        private int f9004m;

        /* renamed from: n */
        private long f9005n;

        public C2065a(AbstractC1986l abstractC1986l, AbstractC1891b0 abstractC1891b0, C2068c c2068c) {
            this.f8994c = abstractC1986l;
            this.f8995d = abstractC1891b0;
            this.f8996e = c2068c;
            int max = Math.max(1, c2068c.f9016c / 10);
            this.f9000i = max;
            C2461b0 c2461b0 = new C2461b0(c2068c.f9020g);
            c2461b0.m18593v();
            int m18593v = c2461b0.m18593v();
            this.f8997f = m18593v;
            int i = c2068c.f9015b;
            int i2 = (((c2068c.f9018e - (i * 4)) * 8) / (c2068c.f9019f * i)) + 1;
            if (m18593v == i2) {
                int m18390k = C2500p0.m18390k(max, m18593v);
                this.f8998g = new byte[c2068c.f9018e * m18390k];
                this.f8999h = new C2461b0(m18390k * m19948h(m18593v, i));
                int i3 = ((c2068c.f9016c * c2068c.f9018e) * 8) / m18593v;
                this.f9001j = new C2545v0.C2547b().m18014e0("audio/raw").m18043G(i3).m18024Z(i3).m18027W(m19948h(max, i)).m18042H(c2068c.f9015b).m18012f0(c2068c.f9016c).m18025Y(2).m18045E();
                return;
            }
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(m18593v);
            throw new C1876h1(sb.toString());
        }

        /* renamed from: d */
        private void m19952d(byte[] bArr, int i, C2461b0 c2461b0) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f8996e.f9015b; i3++) {
                    m19951e(bArr, i2, i3, c2461b0.m18611d());
                }
            }
            int m19949g = m19949g(this.f8997f * i);
            c2461b0.m18616P(0);
            c2461b0.m18617O(m19949g);
        }

        /* renamed from: e */
        private void m19951e(byte[] bArr, int i, int i2, byte[] bArr2) {
            C2068c c2068c = this.f8996e;
            int i3 = c2068c.f9018e;
            int i4 = c2068c.f9015b;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int i8 = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int min = Math.min(bArr[i5 + 2] & 255, 88);
            int i9 = f8993b[min];
            int i10 = ((i * this.f8997f * i4) + i2) * 2;
            bArr2[i10] = (byte) (i8 & 255);
            bArr2[i10 + 1] = (byte) (i8 >> 8);
            for (int i11 = 0; i11 < i7 * 2; i11++) {
                int i12 = bArr[((i11 / 8) * i4 * 4) + i6 + ((i11 / 2) % 4)] & 255;
                int i13 = i11 % 2 == 0 ? i12 & 15 : i12 >> 4;
                int i14 = ((((i13 & 7) * 2) + 1) * i9) >> 3;
                if ((i13 & 8) != 0) {
                    i14 = -i14;
                }
                i8 = C2500p0.m18378q(i8 + i14, -32768, 32767);
                i10 += i4 * 2;
                bArr2[i10] = (byte) (i8 & 255);
                bArr2[i10 + 1] = (byte) (i8 >> 8);
                int i15 = min + f8992a[i13];
                int[] iArr = f8993b;
                min = C2500p0.m18378q(i15, 0, iArr.length - 1);
                i9 = iArr[min];
            }
        }

        /* renamed from: f */
        private int m19950f(int i) {
            return i / (this.f8996e.f9015b * 2);
        }

        /* renamed from: g */
        private int m19949g(int i) {
            return m19948h(i, this.f8996e.f9015b);
        }

        /* renamed from: h */
        private static int m19948h(int i, int i2) {
            return i * 2 * i2;
        }

        /* renamed from: i */
        private void m19947i(int i) {
            long m18445I0 = this.f9003l + C2500p0.m18445I0(this.f9005n, 1000000L, this.f8996e.f9016c);
            int m19949g = m19949g(i);
            this.f8995d.mo12785d(m18445I0, 1, m19949g, this.f9004m - m19949g, null);
            this.f9005n += i;
            this.f9004m -= m19949g;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p142o0.C2064b.AbstractC2066b
        /* renamed from: a */
        public void mo19946a(long j) {
            this.f9002k = 0;
            this.f9003l = j;
            this.f9004m = 0;
            this.f9005n = 0L;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p142o0.C2064b.AbstractC2066b
        /* renamed from: b */
        public void mo19945b(int i, long j) {
            this.f8994c.mo12812i(new C2071e(this.f8996e, this.f8997f, i, j));
            this.f8995d.mo12790e(this.f9001j);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0036 -> B:3:0x001c). Please submit an issue!!! */
        @Override // p063c.p120j.p121a.p122a.p131i2.p142o0.C2064b.AbstractC2066b
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo19944c(AbstractC1952k abstractC1952k, long j) {
            boolean z;
            int i;
            int m19950f;
            int i2;
            int m18390k = C2500p0.m18390k(this.f9000i - m19950f(this.f9004m), this.f8997f) * this.f8996e.f9018e;
            if (j != 0) {
                z = false;
                while (!z) {
                    if (this.f9002k >= m18390k) {
                        break;
                    }
                    int read = abstractC1952k.read(this.f8998g, this.f9002k, (int) Math.min(m18390k - i2, j));
                    if (read != -1) {
                        this.f9002k += read;
                    }
                }
                i = this.f9002k / this.f8996e.f9018e;
                if (i > 0) {
                    m19952d(this.f8998g, i, this.f8999h);
                    this.f9002k -= i * this.f8996e.f9018e;
                    int m18609f = this.f8999h.m18609f();
                    this.f8995d.mo12791c(this.f8999h, m18609f);
                    int i3 = this.f9004m + m18609f;
                    this.f9004m = i3;
                    int m19950f2 = m19950f(i3);
                    int i4 = this.f9000i;
                    if (m19950f2 >= i4) {
                        m19947i(i4);
                    }
                }
                if (z && (m19950f = m19950f(this.f9004m)) > 0) {
                    m19947i(m19950f);
                }
                return z;
            }
            z = true;
            while (!z) {
            }
            i = this.f9002k / this.f8996e.f9018e;
            if (i > 0) {
            }
            if (z) {
                m19947i(m19950f);
            }
            return z;
        }
    }

    /* renamed from: c.j.a.a.i2.o0.b$b */
    /* loaded from: classes.dex */
    private interface AbstractC2066b {
        /* renamed from: a */
        void mo19946a(long j);

        /* renamed from: b */
        void mo19945b(int i, long j);

        /* renamed from: c */
        boolean mo19944c(AbstractC1952k abstractC1952k, long j);
    }

    /* renamed from: c.j.a.a.i2.o0.b$c */
    /* loaded from: classes.dex */
    private static final class C2067c implements AbstractC2066b {

        /* renamed from: a */
        private final AbstractC1986l f9006a;

        /* renamed from: b */
        private final AbstractC1891b0 f9007b;

        /* renamed from: c */
        private final C2068c f9008c;

        /* renamed from: d */
        private final C2545v0 f9009d;

        /* renamed from: e */
        private final int f9010e;

        /* renamed from: f */
        private long f9011f;

        /* renamed from: g */
        private int f9012g;

        /* renamed from: h */
        private long f9013h;

        public C2067c(AbstractC1986l abstractC1986l, AbstractC1891b0 abstractC1891b0, C2068c c2068c, String str, int i) {
            this.f9006a = abstractC1986l;
            this.f9007b = abstractC1891b0;
            this.f9008c = c2068c;
            int i2 = (c2068c.f9015b * c2068c.f9019f) / 8;
            if (c2068c.f9018e == i2) {
                int i3 = c2068c.f9016c;
                int i4 = i3 * i2 * 8;
                int max = Math.max(i2, (i3 * i2) / 10);
                this.f9010e = max;
                this.f9009d = new C2545v0.C2547b().m18014e0(str).m18043G(i4).m18024Z(i4).m18027W(max).m18042H(c2068c.f9015b).m18012f0(c2068c.f9016c).m18025Y(i).m18045E();
                return;
            }
            int i5 = c2068c.f9018e;
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(i5);
            throw new C1876h1(sb.toString());
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p142o0.C2064b.AbstractC2066b
        /* renamed from: a */
        public void mo19946a(long j) {
            this.f9011f = j;
            this.f9012g = 0;
            this.f9013h = 0L;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p142o0.C2064b.AbstractC2066b
        /* renamed from: b */
        public void mo19945b(int i, long j) {
            this.f9006a.mo12812i(new C2071e(this.f9008c, 1, i, j));
            this.f9007b.mo12790e(this.f9009d);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p142o0.C2064b.AbstractC2066b
        /* renamed from: c */
        public boolean mo19944c(AbstractC1952k abstractC1952k, long j) {
            int i;
            C2068c c2068c;
            int i2;
            int i3;
            long j2 = j;
            while (true) {
                i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i <= 0 || (i2 = this.f9012g) >= (i3 = this.f9010e)) {
                    break;
                }
                int mo12792b = this.f9007b.mo12792b(abstractC1952k, (int) Math.min(i3 - i2, j2), true);
                if (mo12792b == -1) {
                    j2 = 0;
                } else {
                    this.f9012g += mo12792b;
                    j2 -= mo12792b;
                }
            }
            int i4 = this.f9008c.f9018e;
            int i5 = this.f9012g / i4;
            if (i5 > 0) {
                int i6 = i5 * i4;
                int i7 = this.f9012g - i6;
                this.f9007b.mo12785d(this.f9011f + C2500p0.m18445I0(this.f9013h, 1000000L, c2068c.f9016c), 1, i6, i7, null);
                this.f9013h += i5;
                this.f9012g = i7;
            }
            return i <= 0;
        }
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    /* renamed from: a */
    private void m19954a() {
        C2469f.m18564h(this.f8988c);
        C2500p0.m18394i(this.f8987b);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC1941j[] m19953d() {
        return new AbstractC1941j[]{new C2064b()};
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8987b = abstractC1986l;
        this.f8988c = abstractC1986l.mo12816f(0, 1);
        abstractC1986l.mo12804o();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        AbstractC2066b abstractC2066b = this.f8989d;
        if (abstractC2066b != null) {
            abstractC2066b.mo19946a(j2);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        return C2069d.m19943a(abstractC1952k) != null;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        AbstractC2066b c2067c;
        m19954a();
        if (this.f8989d == null) {
            C2068c m19943a = C2069d.m19943a(abstractC1952k);
            if (m19943a == null) {
                throw new C1876h1("Unsupported or unrecognized wav header.");
            }
            int i = m19943a.f9014a;
            if (i == 17) {
                c2067c = new C2065a(this.f8987b, this.f8988c, m19943a);
            } else if (i == 6) {
                c2067c = new C2067c(this.f8987b, this.f8988c, m19943a, "audio/g711-alaw", -1);
            } else if (i == 7) {
                c2067c = new C2067c(this.f8987b, this.f8988c, m19943a, "audio/g711-mlaw", -1);
            } else {
                int m21111a = C1731k0.m21111a(i, m19943a.f9019f);
                if (m21111a == 0) {
                    int i2 = m19943a.f9014a;
                    StringBuilder sb = new StringBuilder(40);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i2);
                    throw new C1876h1(sb.toString());
                }
                c2067c = new C2067c(this.f8987b, this.f8988c, m19943a, "audio/raw", m21111a);
            }
            this.f8989d = c2067c;
        }
        if (this.f8990e == -1) {
            Pair<Long, Long> m19942b = C2069d.m19942b(abstractC1952k);
            this.f8990e = ((Long) m19942b.first).intValue();
            long longValue = ((Long) m19942b.second).longValue();
            this.f8991f = longValue;
            this.f8989d.mo19945b(this.f8990e, longValue);
        } else if (abstractC1952k.getPosition() == 0) {
            abstractC1952k.mo19898l(this.f8990e);
        }
        C2469f.m18566f(this.f8991f != -1);
        return this.f8989d.mo19944c(abstractC1952k, this.f8991f - abstractC1952k.getPosition()) ? -1 : 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
