package p063c.p118i.p119a.p120a.p151m2;

import android.os.Looper;
import android.util.Log;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1823v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.C1841a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.a.a.m2.m0 */
/* loaded from: classes.dex */
public class C2226m0 implements AbstractC1849b0 {

    /* renamed from: A */
    private boolean f9546A;

    /* renamed from: B */
    private C2503v0 f9547B;

    /* renamed from: C */
    private C2503v0 f9548C;

    /* renamed from: D */
    private C2503v0 f9549D;

    /* renamed from: E */
    private int f9550E;

    /* renamed from: F */
    private boolean f9551F;

    /* renamed from: G */
    private boolean f9552G;

    /* renamed from: H */
    private long f9553H;

    /* renamed from: I */
    private boolean f9554I;

    /* renamed from: a */
    private final C2223l0 f9555a;

    /* renamed from: c */
    private final AbstractC1829y f9557c;

    /* renamed from: d */
    private final AbstractC1825w.C1826a f9558d;

    /* renamed from: e */
    private final Looper f9559e;

    /* renamed from: f */
    private AbstractC2228b f9560f;

    /* renamed from: g */
    private C2503v0 f9561g;

    /* renamed from: h */
    private AbstractC1823v f9562h;

    /* renamed from: q */
    private int f9571q;

    /* renamed from: r */
    private int f9572r;

    /* renamed from: s */
    private int f9573s;

    /* renamed from: t */
    private int f9574t;

    /* renamed from: x */
    private boolean f9578x;

    /* renamed from: b */
    private final C2227a f9556b = new C2227a();

    /* renamed from: i */
    private int f9563i = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: j */
    private int[] f9564j = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: k */
    private long[] f9565k = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: n */
    private long[] f9568n = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: m */
    private int[] f9567m = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: l */
    private int[] f9566l = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: o */
    private AbstractC1849b0.C1850a[] f9569o = new AbstractC1849b0.C1850a[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: p */
    private C2503v0[] f9570p = new C2503v0[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: u */
    private long f9575u = Long.MIN_VALUE;

    /* renamed from: v */
    private long f9576v = Long.MIN_VALUE;

    /* renamed from: w */
    private long f9577w = Long.MIN_VALUE;

    /* renamed from: z */
    private boolean f9580z = true;

    /* renamed from: y */
    private boolean f9579y = true;

    /* renamed from: c.i.a.a.m2.m0$a */
    /* loaded from: classes.dex */
    public static final class C2227a {

        /* renamed from: a */
        public int f9581a;

        /* renamed from: b */
        public long f9582b;

        /* renamed from: c */
        public AbstractC1849b0.C1850a f9583c;

        C2227a() {
        }
    }

    /* renamed from: c.i.a.a.m2.m0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2228b {
        /* renamed from: a */
        void mo8359a(C2503v0 c2503v0);
    }

    public C2226m0(AbstractC4489f abstractC4489f, Looper looper, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a) {
        this.f9559e = looper;
        this.f9557c = abstractC1829y;
        this.f9558d = c1826a;
        this.f9555a = new C2223l0(abstractC4489f);
    }

    /* renamed from: A */
    private long m10672A(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int m10673C = m10673C(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f9568n[m10673C]);
            if ((this.f9567m[m10673C] & 1) != 0) {
                break;
            }
            m10673C--;
            if (m10673C == -1) {
                m10673C = this.f9563i - 1;
            }
        }
        return j;
    }

    /* renamed from: C */
    private int m10673C(int i) {
        int i2 = this.f9573s + i;
        int i3 = this.f9563i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* renamed from: G */
    private boolean m10674G() {
        return this.f9574t != this.f9571q;
    }

    /* renamed from: K */
    private boolean m10675K(int i) {
        AbstractC1823v abstractC1823v = this.f9562h;
        return abstractC1823v == null || abstractC1823v.getState() == 4 || ((this.f9567m[i] & 1073741824) == 0 && this.f9562h.mo7469d());
    }

    /* renamed from: M */
    private void m10676M(C2503v0 c2503v0, C2508w0 c2508w0) {
        C2503v0 c2503v02 = this.f9561g;
        boolean z = c2503v02 == null;
        C1818t c1818t = z ? null : c2503v02.f10665o;
        this.f9561g = c2503v0;
        C1818t c1818t2 = c2503v0.f10665o;
        AbstractC1829y abstractC1829y = this.f9557c;
        c2508w0.f10716b = abstractC1829y != null ? c2503v0.mo9036C(abstractC1829y.mo7509b(c2503v0)) : c2503v0;
        c2508w0.f10715a = this.f9562h;
        if (this.f9557c == null) {
            return;
        }
        if (!z && C2458p0.m11948b(c1818t, c1818t2)) {
            return;
        }
        AbstractC1823v abstractC1823v = this.f9562h;
        AbstractC1823v mo7508a = this.f9557c.mo7508a((Looper) C2427f.m11766e(this.f9559e), this.f9558d, c2503v0);
        this.f9562h = mo7508a;
        c2508w0.f10715a = mo7508a;
        if (abstractC1823v == null) {
            return;
        }
        abstractC1823v.mo7467b(this.f9558d);
    }

    /* renamed from: N */
    private synchronized int m10677N(C2508w0 c2508w0, C1748f c1748f, boolean z, boolean z2, C2227a c2227a) {
        c1748f.f7724d = false;
        if (!m10674G()) {
            if (!z2 && !this.f9578x) {
                C2503v0 c2503v0 = this.f9548C;
                if (c2503v0 == null || (!z && c2503v0 == this.f9561g)) {
                    return -3;
                }
                m10676M((C2503v0) C2427f.m11766e(c2503v0), c2508w0);
                return -5;
            }
            c1748f.mo7384m(4);
            return -4;
        }
        int m10673C = m10673C(this.f9574t);
        if (!z && this.f9570p[m10673C] == this.f9561g) {
            if (!m10675K(m10673C)) {
                c1748f.f7724d = true;
                return -3;
            }
            c1748f.mo7384m(this.f9567m[m10673C]);
            long j = this.f9568n[m10673C];
            c1748f.f7725e = j;
            if (j < this.f9575u) {
                c1748f.mo7376e(Integer.MIN_VALUE);
            }
            c2227a.f9581a = this.f9566l[m10673C];
            c2227a.f9582b = this.f9565k[m10673C];
            c2227a.f9583c = this.f9569o[m10673C];
            return -4;
        }
        m10676M(this.f9570p[m10673C], c2508w0);
        return -5;
    }

    /* renamed from: S */
    private void m10678S() {
        AbstractC1823v abstractC1823v = this.f9562h;
        if (abstractC1823v != null) {
            abstractC1823v.mo7467b(this.f9558d);
            this.f9562h = null;
            this.f9561g = null;
        }
    }

    /* renamed from: V */
    private synchronized void m10679V() {
        this.f9574t = 0;
        this.f9555a.mo8394n();
    }

    /* renamed from: a0 */
    private synchronized boolean m10680a0(C2503v0 c2503v0) {
        this.f9580z = false;
        if (C2458p0.m11948b(c2503v0, this.f9548C)) {
            return false;
        }
        if (C2458p0.m11948b(c2503v0, this.f9549D)) {
            c2503v0 = this.f9549D;
        }
        this.f9548C = c2503v0;
        C2503v0 c2503v02 = this.f9548C;
        this.f9551F = C2470x.m12063a(c2503v02.f10662l, c2503v02.f10659i);
        this.f9552G = false;
        return true;
    }

    /* renamed from: g */
    private synchronized boolean m10681g(long j) {
        boolean z = true;
        if (this.f9571q == 0) {
            if (j <= this.f9576v) {
                z = false;
            }
            return z;
        } else if (mo8431z() >= j) {
            return false;
        } else {
            m10689s(this.f9572r + m10683i(j));
            return true;
        }
    }

    /* renamed from: h */
    private synchronized void m10682h(long j, int i, long j2, int i2, AbstractC1849b0.C1850a c1850a) {
        int i3 = this.f9571q;
        if (i3 > 0) {
            int m10673C = m10673C(i3 - 1);
            C2427f.m11762a(this.f9565k[m10673C] + ((long) this.f9566l[m10673C]) <= j2);
        }
        this.f9578x = (536870912 & i) != 0;
        this.f9577w = Math.max(this.f9577w, j);
        int m10673C2 = m10673C(this.f9571q);
        this.f9568n[m10673C2] = j;
        long[] jArr = this.f9565k;
        jArr[m10673C2] = j2;
        this.f9566l[m10673C2] = i2;
        this.f9567m[m10673C2] = i;
        this.f9569o[m10673C2] = c1850a;
        C2503v0[] c2503v0Arr = this.f9570p;
        C2503v0 c2503v0 = this.f9548C;
        c2503v0Arr[m10673C2] = c2503v0;
        this.f9564j[m10673C2] = this.f9550E;
        this.f9549D = c2503v0;
        int i4 = this.f9571q + 1;
        this.f9571q = i4;
        int i5 = this.f9563i;
        if (i4 == i5) {
            int i6 = i5 + IjkMediaCodecInfo.RANK_MAX;
            int[] iArr = new int[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            AbstractC1849b0.C1850a[] c1850aArr = new AbstractC1849b0.C1850a[i6];
            C2503v0[] c2503v0Arr2 = new C2503v0[i6];
            int i7 = this.f9573s;
            int i8 = i5 - i7;
            System.arraycopy(jArr, i7, jArr2, 0, i8);
            System.arraycopy(this.f9568n, this.f9573s, jArr3, 0, i8);
            System.arraycopy(this.f9567m, this.f9573s, iArr2, 0, i8);
            System.arraycopy(this.f9566l, this.f9573s, iArr3, 0, i8);
            System.arraycopy(this.f9569o, this.f9573s, c1850aArr, 0, i8);
            System.arraycopy(this.f9570p, this.f9573s, c2503v0Arr2, 0, i8);
            System.arraycopy(this.f9564j, this.f9573s, iArr, 0, i8);
            int i9 = this.f9573s;
            System.arraycopy(this.f9565k, 0, jArr2, i8, i9);
            System.arraycopy(this.f9568n, 0, jArr3, i8, i9);
            System.arraycopy(this.f9567m, 0, iArr2, i8, i9);
            System.arraycopy(this.f9566l, 0, iArr3, i8, i9);
            System.arraycopy(this.f9569o, 0, c1850aArr, i8, i9);
            System.arraycopy(this.f9570p, 0, c2503v0Arr2, i8, i9);
            System.arraycopy(this.f9564j, 0, iArr, i8, i9);
            this.f9565k = jArr2;
            this.f9568n = jArr3;
            this.f9567m = iArr2;
            this.f9566l = iArr3;
            this.f9569o = c1850aArr;
            this.f9570p = c2503v0Arr2;
            this.f9564j = iArr;
            this.f9573s = 0;
            this.f9563i = i6;
        }
    }

    /* renamed from: i */
    private int m10683i(long j) {
        int i = this.f9571q;
        int m10673C = m10673C(i - 1);
        while (i > this.f9574t && this.f9568n[m10673C] >= j) {
            i--;
            m10673C--;
            if (m10673C == -1) {
                m10673C = this.f9563i - 1;
            }
        }
        return i;
    }

    /* renamed from: j */
    public static C2226m0 m10684j(AbstractC4489f abstractC4489f, Looper looper, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a) {
        return new C2226m0(abstractC4489f, (Looper) C2427f.m11766e(looper), (AbstractC1829y) C2427f.m11766e(abstractC1829y), (AbstractC1825w.C1826a) C2427f.m11766e(c1826a));
    }

    /* renamed from: k */
    public static C2226m0 m10685k(AbstractC4489f abstractC4489f) {
        return new C2226m0(abstractC4489f, null, null, null);
    }

    /* renamed from: l */
    private synchronized long m10686l(long j, boolean z, boolean z2) {
        int i;
        int i2 = this.f9571q;
        if (i2 != 0) {
            long[] jArr = this.f9568n;
            int i3 = this.f9573s;
            if (j >= jArr[i3]) {
                if (z2 && (i = this.f9574t) != i2) {
                    i2 = i + 1;
                }
                int m10690u = m10690u(i3, i2, j, z);
                if (m10690u != -1) {
                    return m10688o(m10690u);
                }
                return -1L;
            }
        }
        return -1L;
    }

    /* renamed from: m */
    private synchronized long m10687m() {
        int i = this.f9571q;
        if (i == 0) {
            return -1L;
        }
        return m10688o(i);
    }

    /* renamed from: o */
    private long m10688o(int i) {
        int i2;
        this.f9576v = Math.max(this.f9576v, m10672A(i));
        int i3 = this.f9571q - i;
        this.f9571q = i3;
        this.f9572r += i;
        int i4 = this.f9573s + i;
        this.f9573s = i4;
        int i5 = this.f9563i;
        if (i4 >= i5) {
            this.f9573s = i4 - i5;
        }
        int i6 = this.f9574t - i;
        this.f9574t = i6;
        if (i6 < 0) {
            this.f9574t = 0;
        }
        if (i3 == 0) {
            int i7 = this.f9573s;
            if (i7 != 0) {
                i5 = i7;
            }
            return this.f9565k[i5 - 1] + this.f9566l[i2];
        }
        return this.f9565k[this.f9573s];
    }

    /* renamed from: s */
    private long m10689s(int i) {
        int mo8403F = mo8403F() - i;
        boolean z = false;
        C2427f.m11762a(mo8403F >= 0 && mo8403F <= this.f9571q - this.f9574t);
        int i2 = this.f9571q - mo8403F;
        this.f9571q = i2;
        this.f9577w = Math.max(this.f9576v, m10672A(i2));
        if (mo8403F == 0 && this.f9578x) {
            z = true;
        }
        this.f9578x = z;
        int i3 = this.f9571q;
        if (i3 != 0) {
            int m10673C = m10673C(i3 - 1);
            return this.f9565k[m10673C] + this.f9566l[m10673C];
        }
        return 0L;
    }

    /* renamed from: u */
    private int m10690u(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long[] jArr = this.f9568n;
            if (jArr[i] > j) {
                return i3;
            }
            if (!z || (this.f9567m[i] & 1) != 0) {
                if (jArr[i] == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.f9563i) {
                i = 0;
            }
        }
        return i3;
    }

    /* renamed from: B */
    public final int mo8400B() {
        return this.f9572r + this.f9574t;
    }

    /* renamed from: D */
    public final synchronized int mo8401D(long j, boolean z) {
        int m10673C = m10673C(this.f9574t);
        if (m10674G() && j >= this.f9568n[m10673C]) {
            if (j > this.f9577w && z) {
                return this.f9571q - this.f9574t;
            }
            int m10690u = m10690u(m10673C, this.f9571q - this.f9574t, j, true);
            if (m10690u != -1) {
                return m10690u;
            }
            return 0;
        }
        return 0;
    }

    /* renamed from: E */
    public final synchronized C2503v0 mo8402E() {
        return this.f9580z ? null : this.f9548C;
    }

    /* renamed from: F */
    public final int mo8403F() {
        return this.f9572r + this.f9571q;
    }

    /* renamed from: H */
    public final void mo8404H() {
        this.f9546A = true;
    }

    /* renamed from: I */
    public final synchronized boolean mo8405I() {
        return this.f9578x;
    }

    /* renamed from: J */
    public synchronized boolean mo8406J(boolean z) {
        C2503v0 c2503v0;
        boolean z2 = true;
        if (m10674G()) {
            int m10673C = m10673C(this.f9574t);
            if (this.f9570p[m10673C] == this.f9561g) {
                return m10675K(m10673C);
            }
            return true;
        }
        if (!z && !this.f9578x && ((c2503v0 = this.f9548C) == null || c2503v0 == this.f9561g)) {
            z2 = false;
        }
        return z2;
    }

    /* renamed from: L */
    public void mo8407L() {
        AbstractC1823v abstractC1823v = this.f9562h;
        if (abstractC1823v == null || abstractC1823v.getState() != 1) {
            return;
        }
        throw ((AbstractC1823v.C1824a) C2427f.m11766e(this.f9562h.mo7472g()));
    }

    /* renamed from: O */
    public final synchronized int mo8408O() {
        return m10674G() ? this.f9564j[m10673C(this.f9574t)] : this.f9550E;
    }

    /* renamed from: P */
    public void mo8409P() {
        mo8424q();
        m10678S();
    }

    /* renamed from: Q */
    public int mo8410Q(C2508w0 c2508w0, C1748f c1748f, boolean z, boolean z2) {
        int m10677N = m10677N(c2508w0, c1748f, z, z2, this.f9556b);
        if (m10677N == -4 && !c1748f.mo7382k() && !c1748f.mo7398r()) {
            this.f9555a.mo8392l(c1748f, this.f9556b);
            this.f9574t++;
        }
        return m10677N;
    }

    /* renamed from: R */
    public void mo8411R() {
        mo8413U(true);
        m10678S();
    }

    /* renamed from: T */
    public final void mo8412T() {
        mo8413U(false);
    }

    /* renamed from: U */
    public void mo8413U(boolean z) {
        this.f9555a.mo8393m();
        this.f9571q = 0;
        this.f9572r = 0;
        this.f9573s = 0;
        this.f9574t = 0;
        this.f9579y = true;
        this.f9575u = Long.MIN_VALUE;
        this.f9576v = Long.MIN_VALUE;
        this.f9577w = Long.MIN_VALUE;
        this.f9578x = false;
        this.f9549D = null;
        if (z) {
            this.f9547B = null;
            this.f9548C = null;
            this.f9580z = true;
        }
    }

    /* renamed from: W */
    public final synchronized boolean mo8414W(int i) {
        boolean z;
        m10679V();
        int i2 = this.f9572r;
        if (i >= i2 && i <= this.f9571q + i2) {
            this.f9575u = Long.MIN_VALUE;
            this.f9574t = i - i2;
            z = true;
        }
        z = false;
        return z;
    }

    /* renamed from: X */
    public final synchronized boolean mo8415X(long j, boolean z) {
        m10679V();
        int m10673C = m10673C(this.f9574t);
        if (m10674G() && j >= this.f9568n[m10673C] && (j <= this.f9577w || z)) {
            int m10690u = m10690u(m10673C, this.f9571q - this.f9574t, j, true);
            if (m10690u == -1) {
                return false;
            }
            this.f9575u = j;
            this.f9574t += m10690u;
            return true;
        }
        return false;
    }

    /* renamed from: Y */
    public final void mo8416Y(long j) {
        if (this.f9553H != j) {
            this.f9553H = j;
            mo8404H();
        }
    }

    /* renamed from: Z */
    public final void mo8417Z(long j) {
        this.f9575u = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: a */
    public final int mo7622a(AbstractC4514k abstractC4514k, int i, boolean z, int i2) {
        return this.f9555a.mo8395o(abstractC4514k, i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: b */
    public /* synthetic */ int mo7623b(AbstractC4514k abstractC4514k, int i, boolean z) {
        return C1841a0.m8833a(this, abstractC4514k, i, z);
    }

    /* renamed from: b0 */
    public final void mo8418b0(AbstractC2228b abstractC2228b) {
        this.f9560f = abstractC2228b;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: c */
    public /* synthetic */ void mo7624c(C2419b0 c2419b0, int i) {
        C1841a0.m8834b(this, c2419b0, i);
    }

    /* renamed from: c0 */
    public final synchronized void mo8419c0(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.f9574t + i <= this.f9571q) {
                    z = true;
                    C2427f.m11762a(z);
                    this.f9574t += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        C2427f.m11762a(z);
        this.f9574t += i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7625d(long j, int i, int i2, int i3, AbstractC1849b0.C1850a c1850a) {
        int i4;
        if (this.f9546A) {
            mo7626e((C2503v0) C2427f.m11769h(this.f9547B));
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.f9579y) {
            if (!z) {
                return;
            }
            this.f9579y = false;
        }
        long j2 = this.f9553H + j;
        if (this.f9551F) {
            if (j2 < this.f9575u) {
                return;
            }
            if (i5 == 0) {
                if (!this.f9552G) {
                    String valueOf = String.valueOf(this.f9548C);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 50);
                    sb.append("Overriding unexpected non-sync sample for format: ");
                    sb.append(valueOf);
                    Log.w("SampleQueue", sb.toString());
                    this.f9552G = true;
                }
                i4 = i | 1;
                if (this.f9554I) {
                    if (!z || !m10681g(j2)) {
                        return;
                    }
                    this.f9554I = false;
                }
                m10682h(j2, i4, (this.f9555a.mo8391e() - i2) - i3, i2, c1850a);
            }
        }
        i4 = i;
        if (this.f9554I) {
        }
        m10682h(j2, i4, (this.f9555a.mo8391e() - i2) - i3, i2, c1850a);
    }

    /* renamed from: d0 */
    public final void mo8420d0(int i) {
        this.f9550E = i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: e */
    public final void mo7626e(C2503v0 c2503v0) {
        C2503v0 mo8427v = mo8427v(c2503v0);
        this.f9546A = false;
        this.f9547B = c2503v0;
        boolean m10680a0 = m10680a0(mo8427v);
        AbstractC2228b abstractC2228b = this.f9560f;
        if (abstractC2228b == null || !m10680a0) {
            return;
        }
        abstractC2228b.mo8359a(mo8427v);
    }

    /* renamed from: e0 */
    public final void mo8421e0() {
        this.f9554I = true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: f */
    public final void mo7627f(C2419b0 c2419b0, int i, int i2) {
        this.f9555a.mo8396p(c2419b0, i);
    }

    /* renamed from: n */
    public synchronized long mo8422n() {
        int i = this.f9574t;
        if (i == 0) {
            return -1L;
        }
        return m10688o(i);
    }

    /* renamed from: p */
    public final void mo8423p(long j, boolean z, boolean z2) {
        this.f9555a.mo8389b(m10686l(j, z, z2));
    }

    /* renamed from: q */
    public final void mo8424q() {
        this.f9555a.mo8389b(m10687m());
    }

    /* renamed from: r */
    public final void mo8425r() {
        this.f9555a.mo8389b(mo8422n());
    }

    /* renamed from: t */
    public final void mo8426t(int i) {
        this.f9555a.mo8390c(m10689s(i));
    }

    /* renamed from: v */
    public C2503v0 mo8427v(C2503v0 c2503v0) {
        return (this.f9553H == 0 || c2503v0.f10666p == Long.MAX_VALUE) ? c2503v0 : c2503v0.mo9043l().mo9080i0(c2503v0.f10666p + this.f9553H).mo9050E();
    }

    /* renamed from: w */
    public final int mo8428w() {
        return this.f9572r;
    }

    /* renamed from: x */
    public final synchronized long mo8429x() {
        return this.f9571q == 0 ? Long.MIN_VALUE : this.f9568n[this.f9573s];
    }

    /* renamed from: y */
    public final synchronized long mo8430y() {
        return this.f9577w;
    }

    /* renamed from: z */
    public final synchronized long mo8431z() {
        return Math.max(this.f9576v, m10672A(this.f9574t));
    }
}
