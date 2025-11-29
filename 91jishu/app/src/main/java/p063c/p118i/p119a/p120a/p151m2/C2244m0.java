package p063c.p118i.p119a.p120a.p151m2;

import android.os.Looper;
import android.util.Log;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1841v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.C1859a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.a.a.m2.m0 */
/* loaded from: classes.dex */
public class C2244m0 implements AbstractC1867b0 {

    /* renamed from: A */
    private boolean f9552A;

    /* renamed from: B */
    private C2521v0 f9553B;

    /* renamed from: C */
    private C2521v0 f9554C;

    /* renamed from: D */
    private C2521v0 f9555D;

    /* renamed from: E */
    private int f9556E;

    /* renamed from: F */
    private boolean f9557F;

    /* renamed from: G */
    private boolean f9558G;

    /* renamed from: H */
    private long f9559H;

    /* renamed from: I */
    private boolean f9560I;

    /* renamed from: a */
    private final C2241l0 f9561a;

    /* renamed from: c */
    private final AbstractC1847y f9563c;

    /* renamed from: d */
    private final AbstractC1843w.C1844a f9564d;

    /* renamed from: e */
    private final Looper f9565e;

    /* renamed from: f */
    private AbstractC2246b f9566f;

    /* renamed from: g */
    private C2521v0 f9567g;

    /* renamed from: h */
    private AbstractC1841v f9568h;

    /* renamed from: q */
    private int f9577q;

    /* renamed from: r */
    private int f9578r;

    /* renamed from: s */
    private int f9579s;

    /* renamed from: t */
    private int f9580t;

    /* renamed from: x */
    private boolean f9584x;

    /* renamed from: b */
    private final C2245a f9562b = new C2245a();

    /* renamed from: i */
    private int f9569i = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: j */
    private int[] f9570j = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: k */
    private long[] f9571k = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: n */
    private long[] f9574n = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: m */
    private int[] f9573m = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: l */
    private int[] f9572l = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: o */
    private AbstractC1867b0.C1868a[] f9575o = new AbstractC1867b0.C1868a[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: p */
    private C2521v0[] f9576p = new C2521v0[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: u */
    private long f9581u = Long.MIN_VALUE;

    /* renamed from: v */
    private long f9582v = Long.MIN_VALUE;

    /* renamed from: w */
    private long f9583w = Long.MIN_VALUE;

    /* renamed from: z */
    private boolean f9586z = true;

    /* renamed from: y */
    private boolean f9585y = true;

    /* renamed from: c.i.a.a.m2.m0$a */
    /* loaded from: classes.dex */
    public static final class C2245a {

        /* renamed from: a */
        public int f9587a;

        /* renamed from: b */
        public long f9588b;

        /* renamed from: c */
        public AbstractC1867b0.C1868a f9589c;

        C2245a() {
        }
    }

    /* renamed from: c.i.a.a.m2.m0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2246b {
        /* renamed from: a */
        void mo11912a(C2521v0 c2521v0);
    }

    public C2244m0(AbstractC4511f abstractC4511f, Looper looper, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a) {
        this.f9565e = looper;
        this.f9563c = abstractC1847y;
        this.f9564d = c1844a;
        this.f9561a = new C2241l0(abstractC4511f);
    }

    /* renamed from: A */
    private long m18345A(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int m18343C = m18343C(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f9574n[m18343C]);
            if ((this.f9573m[m18343C] & 1) != 0) {
                break;
            }
            m18343C--;
            if (m18343C == -1) {
                m18343C = this.f9569i - 1;
            }
        }
        return j;
    }

    /* renamed from: C */
    private int m18343C(int i) {
        int i2 = this.f9579s + i;
        int i3 = this.f9569i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* renamed from: G */
    private boolean m18339G() {
        return this.f9580t != this.f9577q;
    }

    /* renamed from: K */
    private boolean m18335K(int i) {
        AbstractC1841v abstractC1841v = this.f9568h;
        return abstractC1841v == null || abstractC1841v.getState() == 4 || ((this.f9573m[i] & 1073741824) == 0 && this.f9568h.mo19641d());
    }

    /* renamed from: M */
    private void m18333M(C2521v0 c2521v0, C2526w0 c2526w0) {
        C2521v0 c2521v02 = this.f9567g;
        boolean z = c2521v02 == null;
        C1836t c1836t = z ? null : c2521v02.f10671o;
        this.f9567g = c2521v0;
        C1836t c1836t2 = c2521v0.f10671o;
        AbstractC1847y abstractC1847y = this.f9563c;
        c2526w0.f10722b = abstractC1847y != null ? c2521v0.m17050C(abstractC1847y.mo19614b(c2521v0)) : c2521v0;
        c2526w0.f10721a = this.f9568h;
        if (this.f9563c == null) {
            return;
        }
        if (!z && C2476p0.m17401b(c1836t, c1836t2)) {
            return;
        }
        AbstractC1841v abstractC1841v = this.f9568h;
        AbstractC1841v mo19615a = this.f9563c.mo19615a((Looper) C2445f.m17560e(this.f9565e), this.f9564d, c2521v0);
        this.f9568h = mo19615a;
        c2526w0.f10721a = mo19615a;
        if (abstractC1841v == null) {
            return;
        }
        abstractC1841v.mo19643b(this.f9564d);
    }

    /* renamed from: N */
    private synchronized int m18332N(C2526w0 c2526w0, C1766f c1766f, boolean z, boolean z2, C2245a c2245a) {
        c1766f.f7730d = false;
        if (!m18339G()) {
            if (!z2 && !this.f9584x) {
                C2521v0 c2521v0 = this.f9554C;
                if (c2521v0 == null || (!z && c2521v0 == this.f9567g)) {
                    return -3;
                }
                m18333M((C2521v0) C2445f.m17560e(c2521v0), c2526w0);
                return -5;
            }
            c1766f.m19841m(4);
            return -4;
        }
        int m18343C = m18343C(this.f9580t);
        if (!z && this.f9576p[m18343C] == this.f9567g) {
            if (!m18335K(m18343C)) {
                c1766f.f7730d = true;
                return -3;
            }
            c1766f.m19841m(this.f9573m[m18343C]);
            long j = this.f9574n[m18343C];
            c1766f.f7731e = j;
            if (j < this.f9581u) {
                c1766f.m19848e(Integer.MIN_VALUE);
            }
            c2245a.f9587a = this.f9572l[m18343C];
            c2245a.f9588b = this.f9571k[m18343C];
            c2245a.f9589c = this.f9575o[m18343C];
            return -4;
        }
        m18333M(this.f9576p[m18343C], c2526w0);
        return -5;
    }

    /* renamed from: S */
    private void m18327S() {
        AbstractC1841v abstractC1841v = this.f9568h;
        if (abstractC1841v != null) {
            abstractC1841v.mo19643b(this.f9564d);
            this.f9568h = null;
            this.f9567g = null;
        }
    }

    /* renamed from: V */
    private synchronized void m18324V() {
        this.f9580t = 0;
        this.f9561a.m18356n();
    }

    /* renamed from: a0 */
    private synchronized boolean m18319a0(C2521v0 c2521v0) {
        this.f9586z = false;
        if (C2476p0.m17401b(c2521v0, this.f9554C)) {
            return false;
        }
        if (C2476p0.m17401b(c2521v0, this.f9555D)) {
            c2521v0 = this.f9555D;
        }
        this.f9554C = c2521v0;
        C2521v0 c2521v02 = this.f9554C;
        this.f9557F = C2488x.m17287a(c2521v02.f10668l, c2521v02.f10665i);
        this.f9558G = false;
        return true;
    }

    /* renamed from: g */
    private synchronized boolean m18314g(long j) {
        boolean z = true;
        if (this.f9577q == 0) {
            if (j <= this.f9582v) {
                z = false;
            }
            return z;
        } else if (m18296z() >= j) {
            return false;
        } else {
            m18302s(this.f9578r + m18312i(j));
            return true;
        }
    }

    /* renamed from: h */
    private synchronized void m18313h(long j, int i, long j2, int i2, AbstractC1867b0.C1868a c1868a) {
        int i3 = this.f9577q;
        if (i3 > 0) {
            int m18343C = m18343C(i3 - 1);
            C2445f.m17564a(this.f9571k[m18343C] + ((long) this.f9572l[m18343C]) <= j2);
        }
        this.f9584x = (536870912 & i) != 0;
        this.f9583w = Math.max(this.f9583w, j);
        int m18343C2 = m18343C(this.f9577q);
        this.f9574n[m18343C2] = j;
        long[] jArr = this.f9571k;
        jArr[m18343C2] = j2;
        this.f9572l[m18343C2] = i2;
        this.f9573m[m18343C2] = i;
        this.f9575o[m18343C2] = c1868a;
        C2521v0[] c2521v0Arr = this.f9576p;
        C2521v0 c2521v0 = this.f9554C;
        c2521v0Arr[m18343C2] = c2521v0;
        this.f9570j[m18343C2] = this.f9556E;
        this.f9555D = c2521v0;
        int i4 = this.f9577q + 1;
        this.f9577q = i4;
        int i5 = this.f9569i;
        if (i4 == i5) {
            int i6 = i5 + IjkMediaCodecInfo.RANK_MAX;
            int[] iArr = new int[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            AbstractC1867b0.C1868a[] c1868aArr = new AbstractC1867b0.C1868a[i6];
            C2521v0[] c2521v0Arr2 = new C2521v0[i6];
            int i7 = this.f9579s;
            int i8 = i5 - i7;
            System.arraycopy(jArr, i7, jArr2, 0, i8);
            System.arraycopy(this.f9574n, this.f9579s, jArr3, 0, i8);
            System.arraycopy(this.f9573m, this.f9579s, iArr2, 0, i8);
            System.arraycopy(this.f9572l, this.f9579s, iArr3, 0, i8);
            System.arraycopy(this.f9575o, this.f9579s, c1868aArr, 0, i8);
            System.arraycopy(this.f9576p, this.f9579s, c2521v0Arr2, 0, i8);
            System.arraycopy(this.f9570j, this.f9579s, iArr, 0, i8);
            int i9 = this.f9579s;
            System.arraycopy(this.f9571k, 0, jArr2, i8, i9);
            System.arraycopy(this.f9574n, 0, jArr3, i8, i9);
            System.arraycopy(this.f9573m, 0, iArr2, i8, i9);
            System.arraycopy(this.f9572l, 0, iArr3, i8, i9);
            System.arraycopy(this.f9575o, 0, c1868aArr, i8, i9);
            System.arraycopy(this.f9576p, 0, c2521v0Arr2, i8, i9);
            System.arraycopy(this.f9570j, 0, iArr, i8, i9);
            this.f9571k = jArr2;
            this.f9574n = jArr3;
            this.f9573m = iArr2;
            this.f9572l = iArr3;
            this.f9575o = c1868aArr;
            this.f9576p = c2521v0Arr2;
            this.f9570j = iArr;
            this.f9579s = 0;
            this.f9569i = i6;
        }
    }

    /* renamed from: i */
    private int m18312i(long j) {
        int i = this.f9577q;
        int m18343C = m18343C(i - 1);
        while (i > this.f9580t && this.f9574n[m18343C] >= j) {
            i--;
            m18343C--;
            if (m18343C == -1) {
                m18343C = this.f9569i - 1;
            }
        }
        return i;
    }

    /* renamed from: j */
    public static C2244m0 m18311j(AbstractC4511f abstractC4511f, Looper looper, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a) {
        return new C2244m0(abstractC4511f, (Looper) C2445f.m17560e(looper), (AbstractC1847y) C2445f.m17560e(abstractC1847y), (AbstractC1843w.C1844a) C2445f.m17560e(c1844a));
    }

    /* renamed from: k */
    public static C2244m0 m18310k(AbstractC4511f abstractC4511f) {
        return new C2244m0(abstractC4511f, null, null, null);
    }

    /* renamed from: l */
    private synchronized long m18309l(long j, boolean z, boolean z2) {
        int i;
        int i2 = this.f9577q;
        if (i2 != 0) {
            long[] jArr = this.f9574n;
            int i3 = this.f9579s;
            if (j >= jArr[i3]) {
                if (z2 && (i = this.f9580t) != i2) {
                    i2 = i + 1;
                }
                int m18300u = m18300u(i3, i2, j, z);
                if (m18300u != -1) {
                    return m18306o(m18300u);
                }
                return -1L;
            }
        }
        return -1L;
    }

    /* renamed from: m */
    private synchronized long m18308m() {
        int i = this.f9577q;
        if (i == 0) {
            return -1L;
        }
        return m18306o(i);
    }

    /* renamed from: o */
    private long m18306o(int i) {
        int i2;
        this.f9582v = Math.max(this.f9582v, m18345A(i));
        int i3 = this.f9577q - i;
        this.f9577q = i3;
        this.f9578r += i;
        int i4 = this.f9579s + i;
        this.f9579s = i4;
        int i5 = this.f9569i;
        if (i4 >= i5) {
            this.f9579s = i4 - i5;
        }
        int i6 = this.f9580t - i;
        this.f9580t = i6;
        if (i6 < 0) {
            this.f9580t = 0;
        }
        if (i3 == 0) {
            int i7 = this.f9579s;
            if (i7 != 0) {
                i5 = i7;
            }
            return this.f9571k[i5 - 1] + this.f9572l[i2];
        }
        return this.f9571k[this.f9579s];
    }

    /* renamed from: s */
    private long m18302s(int i) {
        int m18340F = m18340F() - i;
        boolean z = false;
        C2445f.m17564a(m18340F >= 0 && m18340F <= this.f9577q - this.f9580t);
        int i2 = this.f9577q - m18340F;
        this.f9577q = i2;
        this.f9583w = Math.max(this.f9582v, m18345A(i2));
        if (m18340F == 0 && this.f9584x) {
            z = true;
        }
        this.f9584x = z;
        int i3 = this.f9577q;
        if (i3 != 0) {
            int m18343C = m18343C(i3 - 1);
            return this.f9571k[m18343C] + this.f9572l[m18343C];
        }
        return 0L;
    }

    /* renamed from: u */
    private int m18300u(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long[] jArr = this.f9574n;
            if (jArr[i] > j) {
                return i3;
            }
            if (!z || (this.f9573m[i] & 1) != 0) {
                if (jArr[i] == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.f9569i) {
                i = 0;
            }
        }
        return i3;
    }

    /* renamed from: B */
    public final int m18344B() {
        return this.f9578r + this.f9580t;
    }

    /* renamed from: D */
    public final synchronized int m18342D(long j, boolean z) {
        int m18343C = m18343C(this.f9580t);
        if (m18339G() && j >= this.f9574n[m18343C]) {
            if (j > this.f9583w && z) {
                return this.f9577q - this.f9580t;
            }
            int m18300u = m18300u(m18343C, this.f9577q - this.f9580t, j, true);
            if (m18300u != -1) {
                return m18300u;
            }
            return 0;
        }
        return 0;
    }

    /* renamed from: E */
    public final synchronized C2521v0 m18341E() {
        return this.f9586z ? null : this.f9554C;
    }

    /* renamed from: F */
    public final int m18340F() {
        return this.f9578r + this.f9577q;
    }

    /* renamed from: H */
    public final void m18338H() {
        this.f9552A = true;
    }

    /* renamed from: I */
    public final synchronized boolean m18337I() {
        return this.f9584x;
    }

    /* renamed from: J */
    public synchronized boolean m18336J(boolean z) {
        C2521v0 c2521v0;
        boolean z2 = true;
        if (m18339G()) {
            int m18343C = m18343C(this.f9580t);
            if (this.f9576p[m18343C] == this.f9567g) {
                return m18335K(m18343C);
            }
            return true;
        }
        if (!z && !this.f9584x && ((c2521v0 = this.f9554C) == null || c2521v0 == this.f9567g)) {
            z2 = false;
        }
        return z2;
    }

    /* renamed from: L */
    public void m18334L() {
        AbstractC1841v abstractC1841v = this.f9568h;
        if (abstractC1841v == null || abstractC1841v.getState() != 1) {
            return;
        }
        throw ((AbstractC1841v.C1842a) C2445f.m17560e(this.f9568h.mo19638g()));
    }

    /* renamed from: O */
    public final synchronized int m18331O() {
        return m18339G() ? this.f9570j[m18343C(this.f9580t)] : this.f9556E;
    }

    /* renamed from: P */
    public void m18330P() {
        m18304q();
        m18327S();
    }

    /* renamed from: Q */
    public int m18329Q(C2526w0 c2526w0, C1766f c1766f, boolean z, boolean z2) {
        int m18332N = m18332N(c2526w0, c1766f, z, z2, this.f9562b);
        if (m18332N == -4 && !c1766f.m19843k() && !c1766f.m19828r()) {
            this.f9561a.m18358l(c1766f, this.f9562b);
            this.f9580t++;
        }
        return m18332N;
    }

    /* renamed from: R */
    public void m18328R() {
        m18325U(true);
        m18327S();
    }

    /* renamed from: T */
    public final void m18326T() {
        m18325U(false);
    }

    /* renamed from: U */
    public void m18325U(boolean z) {
        this.f9561a.m18357m();
        this.f9577q = 0;
        this.f9578r = 0;
        this.f9579s = 0;
        this.f9580t = 0;
        this.f9585y = true;
        this.f9581u = Long.MIN_VALUE;
        this.f9582v = Long.MIN_VALUE;
        this.f9583w = Long.MIN_VALUE;
        this.f9584x = false;
        this.f9555D = null;
        if (z) {
            this.f9553B = null;
            this.f9554C = null;
            this.f9586z = true;
        }
    }

    /* renamed from: W */
    public final synchronized boolean m18323W(int i) {
        boolean z;
        m18324V();
        int i2 = this.f9578r;
        if (i >= i2 && i <= this.f9577q + i2) {
            this.f9581u = Long.MIN_VALUE;
            this.f9580t = i - i2;
            z = true;
        }
        z = false;
        return z;
    }

    /* renamed from: X */
    public final synchronized boolean m18322X(long j, boolean z) {
        m18324V();
        int m18343C = m18343C(this.f9580t);
        if (m18339G() && j >= this.f9574n[m18343C] && (j <= this.f9583w || z)) {
            int m18300u = m18300u(m18343C, this.f9577q - this.f9580t, j, true);
            if (m18300u == -1) {
                return false;
            }
            this.f9581u = j;
            this.f9580t += m18300u;
            return true;
        }
        return false;
    }

    /* renamed from: Y */
    public final void m18321Y(long j) {
        if (this.f9559H != j) {
            this.f9559H = j;
            m18338H();
        }
    }

    /* renamed from: Z */
    public final void m18320Z(long j) {
        this.f9581u = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: a */
    public final int mo11883a(AbstractC4536k abstractC4536k, int i, boolean z, int i2) {
        return this.f9561a.m18355o(abstractC4536k, i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: b */
    public /* synthetic */ int mo11882b(AbstractC4536k abstractC4536k, int i, boolean z) {
        return C1859a0.m19585a(this, abstractC4536k, i, z);
    }

    /* renamed from: b0 */
    public final void m18318b0(AbstractC2246b abstractC2246b) {
        this.f9566f = abstractC2246b;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: c */
    public /* synthetic */ void mo11881c(C2437b0 c2437b0, int i) {
        C1859a0.m19584b(this, c2437b0, i);
    }

    /* renamed from: c0 */
    public final synchronized void m18317c0(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.f9580t + i <= this.f9577q) {
                    z = true;
                    C2445f.m17564a(z);
                    this.f9580t += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        C2445f.m17564a(z);
        this.f9580t += i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo11875d(long j, int i, int i2, int i3, AbstractC1867b0.C1868a c1868a) {
        int i4;
        if (this.f9552A) {
            mo11880e((C2521v0) C2445f.m17557h(this.f9553B));
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.f9585y) {
            if (!z) {
                return;
            }
            this.f9585y = false;
        }
        long j2 = this.f9559H + j;
        if (this.f9557F) {
            if (j2 < this.f9581u) {
                return;
            }
            if (i5 == 0) {
                if (!this.f9558G) {
                    String valueOf = String.valueOf(this.f9554C);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 50);
                    sb.append("Overriding unexpected non-sync sample for format: ");
                    sb.append(valueOf);
                    Log.w("SampleQueue", sb.toString());
                    this.f9558G = true;
                }
                i4 = i | 1;
                if (this.f9560I) {
                    if (!z || !m18314g(j2)) {
                        return;
                    }
                    this.f9560I = false;
                }
                m18313h(j2, i4, (this.f9561a.m18365e() - i2) - i3, i2, c1868a);
            }
        }
        i4 = i;
        if (this.f9560I) {
        }
        m18313h(j2, i4, (this.f9561a.m18365e() - i2) - i3, i2, c1868a);
    }

    /* renamed from: d0 */
    public final void m18316d0(int i) {
        this.f9556E = i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: e */
    public final void mo11880e(C2521v0 c2521v0) {
        C2521v0 mo11871v = mo11871v(c2521v0);
        this.f9552A = false;
        this.f9553B = c2521v0;
        boolean m18319a0 = m18319a0(mo11871v);
        AbstractC2246b abstractC2246b = this.f9566f;
        if (abstractC2246b == null || !m18319a0) {
            return;
        }
        abstractC2246b.mo11912a(mo11871v);
    }

    /* renamed from: e0 */
    public final void m18315e0() {
        this.f9560I = true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: f */
    public final void mo11879f(C2437b0 c2437b0, int i, int i2) {
        this.f9561a.m18354p(c2437b0, i);
    }

    /* renamed from: n */
    public synchronized long m18307n() {
        int i = this.f9580t;
        if (i == 0) {
            return -1L;
        }
        return m18306o(i);
    }

    /* renamed from: p */
    public final void m18305p(long j, boolean z, boolean z2) {
        this.f9561a.m18368b(m18309l(j, z, z2));
    }

    /* renamed from: q */
    public final void m18304q() {
        this.f9561a.m18368b(m18308m());
    }

    /* renamed from: r */
    public final void m18303r() {
        this.f9561a.m18368b(m18307n());
    }

    /* renamed from: t */
    public final void m18301t(int i) {
        this.f9561a.m18367c(m18302s(i));
    }

    /* renamed from: v */
    public C2521v0 mo11871v(C2521v0 c2521v0) {
        return (this.f9559H == 0 || c2521v0.f10672p == Long.MAX_VALUE) ? c2521v0 : c2521v0.m17045l().m16999i0(c2521v0.f10672p + this.f9559H).m17038E();
    }

    /* renamed from: w */
    public final int m18299w() {
        return this.f9578r;
    }

    /* renamed from: x */
    public final synchronized long m18298x() {
        return this.f9577q == 0 ? Long.MIN_VALUE : this.f9574n[this.f9579s];
    }

    /* renamed from: y */
    public final synchronized long m18297y() {
        return this.f9583w;
    }

    /* renamed from: z */
    public final synchronized long m18296z() {
        return Math.max(this.f9582v, m18345A(this.f9580t));
    }
}
