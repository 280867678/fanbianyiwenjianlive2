package p063c.p118i.p119a.p120a.p129i2.p140o0;

import android.util.Pair;
import com.arialyy.aria.core.listener.ISchedulers;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1707k0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.o0.b */
/* loaded from: classes.dex */
public final class C2040b implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8958a = C2039a.f8957b;

    /* renamed from: b */
    private AbstractC1962l f8959b;

    /* renamed from: c */
    private AbstractC1867b0 f8960c;

    /* renamed from: d */
    private AbstractC2042b f8961d;

    /* renamed from: e */
    private int f8962e = -1;

    /* renamed from: f */
    private long f8963f = -1;

    /* renamed from: c.i.a.a.i2.o0.b$a */
    /* loaded from: classes.dex */
    private static final class C2041a implements AbstractC2042b {

        /* renamed from: a */
        private static final int[] f8964a = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: b */
        private static final int[] f8965b = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, ISchedulers.IS_SUB_TASK, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: c */
        private final AbstractC1962l f8966c;

        /* renamed from: d */
        private final AbstractC1867b0 f8967d;

        /* renamed from: e */
        private final C2044c f8968e;

        /* renamed from: f */
        private final int f8969f;

        /* renamed from: g */
        private final byte[] f8970g;

        /* renamed from: h */
        private final C2437b0 f8971h;

        /* renamed from: i */
        private final int f8972i;

        /* renamed from: j */
        private final C2521v0 f8973j;

        /* renamed from: k */
        private int f8974k;

        /* renamed from: l */
        private long f8975l;

        /* renamed from: m */
        private int f8976m;

        /* renamed from: n */
        private long f8977n;

        public C2041a(AbstractC1962l abstractC1962l, AbstractC1867b0 abstractC1867b0, C2044c c2044c) {
            this.f8966c = abstractC1962l;
            this.f8967d = abstractC1867b0;
            this.f8968e = c2044c;
            int max = Math.max(1, c2044c.f8988c / 10);
            this.f8972i = max;
            C2437b0 c2437b0 = new C2437b0(c2044c.f8992g);
            c2437b0.m17586v();
            int m17586v = c2437b0.m17586v();
            this.f8969f = m17586v;
            int i = c2044c.f8987b;
            int i2 = (((c2044c.f8990e - (i * 4)) * 8) / (c2044c.f8991f * i)) + 1;
            if (m17586v == i2) {
                int m17383k = C2476p0.m17383k(max, m17586v);
                this.f8970g = new byte[c2044c.f8990e * m17383k];
                this.f8971h = new C2437b0(m17383k * m18941h(m17586v, i));
                int i3 = ((c2044c.f8988c * c2044c.f8990e) * 8) / m17586v;
                this.f8973j = new C2521v0.C2523b().m17007e0("audio/raw").m17036G(i3).m17017Z(i3).m17020W(m18941h(max, i)).m17035H(c2044c.f8987b).m17005f0(c2044c.f8988c).m17018Y(2).m17038E();
                return;
            }
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(m17586v);
            throw new C1852h1(sb.toString());
        }

        /* renamed from: d */
        private void m18945d(byte[] bArr, int i, C2437b0 c2437b0) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f8968e.f8987b; i3++) {
                    m18944e(bArr, i2, i3, c2437b0.m17604d());
                }
            }
            int m18942g = m18942g(this.f8969f * i);
            c2437b0.m17609P(0);
            c2437b0.m17610O(m18942g);
        }

        /* renamed from: e */
        private void m18944e(byte[] bArr, int i, int i2, byte[] bArr2) {
            C2044c c2044c = this.f8968e;
            int i3 = c2044c.f8990e;
            int i4 = c2044c.f8987b;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int i8 = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int min = Math.min(bArr[i5 + 2] & 255, 88);
            int i9 = f8965b[min];
            int i10 = ((i * this.f8969f * i4) + i2) * 2;
            bArr2[i10] = (byte) (i8 & 255);
            bArr2[i10 + 1] = (byte) (i8 >> 8);
            for (int i11 = 0; i11 < i7 * 2; i11++) {
                int i12 = bArr[((i11 / 8) * i4 * 4) + i6 + ((i11 / 2) % 4)] & 255;
                int i13 = i11 % 2 == 0 ? i12 & 15 : i12 >> 4;
                int i14 = ((((i13 & 7) * 2) + 1) * i9) >> 3;
                if ((i13 & 8) != 0) {
                    i14 = -i14;
                }
                i8 = C2476p0.m17371q(i8 + i14, -32768, 32767);
                i10 += i4 * 2;
                bArr2[i10] = (byte) (i8 & 255);
                bArr2[i10 + 1] = (byte) (i8 >> 8);
                int i15 = min + f8964a[i13];
                int[] iArr = f8965b;
                min = C2476p0.m17371q(i15, 0, iArr.length - 1);
                i9 = iArr[min];
            }
        }

        /* renamed from: f */
        private int m18943f(int i) {
            return i / (this.f8968e.f8987b * 2);
        }

        /* renamed from: g */
        private int m18942g(int i) {
            return m18941h(i, this.f8968e.f8987b);
        }

        /* renamed from: h */
        private static int m18941h(int i, int i2) {
            return i * 2 * i2;
        }

        /* renamed from: i */
        private void m18940i(int i) {
            long m17438I0 = this.f8975l + C2476p0.m17438I0(this.f8977n, 1000000L, this.f8968e.f8988c);
            int m18942g = m18942g(i);
            this.f8967d.mo11875d(m17438I0, 1, m18942g, this.f8976m - m18942g, null);
            this.f8977n += i;
            this.f8976m -= m18942g;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2040b.AbstractC2042b
        /* renamed from: a */
        public void mo18939a(long j) {
            this.f8974k = 0;
            this.f8975l = j;
            this.f8976m = 0;
            this.f8977n = 0L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2040b.AbstractC2042b
        /* renamed from: b */
        public void mo18938b(int i, long j) {
            this.f8966c.mo11902i(new C2047e(this.f8968e, this.f8969f, i, j));
            this.f8967d.mo11880e(this.f8973j);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0036 -> B:3:0x001c). Please submit an issue!!! */
        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2040b.AbstractC2042b
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo18937c(AbstractC1928k abstractC1928k, long j) {
            boolean z;
            int i;
            int m18943f;
            int i2;
            int m17383k = C2476p0.m17383k(this.f8972i - m18943f(this.f8976m), this.f8969f) * this.f8968e.f8990e;
            if (j != 0) {
                z = false;
                while (!z) {
                    if (this.f8974k >= m17383k) {
                        break;
                    }
                    int read = abstractC1928k.read(this.f8970g, this.f8974k, (int) Math.min(m17383k - i2, j));
                    if (read != -1) {
                        this.f8974k += read;
                    }
                }
                i = this.f8974k / this.f8968e.f8990e;
                if (i > 0) {
                    m18945d(this.f8970g, i, this.f8971h);
                    this.f8974k -= i * this.f8968e.f8990e;
                    int m17602f = this.f8971h.m17602f();
                    this.f8967d.mo11881c(this.f8971h, m17602f);
                    int i3 = this.f8976m + m17602f;
                    this.f8976m = i3;
                    int m18943f2 = m18943f(i3);
                    int i4 = this.f8972i;
                    if (m18943f2 >= i4) {
                        m18940i(i4);
                    }
                }
                if (z && (m18943f = m18943f(this.f8976m)) > 0) {
                    m18940i(m18943f);
                }
                return z;
            }
            z = true;
            while (!z) {
            }
            i = this.f8974k / this.f8968e.f8990e;
            if (i > 0) {
            }
            if (z) {
                m18940i(m18943f);
            }
            return z;
        }
    }

    /* renamed from: c.i.a.a.i2.o0.b$b */
    /* loaded from: classes.dex */
    private interface AbstractC2042b {
        /* renamed from: a */
        void mo18939a(long j);

        /* renamed from: b */
        void mo18938b(int i, long j);

        /* renamed from: c */
        boolean mo18937c(AbstractC1928k abstractC1928k, long j);
    }

    /* renamed from: c.i.a.a.i2.o0.b$c */
    /* loaded from: classes.dex */
    private static final class C2043c implements AbstractC2042b {

        /* renamed from: a */
        private final AbstractC1962l f8978a;

        /* renamed from: b */
        private final AbstractC1867b0 f8979b;

        /* renamed from: c */
        private final C2044c f8980c;

        /* renamed from: d */
        private final C2521v0 f8981d;

        /* renamed from: e */
        private final int f8982e;

        /* renamed from: f */
        private long f8983f;

        /* renamed from: g */
        private int f8984g;

        /* renamed from: h */
        private long f8985h;

        public C2043c(AbstractC1962l abstractC1962l, AbstractC1867b0 abstractC1867b0, C2044c c2044c, String str, int i) {
            this.f8978a = abstractC1962l;
            this.f8979b = abstractC1867b0;
            this.f8980c = c2044c;
            int i2 = (c2044c.f8987b * c2044c.f8991f) / 8;
            if (c2044c.f8990e == i2) {
                int i3 = c2044c.f8988c;
                int i4 = i3 * i2 * 8;
                int max = Math.max(i2, (i3 * i2) / 10);
                this.f8982e = max;
                this.f8981d = new C2521v0.C2523b().m17007e0(str).m17036G(i4).m17017Z(i4).m17020W(max).m17035H(c2044c.f8987b).m17005f0(c2044c.f8988c).m17018Y(i).m17038E();
                return;
            }
            int i5 = c2044c.f8990e;
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(i5);
            throw new C1852h1(sb.toString());
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2040b.AbstractC2042b
        /* renamed from: a */
        public void mo18939a(long j) {
            this.f8983f = j;
            this.f8984g = 0;
            this.f8985h = 0L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2040b.AbstractC2042b
        /* renamed from: b */
        public void mo18938b(int i, long j) {
            this.f8978a.mo11902i(new C2047e(this.f8980c, 1, i, j));
            this.f8979b.mo11880e(this.f8981d);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p140o0.C2040b.AbstractC2042b
        /* renamed from: c */
        public boolean mo18937c(AbstractC1928k abstractC1928k, long j) {
            int i;
            C2044c c2044c;
            int i2;
            int i3;
            long j2 = j;
            while (true) {
                i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i <= 0 || (i2 = this.f8984g) >= (i3 = this.f8982e)) {
                    break;
                }
                int mo11882b = this.f8979b.mo11882b(abstractC1928k, (int) Math.min(i3 - i2, j2), true);
                if (mo11882b == -1) {
                    j2 = 0;
                } else {
                    this.f8984g += mo11882b;
                    j2 -= mo11882b;
                }
            }
            int i4 = this.f8980c.f8990e;
            int i5 = this.f8984g / i4;
            if (i5 > 0) {
                int i6 = i5 * i4;
                int i7 = this.f8984g - i6;
                this.f8979b.mo11875d(this.f8983f + C2476p0.m17438I0(this.f8985h, 1000000L, c2044c.f8988c), 1, i6, i7, null);
                this.f8985h += i5;
                this.f8984g = i7;
            }
            return i <= 0;
        }
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    /* renamed from: a */
    private void m18947a() {
        C2445f.m17557h(this.f8960c);
        C2476p0.m17387i(this.f8959b);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC1917j[] m18946d() {
        return new AbstractC1917j[]{new C2040b()};
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8959b = abstractC1962l;
        this.f8960c = abstractC1962l.mo11906f(0, 1);
        abstractC1962l.mo11894o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        AbstractC2042b abstractC2042b = this.f8961d;
        if (abstractC2042b != null) {
            abstractC2042b.mo18939a(j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        return C2045d.m18936a(abstractC1928k) != null;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        AbstractC2042b c2043c;
        m18947a();
        if (this.f8961d == null) {
            C2044c m18936a = C2045d.m18936a(abstractC1928k);
            if (m18936a == null) {
                throw new C1852h1("Unsupported or unrecognized wav header.");
            }
            int i = m18936a.f8986a;
            if (i == 17) {
                c2043c = new C2041a(this.f8959b, this.f8960c, m18936a);
            } else if (i == 6) {
                c2043c = new C2043c(this.f8959b, this.f8960c, m18936a, "audio/g711-alaw", -1);
            } else if (i == 7) {
                c2043c = new C2043c(this.f8959b, this.f8960c, m18936a, "audio/g711-mlaw", -1);
            } else {
                int m20104a = C1707k0.m20104a(i, m18936a.f8991f);
                if (m20104a == 0) {
                    int i2 = m18936a.f8986a;
                    StringBuilder sb = new StringBuilder(40);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i2);
                    throw new C1852h1(sb.toString());
                }
                c2043c = new C2043c(this.f8959b, this.f8960c, m18936a, "audio/raw", m20104a);
            }
            this.f8961d = c2043c;
        }
        if (this.f8962e == -1) {
            Pair<Long, Long> m18935b = C2045d.m18935b(abstractC1928k);
            this.f8962e = ((Long) m18935b.first).intValue();
            long longValue = ((Long) m18935b.second).longValue();
            this.f8963f = longValue;
            this.f8961d.mo18938b(this.f8962e, longValue);
        } else if (abstractC1928k.getPosition() == 0) {
            abstractC1928k.mo18891l(this.f8962e);
        }
        C2445f.m17559f(this.f8963f != -1);
        return this.f8961d.mo18937c(abstractC1928k, this.f8963f - abstractC1928k.getPosition()) ? -1 : 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
