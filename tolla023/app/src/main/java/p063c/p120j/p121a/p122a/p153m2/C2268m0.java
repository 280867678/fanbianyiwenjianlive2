package p063c.p120j.p121a.p122a.p153m2;

import android.os.Looper;
import android.util.Log;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1865v;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.C1883a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.j.a.a.m2.m0 */
/* loaded from: classes.dex */
public class C2268m0 implements AbstractC1891b0 {

    /* renamed from: A */
    private boolean f9580A;

    /* renamed from: B */
    private C2545v0 f9581B;

    /* renamed from: C */
    private C2545v0 f9582C;

    /* renamed from: D */
    private C2545v0 f9583D;

    /* renamed from: E */
    private int f9584E;

    /* renamed from: F */
    private boolean f9585F;

    /* renamed from: G */
    private boolean f9586G;

    /* renamed from: H */
    private long f9587H;

    /* renamed from: I */
    private boolean f9588I;

    /* renamed from: a */
    private final C2265l0 f9589a;

    /* renamed from: c */
    private final AbstractC1871y f9591c;

    /* renamed from: d */
    private final AbstractC1867w.C1868a f9592d;

    /* renamed from: e */
    private final Looper f9593e;

    /* renamed from: f */
    private AbstractC2270b f9594f;

    /* renamed from: g */
    private C2545v0 f9595g;

    /* renamed from: h */
    private AbstractC1865v f9596h;

    /* renamed from: q */
    private int f9605q;

    /* renamed from: r */
    private int f9606r;

    /* renamed from: s */
    private int f9607s;

    /* renamed from: t */
    private int f9608t;

    /* renamed from: x */
    private boolean f9612x;

    /* renamed from: b */
    private final C2269a f9590b = new C2269a();

    /* renamed from: i */
    private int f9597i = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: j */
    private int[] f9598j = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: k */
    private long[] f9599k = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: n */
    private long[] f9602n = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: m */
    private int[] f9601m = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: l */
    private int[] f9600l = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: o */
    private AbstractC1891b0.C1892a[] f9603o = new AbstractC1891b0.C1892a[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: p */
    private C2545v0[] f9604p = new C2545v0[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: u */
    private long f9609u = Long.MIN_VALUE;

    /* renamed from: v */
    private long f9610v = Long.MIN_VALUE;

    /* renamed from: w */
    private long f9611w = Long.MIN_VALUE;

    /* renamed from: z */
    private boolean f9614z = true;

    /* renamed from: y */
    private boolean f9613y = true;

    /* renamed from: c.j.a.a.m2.m0$a */
    /* loaded from: classes.dex */
    public static final class C2269a {

        /* renamed from: a */
        public int f9615a;

        /* renamed from: b */
        public long f9616b;

        /* renamed from: c */
        public AbstractC1891b0.C1892a f9617c;

        C2269a() {
        }
    }

    /* renamed from: c.j.a.a.m2.m0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2270b {
        /* renamed from: a */
        void mo12822a(C2545v0 c2545v0);
    }

    public C2268m0(AbstractC4584f abstractC4584f, Looper looper, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a) {
        this.f9593e = looper;
        this.f9591c = abstractC1871y;
        this.f9592d = c1868a;
        this.f9589a = new C2265l0(abstractC4584f);
    }

    /* renamed from: A */
    private long m19352A(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int m19350C = m19350C(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f9602n[m19350C]);
            if ((this.f9601m[m19350C] & 1) != 0) {
                break;
            }
            m19350C--;
            if (m19350C == -1) {
                m19350C = this.f9597i - 1;
            }
        }
        return j;
    }

    /* renamed from: C */
    private int m19350C(int i) {
        int i2 = this.f9607s + i;
        int i3 = this.f9597i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* renamed from: G */
    private boolean m19346G() {
        return this.f9608t != this.f9605q;
    }

    /* renamed from: K */
    private boolean m19342K(int i) {
        AbstractC1865v abstractC1865v = this.f9596h;
        return abstractC1865v == null || abstractC1865v.getState() == 4 || ((this.f9601m[i] & 1073741824) == 0 && this.f9596h.mo20648d());
    }

    /* renamed from: M */
    private void m19340M(C2545v0 c2545v0, C2550w0 c2550w0) {
        C2545v0 c2545v02 = this.f9595g;
        boolean z = c2545v02 == null;
        C1860t c1860t = z ? null : c2545v02.f10699o;
        this.f9595g = c2545v0;
        C1860t c1860t2 = c2545v0.f10699o;
        AbstractC1871y abstractC1871y = this.f9591c;
        c2550w0.f10750b = abstractC1871y != null ? c2545v0.m18057C(abstractC1871y.mo20621b(c2545v0)) : c2545v0;
        c2550w0.f10749a = this.f9596h;
        if (this.f9591c == null) {
            return;
        }
        if (!z && C2500p0.m18408b(c1860t, c1860t2)) {
            return;
        }
        AbstractC1865v abstractC1865v = this.f9596h;
        AbstractC1865v mo20622a = this.f9591c.mo20622a((Looper) C2469f.m18567e(this.f9593e), this.f9592d, c2545v0);
        this.f9596h = mo20622a;
        c2550w0.f10749a = mo20622a;
        if (abstractC1865v == null) {
            return;
        }
        abstractC1865v.mo20650b(this.f9592d);
    }

    /* renamed from: N */
    private synchronized int m19339N(C2550w0 c2550w0, C1790f c1790f, boolean z, boolean z2, C2269a c2269a) {
        c1790f.f7758d = false;
        if (!m19346G()) {
            if (!z2 && !this.f9612x) {
                C2545v0 c2545v0 = this.f9582C;
                if (c2545v0 == null || (!z && c2545v0 == this.f9595g)) {
                    return -3;
                }
                m19340M((C2545v0) C2469f.m18567e(c2545v0), c2550w0);
                return -5;
            }
            c1790f.m20848m(4);
            return -4;
        }
        int m19350C = m19350C(this.f9608t);
        if (!z && this.f9604p[m19350C] == this.f9595g) {
            if (!m19342K(m19350C)) {
                c1790f.f7758d = true;
                return -3;
            }
            c1790f.m20848m(this.f9601m[m19350C]);
            long j = this.f9602n[m19350C];
            c1790f.f7759e = j;
            if (j < this.f9609u) {
                c1790f.m20855e(Integer.MIN_VALUE);
            }
            c2269a.f9615a = this.f9600l[m19350C];
            c2269a.f9616b = this.f9599k[m19350C];
            c2269a.f9617c = this.f9603o[m19350C];
            return -4;
        }
        m19340M(this.f9604p[m19350C], c2550w0);
        return -5;
    }

    /* renamed from: S */
    private void m19334S() {
        AbstractC1865v abstractC1865v = this.f9596h;
        if (abstractC1865v != null) {
            abstractC1865v.mo20650b(this.f9592d);
            this.f9596h = null;
            this.f9595g = null;
        }
    }

    /* renamed from: V */
    private synchronized void m19331V() {
        this.f9608t = 0;
        this.f9589a.m19363n();
    }

    /* renamed from: a0 */
    private synchronized boolean m19326a0(C2545v0 c2545v0) {
        this.f9614z = false;
        if (C2500p0.m18408b(c2545v0, this.f9582C)) {
            return false;
        }
        if (C2500p0.m18408b(c2545v0, this.f9583D)) {
            c2545v0 = this.f9583D;
        }
        this.f9582C = c2545v0;
        C2545v0 c2545v02 = this.f9582C;
        this.f9585F = C2512x.m18294a(c2545v02.f10696l, c2545v02.f10693i);
        this.f9586G = false;
        return true;
    }

    /* renamed from: g */
    private synchronized boolean m19321g(long j) {
        boolean z = true;
        if (this.f9605q == 0) {
            if (j <= this.f9610v) {
                z = false;
            }
            return z;
        } else if (m19303z() >= j) {
            return false;
        } else {
            m19309s(this.f9606r + m19319i(j));
            return true;
        }
    }

    /* renamed from: h */
    private synchronized void m19320h(long j, int i, long j2, int i2, AbstractC1891b0.C1892a c1892a) {
        int i3 = this.f9605q;
        if (i3 > 0) {
            int m19350C = m19350C(i3 - 1);
            C2469f.m18571a(this.f9599k[m19350C] + ((long) this.f9600l[m19350C]) <= j2);
        }
        this.f9612x = (536870912 & i) != 0;
        this.f9611w = Math.max(this.f9611w, j);
        int m19350C2 = m19350C(this.f9605q);
        this.f9602n[m19350C2] = j;
        long[] jArr = this.f9599k;
        jArr[m19350C2] = j2;
        this.f9600l[m19350C2] = i2;
        this.f9601m[m19350C2] = i;
        this.f9603o[m19350C2] = c1892a;
        C2545v0[] c2545v0Arr = this.f9604p;
        C2545v0 c2545v0 = this.f9582C;
        c2545v0Arr[m19350C2] = c2545v0;
        this.f9598j[m19350C2] = this.f9584E;
        this.f9583D = c2545v0;
        int i4 = this.f9605q + 1;
        this.f9605q = i4;
        int i5 = this.f9597i;
        if (i4 == i5) {
            int i6 = i5 + IjkMediaCodecInfo.RANK_MAX;
            int[] iArr = new int[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            AbstractC1891b0.C1892a[] c1892aArr = new AbstractC1891b0.C1892a[i6];
            C2545v0[] c2545v0Arr2 = new C2545v0[i6];
            int i7 = this.f9607s;
            int i8 = i5 - i7;
            System.arraycopy(jArr, i7, jArr2, 0, i8);
            System.arraycopy(this.f9602n, this.f9607s, jArr3, 0, i8);
            System.arraycopy(this.f9601m, this.f9607s, iArr2, 0, i8);
            System.arraycopy(this.f9600l, this.f9607s, iArr3, 0, i8);
            System.arraycopy(this.f9603o, this.f9607s, c1892aArr, 0, i8);
            System.arraycopy(this.f9604p, this.f9607s, c2545v0Arr2, 0, i8);
            System.arraycopy(this.f9598j, this.f9607s, iArr, 0, i8);
            int i9 = this.f9607s;
            System.arraycopy(this.f9599k, 0, jArr2, i8, i9);
            System.arraycopy(this.f9602n, 0, jArr3, i8, i9);
            System.arraycopy(this.f9601m, 0, iArr2, i8, i9);
            System.arraycopy(this.f9600l, 0, iArr3, i8, i9);
            System.arraycopy(this.f9603o, 0, c1892aArr, i8, i9);
            System.arraycopy(this.f9604p, 0, c2545v0Arr2, i8, i9);
            System.arraycopy(this.f9598j, 0, iArr, i8, i9);
            this.f9599k = jArr2;
            this.f9602n = jArr3;
            this.f9601m = iArr2;
            this.f9600l = iArr3;
            this.f9603o = c1892aArr;
            this.f9604p = c2545v0Arr2;
            this.f9598j = iArr;
            this.f9607s = 0;
            this.f9597i = i6;
        }
    }

    /* renamed from: i */
    private int m19319i(long j) {
        int i = this.f9605q;
        int m19350C = m19350C(i - 1);
        while (i > this.f9608t && this.f9602n[m19350C] >= j) {
            i--;
            m19350C--;
            if (m19350C == -1) {
                m19350C = this.f9597i - 1;
            }
        }
        return i;
    }

    /* renamed from: j */
    public static C2268m0 m19318j(AbstractC4584f abstractC4584f, Looper looper, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a) {
        return new C2268m0(abstractC4584f, (Looper) C2469f.m18567e(looper), (AbstractC1871y) C2469f.m18567e(abstractC1871y), (AbstractC1867w.C1868a) C2469f.m18567e(c1868a));
    }

    /* renamed from: k */
    public static C2268m0 m19317k(AbstractC4584f abstractC4584f) {
        return new C2268m0(abstractC4584f, null, null, null);
    }

    /* renamed from: l */
    private synchronized long m19316l(long j, boolean z, boolean z2) {
        int i;
        int i2 = this.f9605q;
        if (i2 != 0) {
            long[] jArr = this.f9602n;
            int i3 = this.f9607s;
            if (j >= jArr[i3]) {
                if (z2 && (i = this.f9608t) != i2) {
                    i2 = i + 1;
                }
                int m19307u = m19307u(i3, i2, j, z);
                if (m19307u != -1) {
                    return m19313o(m19307u);
                }
                return -1L;
            }
        }
        return -1L;
    }

    /* renamed from: m */
    private synchronized long m19315m() {
        int i = this.f9605q;
        if (i == 0) {
            return -1L;
        }
        return m19313o(i);
    }

    /* renamed from: o */
    private long m19313o(int i) {
        int i2;
        this.f9610v = Math.max(this.f9610v, m19352A(i));
        int i3 = this.f9605q - i;
        this.f9605q = i3;
        this.f9606r += i;
        int i4 = this.f9607s + i;
        this.f9607s = i4;
        int i5 = this.f9597i;
        if (i4 >= i5) {
            this.f9607s = i4 - i5;
        }
        int i6 = this.f9608t - i;
        this.f9608t = i6;
        if (i6 < 0) {
            this.f9608t = 0;
        }
        if (i3 == 0) {
            int i7 = this.f9607s;
            if (i7 != 0) {
                i5 = i7;
            }
            return this.f9599k[i5 - 1] + this.f9600l[i2];
        }
        return this.f9599k[this.f9607s];
    }

    /* renamed from: s */
    private long m19309s(int i) {
        int m19347F = m19347F() - i;
        boolean z = false;
        C2469f.m18571a(m19347F >= 0 && m19347F <= this.f9605q - this.f9608t);
        int i2 = this.f9605q - m19347F;
        this.f9605q = i2;
        this.f9611w = Math.max(this.f9610v, m19352A(i2));
        if (m19347F == 0 && this.f9612x) {
            z = true;
        }
        this.f9612x = z;
        int i3 = this.f9605q;
        if (i3 != 0) {
            int m19350C = m19350C(i3 - 1);
            return this.f9599k[m19350C] + this.f9600l[m19350C];
        }
        return 0L;
    }

    /* renamed from: u */
    private int m19307u(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long[] jArr = this.f9602n;
            if (jArr[i] > j) {
                return i3;
            }
            if (!z || (this.f9601m[i] & 1) != 0) {
                if (jArr[i] == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.f9597i) {
                i = 0;
            }
        }
        return i3;
    }

    /* renamed from: B */
    public final int m19351B() {
        return this.f9606r + this.f9608t;
    }

    /* renamed from: D */
    public final synchronized int m19349D(long j, boolean z) {
        int m19350C = m19350C(this.f9608t);
        if (m19346G() && j >= this.f9602n[m19350C]) {
            if (j > this.f9611w && z) {
                return this.f9605q - this.f9608t;
            }
            int m19307u = m19307u(m19350C, this.f9605q - this.f9608t, j, true);
            if (m19307u != -1) {
                return m19307u;
            }
            return 0;
        }
        return 0;
    }

    /* renamed from: E */
    public final synchronized C2545v0 m19348E() {
        return this.f9614z ? null : this.f9582C;
    }

    /* renamed from: F */
    public final int m19347F() {
        return this.f9606r + this.f9605q;
    }

    /* renamed from: H */
    public final void m19345H() {
        this.f9580A = true;
    }

    /* renamed from: I */
    public final synchronized boolean m19344I() {
        return this.f9612x;
    }

    /* renamed from: J */
    public synchronized boolean m19343J(boolean z) {
        C2545v0 c2545v0;
        boolean z2 = true;
        if (m19346G()) {
            int m19350C = m19350C(this.f9608t);
            if (this.f9604p[m19350C] == this.f9595g) {
                return m19342K(m19350C);
            }
            return true;
        }
        if (!z && !this.f9612x && ((c2545v0 = this.f9582C) == null || c2545v0 == this.f9595g)) {
            z2 = false;
        }
        return z2;
    }

    /* renamed from: L */
    public void m19341L() {
        AbstractC1865v abstractC1865v = this.f9596h;
        if (abstractC1865v == null || abstractC1865v.getState() != 1) {
            return;
        }
        throw ((AbstractC1865v.C1866a) C2469f.m18567e(this.f9596h.mo20645g()));
    }

    /* renamed from: O */
    public final synchronized int m19338O() {
        return m19346G() ? this.f9598j[m19350C(this.f9608t)] : this.f9584E;
    }

    /* renamed from: P */
    public void m19337P() {
        m19311q();
        m19334S();
    }

    /* renamed from: Q */
    public int m19336Q(C2550w0 c2550w0, C1790f c1790f, boolean z, boolean z2) {
        int m19339N = m19339N(c2550w0, c1790f, z, z2, this.f9590b);
        if (m19339N == -4 && !c1790f.m20850k() && !c1790f.m20835r()) {
            this.f9589a.m19365l(c1790f, this.f9590b);
            this.f9608t++;
        }
        return m19339N;
    }

    /* renamed from: R */
    public void m19335R() {
        m19332U(true);
        m19334S();
    }

    /* renamed from: T */
    public final void m19333T() {
        m19332U(false);
    }

    /* renamed from: U */
    public void m19332U(boolean z) {
        this.f9589a.m19364m();
        this.f9605q = 0;
        this.f9606r = 0;
        this.f9607s = 0;
        this.f9608t = 0;
        this.f9613y = true;
        this.f9609u = Long.MIN_VALUE;
        this.f9610v = Long.MIN_VALUE;
        this.f9611w = Long.MIN_VALUE;
        this.f9612x = false;
        this.f9583D = null;
        if (z) {
            this.f9581B = null;
            this.f9582C = null;
            this.f9614z = true;
        }
    }

    /* renamed from: W */
    public final synchronized boolean m19330W(int i) {
        boolean z;
        m19331V();
        int i2 = this.f9606r;
        if (i >= i2 && i <= this.f9605q + i2) {
            this.f9609u = Long.MIN_VALUE;
            this.f9608t = i - i2;
            z = true;
        }
        z = false;
        return z;
    }

    /* renamed from: X */
    public final synchronized boolean m19329X(long j, boolean z) {
        m19331V();
        int m19350C = m19350C(this.f9608t);
        if (m19346G() && j >= this.f9602n[m19350C] && (j <= this.f9611w || z)) {
            int m19307u = m19307u(m19350C, this.f9605q - this.f9608t, j, true);
            if (m19307u == -1) {
                return false;
            }
            this.f9609u = j;
            this.f9608t += m19307u;
            return true;
        }
        return false;
    }

    /* renamed from: Y */
    public final void m19328Y(long j) {
        if (this.f9587H != j) {
            this.f9587H = j;
            m19345H();
        }
    }

    /* renamed from: Z */
    public final void m19327Z(long j) {
        this.f9609u = j;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: a */
    public final int mo12793a(AbstractC4609k abstractC4609k, int i, boolean z, int i2) {
        return this.f9589a.m19362o(abstractC4609k, i, z);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: b */
    public /* synthetic */ int mo12792b(AbstractC4609k abstractC4609k, int i, boolean z) {
        return C1883a0.m20592a(this, abstractC4609k, i, z);
    }

    /* renamed from: b0 */
    public final void m19325b0(AbstractC2270b abstractC2270b) {
        this.f9594f = abstractC2270b;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: c */
    public /* synthetic */ void mo12791c(C2461b0 c2461b0, int i) {
        C1883a0.m20591b(this, c2461b0, i);
    }

    /* renamed from: c0 */
    public final synchronized void m19324c0(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.f9608t + i <= this.f9605q) {
                    z = true;
                    C2469f.m18571a(z);
                    this.f9608t += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        C2469f.m18571a(z);
        this.f9608t += i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo12785d(long j, int i, int i2, int i3, AbstractC1891b0.C1892a c1892a) {
        int i4;
        if (this.f9580A) {
            mo12790e((C2545v0) C2469f.m18564h(this.f9581B));
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.f9613y) {
            if (!z) {
                return;
            }
            this.f9613y = false;
        }
        long j2 = this.f9587H + j;
        if (this.f9585F) {
            if (j2 < this.f9609u) {
                return;
            }
            if (i5 == 0) {
                if (!this.f9586G) {
                    String valueOf = String.valueOf(this.f9582C);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 50);
                    sb.append("Overriding unexpected non-sync sample for format: ");
                    sb.append(valueOf);
                    Log.w("SampleQueue", sb.toString());
                    this.f9586G = true;
                }
                i4 = i | 1;
                if (this.f9588I) {
                    if (!z || !m19321g(j2)) {
                        return;
                    }
                    this.f9588I = false;
                }
                m19320h(j2, i4, (this.f9589a.m19372e() - i2) - i3, i2, c1892a);
            }
        }
        i4 = i;
        if (this.f9588I) {
        }
        m19320h(j2, i4, (this.f9589a.m19372e() - i2) - i3, i2, c1892a);
    }

    /* renamed from: d0 */
    public final void m19323d0(int i) {
        this.f9584E = i;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: e */
    public final void mo12790e(C2545v0 c2545v0) {
        C2545v0 mo12781v = mo12781v(c2545v0);
        this.f9580A = false;
        this.f9581B = c2545v0;
        boolean m19326a0 = m19326a0(mo12781v);
        AbstractC2270b abstractC2270b = this.f9594f;
        if (abstractC2270b == null || !m19326a0) {
            return;
        }
        abstractC2270b.mo12822a(mo12781v);
    }

    /* renamed from: e0 */
    public final void m19322e0() {
        this.f9588I = true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: f */
    public final void mo12789f(C2461b0 c2461b0, int i, int i2) {
        this.f9589a.m19361p(c2461b0, i);
    }

    /* renamed from: n */
    public synchronized long m19314n() {
        int i = this.f9608t;
        if (i == 0) {
            return -1L;
        }
        return m19313o(i);
    }

    /* renamed from: p */
    public final void m19312p(long j, boolean z, boolean z2) {
        this.f9589a.m19375b(m19316l(j, z, z2));
    }

    /* renamed from: q */
    public final void m19311q() {
        this.f9589a.m19375b(m19315m());
    }

    /* renamed from: r */
    public final void m19310r() {
        this.f9589a.m19375b(m19314n());
    }

    /* renamed from: t */
    public final void m19308t(int i) {
        this.f9589a.m19374c(m19309s(i));
    }

    /* renamed from: v */
    public C2545v0 mo12781v(C2545v0 c2545v0) {
        return (this.f9587H == 0 || c2545v0.f10700p == Long.MAX_VALUE) ? c2545v0 : c2545v0.m18052n().m18006i0(c2545v0.f10700p + this.f9587H).m18045E();
    }

    /* renamed from: w */
    public final int m19306w() {
        return this.f9606r;
    }

    /* renamed from: x */
    public final synchronized long m19305x() {
        return this.f9605q == 0 ? Long.MIN_VALUE : this.f9602n[this.f9607s];
    }

    /* renamed from: y */
    public final synchronized long m19304y() {
        return this.f9611w;
    }

    /* renamed from: z */
    public final synchronized long m19303z() {
        return Math.max(this.f9610v, m19352A(this.f9608t));
    }
}
