package p063c.p120j.p121a.p122a.p153m2;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4585f0;
import com.google.android.exoplayer2.upstream.C4608j0;
import com.google.android.exoplayer2.upstream.C4653r;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p148l.C2157b;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.C2268m0;
import p063c.p120j.p121a.p122a.p153m2.C2299v;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2486k;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2512x;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.m2.j0 */
/* loaded from: classes.dex */
public final class C2254j0 implements AbstractC2233b0, AbstractC1986l, C4585f0.AbstractC4587b<C2255a>, C4585f0.AbstractC4591f, C2268m0.AbstractC2270b {

    /* renamed from: a */
    private static final Map<String, String> f9477a = m19434H();

    /* renamed from: b */
    private static final C2545v0 f9478b = new C2545v0.C2547b().m18031S("icy").m18014e0("application/x-icy").m18045E();

    /* renamed from: A */
    private AbstractC2084y f9479A;

    /* renamed from: C */
    private boolean f9481C;

    /* renamed from: G */
    private boolean f9483G;

    /* renamed from: H */
    private boolean f9484H;

    /* renamed from: I */
    private int f9485I;

    /* renamed from: K */
    private long f9487K;

    /* renamed from: M */
    private boolean f9489M;

    /* renamed from: N */
    private int f9490N;

    /* renamed from: O */
    private boolean f9491O;

    /* renamed from: P */
    private boolean f9492P;

    /* renamed from: c */
    private final Uri f9493c;

    /* renamed from: d */
    private final AbstractC4649o f9494d;

    /* renamed from: e */
    private final AbstractC1871y f9495e;

    /* renamed from: f */
    private final AbstractC4582e0 f9496f;

    /* renamed from: g */
    private final AbstractC2246g0.C2247a f9497g;

    /* renamed from: h */
    private final AbstractC1867w.C1868a f9498h;

    /* renamed from: i */
    private final AbstractC2256b f9499i;

    /* renamed from: j */
    private final AbstractC4584f f9500j;

    /* renamed from: k */
    private final String f9501k;

    /* renamed from: l */
    private final long f9502l;

    /* renamed from: n */
    private final AbstractC2252i0 f9504n;

    /* renamed from: s */
    private AbstractC2233b0.AbstractC2234a f9509s;

    /* renamed from: t */
    private C2157b f9510t;

    /* renamed from: w */
    private boolean f9513w;

    /* renamed from: x */
    private boolean f9514x;

    /* renamed from: y */
    private boolean f9515y;

    /* renamed from: z */
    private C2259e f9516z;

    /* renamed from: m */
    private final C4585f0 f9503m = new C4585f0("Loader:ProgressiveMediaPeriod");

    /* renamed from: o */
    private final C2486k f9505o = new C2486k();

    /* renamed from: p */
    private final Runnable f9506p = new Runnable() { // from class: c.j.a.a.m2.h
        @Override // java.lang.Runnable
        public final void run() {
            C2254j0.this.m19423S();
        }
    };

    /* renamed from: q */
    private final Runnable f9507q = new Runnable() { // from class: c.j.a.a.m2.j
        @Override // java.lang.Runnable
        public final void run() {
            C2254j0.this.m19426P();
        }
    };

    /* renamed from: r */
    private final Handler f9508r = C2500p0.m18366w();

    /* renamed from: v */
    private C2258d[] f9512v = new C2258d[0];

    /* renamed from: u */
    private C2268m0[] f9511u = new C2268m0[0];

    /* renamed from: L */
    private long f9488L = -9223372036854775807L;

    /* renamed from: J */
    private long f9486J = -1;

    /* renamed from: B */
    private long f9480B = -9223372036854775807L;

    /* renamed from: D */
    private int f9482D = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.m2.j0$a */
    /* loaded from: classes.dex */
    public final class C2255a implements C4585f0.AbstractC4590e, C2299v.AbstractC2300a {

        /* renamed from: b */
        private final Uri f9518b;

        /* renamed from: c */
        private final C4608j0 f9519c;

        /* renamed from: d */
        private final AbstractC2252i0 f9520d;

        /* renamed from: e */
        private final AbstractC1986l f9521e;

        /* renamed from: f */
        private final C2486k f9522f;

        /* renamed from: h */
        private volatile boolean f9524h;

        /* renamed from: j */
        private long f9526j;

        /* renamed from: m */
        private AbstractC1891b0 f9529m;

        /* renamed from: n */
        private boolean f9530n;

        /* renamed from: g */
        private final C2083x f9523g = new C2083x();

        /* renamed from: i */
        private boolean f9525i = true;

        /* renamed from: l */
        private long f9528l = -1;

        /* renamed from: a */
        private final long f9517a = C2321w.m19202a();

        /* renamed from: k */
        private C4653r f9527k = m19396j(0);

        public C2255a(Uri uri, AbstractC4649o abstractC4649o, AbstractC2252i0 abstractC2252i0, AbstractC1986l abstractC1986l, C2486k c2486k) {
            this.f9518b = uri;
            this.f9519c = new C4608j0(abstractC4649o);
            this.f9520d = abstractC2252i0;
            this.f9521e = abstractC1986l;
            this.f9522f = c2486k;
        }

        /* renamed from: j */
        private C4653r m19396j(long j) {
            return new C4653r.C4655b().m11920i(this.f9518b).m11921h(j).m11923f(C2254j0.this.f9501k).m11927b(6).m11924e(C2254j0.f9477a).m11928a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m19395k(long j, long j2) {
            this.f9523g.f9055a = j;
            this.f9526j = j2;
            this.f9525i = true;
            this.f9530n = false;
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
        /* renamed from: a */
        public void mo12109a() {
            int i = 0;
            while (i == 0 && !this.f9524h) {
                try {
                    long j = this.f9523g.f9055a;
                    C4653r m19396j = m19396j(j);
                    this.f9527k = m19396j;
                    long mo7986a = this.f9519c.mo7986a(m19396j);
                    this.f9528l = mo7986a;
                    if (mo7986a != -1) {
                        this.f9528l = mo7986a + j;
                    }
                    C2254j0.this.f9510t = C2157b.m19618n(this.f9519c.mo7985j());
                    AbstractC4609k abstractC4609k = this.f9519c;
                    if (C2254j0.this.f9510t != null && C2254j0.this.f9510t.f9280f != -1) {
                        abstractC4609k = new C2299v(this.f9519c, C2254j0.this.f9510t.f9280f, this);
                        AbstractC1891b0 m19431K = C2254j0.this.m19431K();
                        this.f9529m = m19431K;
                        m19431K.mo12790e(C2254j0.f9478b);
                    }
                    long j2 = j;
                    this.f9520d.mo19357a(abstractC4609k, this.f9518b, this.f9519c.mo7985j(), j, this.f9528l, this.f9521e);
                    if (C2254j0.this.f9510t != null) {
                        this.f9520d.mo19353e();
                    }
                    if (this.f9525i) {
                        this.f9520d.mo19355c(j2, this.f9526j);
                        this.f9525i = false;
                    }
                    while (true) {
                        long j3 = j2;
                        while (i == 0 && !this.f9524h) {
                            try {
                                this.f9522f.m18515a();
                                i = this.f9520d.mo19356b(this.f9523g);
                                j2 = this.f9520d.mo19354d();
                                if (j2 > C2254j0.this.f9502l + j3) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f9522f.m18514b();
                        C2254j0.this.f9508r.post(C2254j0.this.f9507q);
                    }
                    if (i == 1) {
                        i = 0;
                    } else if (this.f9520d.mo19354d() != -1) {
                        this.f9523g.f9055a = this.f9520d.mo19354d();
                    }
                    C2500p0.m18386m(this.f9519c);
                } catch (Throwable th) {
                    if (i != 1 && this.f9520d.mo19354d() != -1) {
                        this.f9523g.f9055a = this.f9520d.mo19354d();
                    }
                    C2500p0.m18386m(this.f9519c);
                    throw th;
                }
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.C2299v.AbstractC2300a
        /* renamed from: b */
        public void mo19254b(C2461b0 c2461b0) {
            long max = !this.f9530n ? this.f9526j : Math.max(C2254j0.this.m19432J(), this.f9526j);
            int m18614a = c2461b0.m18614a();
            AbstractC1891b0 abstractC1891b0 = (AbstractC1891b0) C2469f.m18567e(this.f9529m);
            abstractC1891b0.mo12791c(c2461b0, m18614a);
            abstractC1891b0.mo12785d(max, 1, m18614a, 0, null);
            this.f9530n = true;
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
        /* renamed from: c */
        public void mo12107c() {
            this.f9524h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.m2.j0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2256b {
        /* renamed from: g */
        void mo19378g(long j, boolean z, boolean z2);
    }

    /* renamed from: c.j.a.a.m2.j0$c */
    /* loaded from: classes.dex */
    private final class C2257c implements AbstractC2273n0 {

        /* renamed from: a */
        private final int f9532a;

        public C2257c(int i) {
            this.f9532a = i;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        /* renamed from: a */
        public void mo12854a() {
            C2254j0.this.m19419W(this.f9532a);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        /* renamed from: f */
        public int mo12850f(C2550w0 c2550w0, C1790f c1790f, boolean z) {
            return C2254j0.this.m19414b0(this.f9532a, c2550w0, c1790f, z);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        /* renamed from: i */
        public int mo12849i(long j) {
            return C2254j0.this.m19410f0(this.f9532a, j);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        public boolean isReady() {
            return C2254j0.this.m19429M(this.f9532a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.m2.j0$d */
    /* loaded from: classes.dex */
    public static final class C2258d {

        /* renamed from: a */
        public final int f9534a;

        /* renamed from: b */
        public final boolean f9535b;

        public C2258d(int i, boolean z) {
            this.f9534a = i;
            this.f9535b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2258d.class != obj.getClass()) {
                return false;
            }
            C2258d c2258d = (C2258d) obj;
            return this.f9534a == c2258d.f9534a && this.f9535b == c2258d.f9535b;
        }

        public int hashCode() {
            return (this.f9534a * 31) + (this.f9535b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.m2.j0$e */
    /* loaded from: classes.dex */
    public static final class C2259e {

        /* renamed from: a */
        public final C2289s0 f9536a;

        /* renamed from: b */
        public final boolean[] f9537b;

        /* renamed from: c */
        public final boolean[] f9538c;

        /* renamed from: d */
        public final boolean[] f9539d;

        public C2259e(C2289s0 c2289s0, boolean[] zArr) {
            this.f9536a = c2289s0;
            this.f9537b = zArr;
            int i = c2289s0.f9668b;
            this.f9538c = new boolean[i];
            this.f9539d = new boolean[i];
        }
    }

    public C2254j0(Uri uri, AbstractC4649o abstractC4649o, AbstractC2062o abstractC2062o, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a, AbstractC4582e0 abstractC4582e0, AbstractC2246g0.C2247a c2247a, AbstractC2256b abstractC2256b, AbstractC4584f abstractC4584f, String str, int i) {
        this.f9493c = uri;
        this.f9494d = abstractC4649o;
        this.f9495e = abstractC1871y;
        this.f9498h = c1868a;
        this.f9496f = abstractC4582e0;
        this.f9497g = c2247a;
        this.f9499i = abstractC2256b;
        this.f9500j = abstractC4584f;
        this.f9501k = str;
        this.f9502l = i;
        this.f9504n = new C2267m(abstractC2062o);
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    /* renamed from: E */
    private void m19437E() {
        C2469f.m18566f(this.f9514x);
        C2469f.m18567e(this.f9516z);
        C2469f.m18567e(this.f9479A);
    }

    /* renamed from: F */
    private boolean m19436F(C2255a c2255a, int i) {
        AbstractC2084y abstractC2084y;
        if (this.f9486J != -1 || ((abstractC2084y = this.f9479A) != null && abstractC2084y.mo19888i() != -9223372036854775807L)) {
            this.f9490N = i;
            return true;
        }
        if (this.f9514x && !m19408h0()) {
            this.f9489M = true;
            return false;
        }
        this.f9484H = this.f9514x;
        this.f9487K = 0L;
        this.f9490N = 0;
        for (C2268m0 c2268m0 : this.f9511u) {
            c2268m0.m19333T();
        }
        c2255a.m19395k(0L, 0L);
        return true;
    }

    /* renamed from: G */
    private void m19435G(C2255a c2255a) {
        if (this.f9486J == -1) {
            this.f9486J = c2255a.f9528l;
        }
    }

    /* renamed from: H */
    private static Map<String, String> m19434H() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", SdkVersion.MINI_VERSION);
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: I */
    private int m19433I() {
        int i = 0;
        for (C2268m0 c2268m0 : this.f9511u) {
            i += c2268m0.m19347F();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public long m19432J() {
        long j = Long.MIN_VALUE;
        for (C2268m0 c2268m0 : this.f9511u) {
            j = Math.max(j, c2268m0.m19304y());
        }
        return j;
    }

    /* renamed from: L */
    private boolean m19430L() {
        return this.f9488L != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void m19426P() {
        if (!this.f9492P) {
            ((AbstractC2233b0.AbstractC2234a) C2469f.m18567e(this.f9509s)).mo12627i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m19423S() {
        if (this.f9492P || this.f9514x || !this.f9513w || this.f9479A == null) {
            return;
        }
        for (C2268m0 c2268m0 : this.f9511u) {
            if (c2268m0.m19348E() == null) {
                return;
            }
        }
        this.f9505o.m18514b();
        int length = this.f9511u.length;
        C2286r0[] c2286r0Arr = new C2286r0[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            C2545v0 c2545v0 = (C2545v0) C2469f.m18567e(this.f9511u[i].m19348E());
            String str = c2545v0.f10696l;
            boolean m18279p = C2512x.m18279p(str);
            boolean z = m18279p || C2512x.m18276s(str);
            zArr[i] = z;
            this.f9515y = z | this.f9515y;
            C2157b c2157b = this.f9510t;
            if (c2157b != null) {
                if (m18279p || this.f9512v[i].f9535b) {
                    C2134a c2134a = c2545v0.f10694j;
                    c2545v0 = c2545v0.m18052n().m18026X(c2134a == null ? new C2134a(c2157b) : c2134a.m19644n(c2157b)).m18045E();
                }
                if (m18279p && c2545v0.f10690f == -1 && c2545v0.f10691g == -1 && c2157b.f9275a != -1) {
                    c2545v0 = c2545v0.m18052n().m18043G(c2157b.f9275a).m18045E();
                }
            }
            c2286r0Arr[i] = new C2286r0(c2545v0.m18057C(this.f9495e.mo20621b(c2545v0)));
        }
        this.f9516z = new C2259e(new C2289s0(c2286r0Arr), zArr);
        this.f9514x = true;
        ((AbstractC2233b0.AbstractC2234a) C2469f.m18567e(this.f9509s)).mo18110k(this);
    }

    /* renamed from: T */
    private void m19422T(int i) {
        m19437E();
        C2259e c2259e = this.f9516z;
        boolean[] zArr = c2259e.f9539d;
        if (!zArr[i]) {
            C2545v0 m19271n = c2259e.f9536a.m19265n(i).m19271n(0);
            this.f9497g.m19465c(C2512x.m18283l(m19271n.f10696l), m19271n, 0, null, this.f9487K);
            zArr[i] = true;
        }
    }

    /* renamed from: U */
    private void m19421U(int i) {
        m19437E();
        boolean[] zArr = this.f9516z.f9537b;
        if (!this.f9489M || !zArr[i]) {
            return;
        }
        if (this.f9511u[i].m19343J(false)) {
            return;
        }
        this.f9488L = 0L;
        this.f9489M = false;
        this.f9484H = true;
        this.f9487K = 0L;
        this.f9490N = 0;
        for (C2268m0 c2268m0 : this.f9511u) {
            c2268m0.m19333T();
        }
        ((AbstractC2233b0.AbstractC2234a) C2469f.m18567e(this.f9509s)).mo12627i(this);
    }

    /* renamed from: a0 */
    private AbstractC1891b0 m19415a0(C2258d c2258d) {
        int length = this.f9511u.length;
        for (int i = 0; i < length; i++) {
            if (c2258d.equals(this.f9512v[i])) {
                return this.f9511u[i];
            }
        }
        C2268m0 m19318j = C2268m0.m19318j(this.f9500j, this.f9508r.getLooper(), this.f9495e, this.f9498h);
        m19318j.m19325b0(this);
        int i2 = length + 1;
        C2258d[] c2258dArr = (C2258d[]) Arrays.copyOf(this.f9512v, i2);
        c2258dArr[length] = c2258d;
        this.f9512v = (C2258d[]) C2500p0.m18392j(c2258dArr);
        C2268m0[] c2268m0Arr = (C2268m0[]) Arrays.copyOf(this.f9511u, i2);
        c2268m0Arr[length] = m19318j;
        this.f9511u = (C2268m0[]) C2500p0.m18392j(c2268m0Arr);
        return m19318j;
    }

    /* renamed from: d0 */
    private boolean m19412d0(boolean[] zArr, long j) {
        int length = this.f9511u.length;
        for (int i = 0; i < length; i++) {
            if (!this.f9511u[i].m19329X(j, false) && (zArr[i] || !this.f9515y)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public void m19424R(AbstractC2084y abstractC2084y) {
        this.f9479A = this.f9510t == null ? abstractC2084y : new AbstractC2084y.C2086b(-9223372036854775807L);
        this.f9480B = abstractC2084y.mo19888i();
        int i = 1;
        boolean z = this.f9486J == -1 && abstractC2084y.mo19888i() == -9223372036854775807L;
        this.f9481C = z;
        if (z) {
            i = 7;
        }
        this.f9482D = i;
        this.f9499i.mo19378g(this.f9480B, abstractC2084y.mo19890f(), this.f9481C);
        if (!this.f9514x) {
            m19423S();
        }
    }

    /* renamed from: g0 */
    private void m19409g0() {
        C2255a c2255a = new C2255a(this.f9493c, this.f9494d, this.f9504n, this, this.f9505o);
        if (this.f9514x) {
            C2469f.m18566f(m19430L());
            long j = this.f9480B;
            if (j != -9223372036854775807L && this.f9488L > j) {
                this.f9491O = true;
                this.f9488L = -9223372036854775807L;
                return;
            }
            c2255a.m19395k(((AbstractC2084y) C2469f.m18567e(this.f9479A)).mo19889h(this.f9488L).f9056a.f9062c, this.f9488L);
            for (C2268m0 c2268m0 : this.f9511u) {
                c2268m0.m19327Z(this.f9488L);
            }
            this.f9488L = -9223372036854775807L;
        }
        this.f9490N = m19433I();
        this.f9497g.m19473A(new C2321w(c2255a.f9517a, c2255a.f9527k, this.f9503m.m12132n(c2255a, this, this.f9496f.mo11858d(this.f9482D))), 1, -1, null, 0, null, c2255a.f9526j, this.f9480B);
    }

    /* renamed from: h0 */
    private boolean m19408h0() {
        return this.f9484H || m19430L();
    }

    /* renamed from: K */
    AbstractC1891b0 m19431K() {
        return m19415a0(new C2258d(0, true));
    }

    /* renamed from: M */
    boolean m19429M(int i) {
        return !m19408h0() && this.f9511u[i].m19343J(this.f9491O);
    }

    /* renamed from: V */
    void m19420V() {
        this.f9503m.m12135k(this.f9496f.mo11858d(this.f9482D));
    }

    /* renamed from: W */
    void m19419W(int i) {
        this.f9511u[i].m19341L();
        m19420V();
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: X */
    public void mo12131k(C2255a c2255a, long j, long j2, boolean z) {
        C4608j0 c4608j0 = c2255a.f9519c;
        C2321w c2321w = new C2321w(c2255a.f9517a, c2255a.f9527k, c4608j0.m12097q(), c4608j0.m12096r(), j, j2, c4608j0.m12098p());
        this.f9496f.mo11860b(c2255a.f9517a);
        this.f9497g.m19450r(c2321w, 1, -1, null, 0, null, c2255a.f9526j, this.f9480B);
        if (!z) {
            m19435G(c2255a);
            for (C2268m0 c2268m0 : this.f9511u) {
                c2268m0.m19333T();
            }
            if (this.f9485I <= 0) {
                return;
            }
            ((AbstractC2233b0.AbstractC2234a) C2469f.m18567e(this.f9509s)).mo12627i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: Y */
    public void mo12130l(C2255a c2255a, long j, long j2) {
        AbstractC2084y abstractC2084y;
        if (this.f9480B == -9223372036854775807L && (abstractC2084y = this.f9479A) != null) {
            boolean mo19890f = abstractC2084y.mo19890f();
            long m19432J = m19432J();
            long j3 = m19432J == Long.MIN_VALUE ? 0L : m19432J + 10000;
            this.f9480B = j3;
            this.f9499i.mo19378g(j3, mo19890f, this.f9481C);
        }
        C4608j0 c4608j0 = c2255a.f9519c;
        C2321w c2321w = new C2321w(c2255a.f9517a, c2255a.f9527k, c4608j0.m12097q(), c4608j0.m12096r(), j, j2, c4608j0.m12098p());
        this.f9496f.mo11860b(c2255a.f9517a);
        this.f9497g.m19447u(c2321w, 1, -1, null, 0, null, c2255a.f9526j, this.f9480B);
        m19435G(c2255a);
        this.f9491O = true;
        ((AbstractC2233b0.AbstractC2234a) C2469f.m18567e(this.f9509s)).mo12627i(this);
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: Z */
    public C4585f0.C4588c mo12129t(C2255a c2255a, long j, long j2, IOException iOException, int i) {
        boolean z;
        C2255a c2255a2;
        C4585f0.C4588c m12138h;
        m19435G(c2255a);
        C4608j0 c4608j0 = c2255a.f9519c;
        C2321w c2321w = new C2321w(c2255a.f9517a, c2255a.f9527k, c4608j0.m12097q(), c4608j0.m12096r(), j, j2, c4608j0.m12098p());
        long mo11861a = this.f9496f.mo11861a(new AbstractC4582e0.C4583a(c2321w, new C2231a0(1, -1, null, 0, null, C1880i0.m20605d(c2255a.f9526j), C1880i0.m20605d(this.f9480B)), iOException, i));
        if (mo11861a == -9223372036854775807L) {
            m12138h = C4585f0.f17536d;
        } else {
            int m19433I = m19433I();
            if (m19433I > this.f9490N) {
                c2255a2 = c2255a;
                z = true;
            } else {
                z = false;
                c2255a2 = c2255a;
            }
            m12138h = m19436F(c2255a2, m19433I) ? C4585f0.m12138h(z, mo11861a) : C4585f0.f17535c;
        }
        boolean z2 = !m12138h.m12126c();
        this.f9497g.m19445w(c2321w, 1, -1, null, 0, null, c2255a.f9526j, this.f9480B, iOException, z2);
        if (z2) {
            this.f9496f.mo11860b(c2255a.f9517a);
        }
        return m12138h;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.C2268m0.AbstractC2270b
    /* renamed from: a */
    public void mo12822a(C2545v0 c2545v0) {
        this.f9508r.post(this.f9506p);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public long mo12634b() {
        if (this.f9485I == 0) {
            return Long.MIN_VALUE;
        }
        return mo12629g();
    }

    /* renamed from: b0 */
    int m19414b0(int i, C2550w0 c2550w0, C1790f c1790f, boolean z) {
        if (m19408h0()) {
            return -3;
        }
        m19422T(i);
        int m19336Q = this.f9511u[i].m19336Q(c2550w0, c1790f, z, this.f9491O);
        if (m19336Q == -3) {
            m19421U(i);
        }
        return m19336Q;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        if (this.f9491O || this.f9503m.m12137i() || this.f9489M) {
            return false;
        }
        if (this.f9514x && this.f9485I == 0) {
            return false;
        }
        boolean m18512d = this.f9505o.m18512d();
        if (this.f9503m.m12136j()) {
            return m18512d;
        }
        m19409g0();
        return true;
    }

    /* renamed from: c0 */
    public void m19413c0() {
        if (this.f9514x) {
            for (C2268m0 c2268m0 : this.f9511u) {
                c2268m0.m19337P();
            }
        }
        this.f9503m.m12133m(this);
        this.f9508r.removeCallbacksAndMessages(null);
        this.f9509s = null;
        this.f9492P = true;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        return this.f9503m.m12136j() && this.f9505o.m18513c();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: e */
    public long mo12631e(long j, C2548v1 c2548v1) {
        m19437E();
        if (!this.f9479A.mo19890f()) {
            return 0L;
        }
        AbstractC2084y.C2085a mo19889h = this.f9479A.mo19889h(j);
        return c2548v1.m17987a(j, mo19889h.f9056a.f9061b, mo19889h.f9057b.f9061b);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: f */
    public AbstractC1891b0 mo12816f(int i, int i2) {
        return m19415a0(new C2258d(i, false));
    }

    /* renamed from: f0 */
    int m19410f0(int i, long j) {
        if (m19408h0()) {
            return 0;
        }
        m19422T(i);
        C2268m0 c2268m0 = this.f9511u[i];
        int m19349D = c2268m0.m19349D(j, this.f9491O);
        c2268m0.m19324c0(m19349D);
        if (m19349D == 0) {
            m19421U(i);
        }
        return m19349D;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public long mo12629g() {
        long j;
        m19437E();
        boolean[] zArr = this.f9516z.f9537b;
        if (this.f9491O) {
            return Long.MIN_VALUE;
        }
        if (m19430L()) {
            return this.f9488L;
        }
        if (this.f9515y) {
            int length = this.f9511u.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.f9511u[i].m19344I()) {
                    j = Math.min(j, this.f9511u[i].m19304y());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = m19432J();
        }
        return j == Long.MIN_VALUE ? this.f9487K : j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public void mo12628h(long j) {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: i */
    public void mo12812i(final AbstractC2084y abstractC2084y) {
        this.f9508r.post(new Runnable() { // from class: c.j.a.a.m2.i
            @Override // java.lang.Runnable
            public final void run() {
                C2254j0.this.m19424R(abstractC2084y);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4591f
    /* renamed from: j */
    public void mo12119j() {
        for (C2268m0 c2268m0 : this.f9511u) {
            c2268m0.m19335R();
        }
        this.f9504n.release();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: m */
    public void mo12625m() {
        m19420V();
        if (!this.f9491O || this.f9514x) {
            return;
        }
        throw new C1876h1("Loading finished before preparation is complete.");
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: n */
    public long mo12624n(long j) {
        m19437E();
        boolean[] zArr = this.f9516z.f9537b;
        if (!this.f9479A.mo19890f()) {
            j = 0;
        }
        int i = 0;
        this.f9484H = false;
        this.f9487K = j;
        if (m19430L()) {
            this.f9488L = j;
            return j;
        } else if (this.f9482D != 7 && m19412d0(zArr, j)) {
            return j;
        } else {
            this.f9489M = false;
            this.f9488L = j;
            this.f9491O = false;
            if (this.f9503m.m12136j()) {
                C2268m0[] c2268m0Arr = this.f9511u;
                int length = c2268m0Arr.length;
                while (i < length) {
                    c2268m0Arr[i].m19311q();
                    i++;
                }
                this.f9503m.m12140f();
            } else {
                this.f9503m.m12139g();
                C2268m0[] c2268m0Arr2 = this.f9511u;
                int length2 = c2268m0Arr2.length;
                while (i < length2) {
                    c2268m0Arr2[i].m19333T();
                    i++;
                }
            }
            return j;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: o */
    public void mo12804o() {
        this.f9513w = true;
        this.f9508r.post(this.f9506p);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: p */
    public long mo12622p() {
        if (this.f9484H) {
            if (!this.f9491O && m19433I() <= this.f9490N) {
                return -9223372036854775807L;
            }
            this.f9484H = false;
            return this.f9487K;
        }
        return -9223372036854775807L;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: q */
    public void mo12621q(AbstractC2233b0.AbstractC2234a abstractC2234a, long j) {
        this.f9509s = abstractC2234a;
        this.f9505o.m18512d();
        m19409g0();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: r */
    public long mo12620r(AbstractC2441h[] abstractC2441hArr, boolean[] zArr, AbstractC2273n0[] abstractC2273n0Arr, boolean[] zArr2, long j) {
        m19437E();
        C2259e c2259e = this.f9516z;
        C2289s0 c2289s0 = c2259e.f9536a;
        boolean[] zArr3 = c2259e.f9538c;
        int i = this.f9485I;
        int i2 = 0;
        for (int i3 = 0; i3 < abstractC2441hArr.length; i3++) {
            if (abstractC2273n0Arr[i3] != null && (abstractC2441hArr[i3] == null || !zArr[i3])) {
                int i4 = ((C2257c) abstractC2273n0Arr[i3]).f9532a;
                C2469f.m18566f(zArr3[i4]);
                this.f9485I--;
                zArr3[i4] = false;
                abstractC2273n0Arr[i3] = null;
            }
        }
        boolean z = !this.f9483G ? j != 0 : i == 0;
        for (int i5 = 0; i5 < abstractC2441hArr.length; i5++) {
            if (abstractC2273n0Arr[i5] == null && abstractC2441hArr[i5] != null) {
                AbstractC2441h abstractC2441h = abstractC2441hArr[i5];
                C2469f.m18566f(abstractC2441h.length() == 1);
                C2469f.m18566f(abstractC2441h.mo18674i(0) == 0);
                int m19267C = c2289s0.m19267C(abstractC2441h.mo18676a());
                C2469f.m18566f(!zArr3[m19267C]);
                this.f9485I++;
                zArr3[m19267C] = true;
                abstractC2273n0Arr[i5] = new C2257c(m19267C);
                zArr2[i5] = true;
                if (!z) {
                    C2268m0 c2268m0 = this.f9511u[m19267C];
                    z = !c2268m0.m19329X(j, true) && c2268m0.m19351B() != 0;
                }
            }
        }
        if (this.f9485I == 0) {
            this.f9489M = false;
            this.f9484H = false;
            if (this.f9503m.m12136j()) {
                C2268m0[] c2268m0Arr = this.f9511u;
                int length = c2268m0Arr.length;
                while (i2 < length) {
                    c2268m0Arr[i2].m19311q();
                    i2++;
                }
                this.f9503m.m12140f();
            } else {
                C2268m0[] c2268m0Arr2 = this.f9511u;
                int length2 = c2268m0Arr2.length;
                while (i2 < length2) {
                    c2268m0Arr2[i2].m19333T();
                    i2++;
                }
            }
        } else if (z) {
            j = mo12624n(j);
            while (i2 < abstractC2273n0Arr.length) {
                if (abstractC2273n0Arr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f9483G = true;
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: s */
    public C2289s0 mo12619s() {
        m19437E();
        return this.f9516z.f9536a;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: u */
    public void mo12617u(long j, boolean z) {
        m19437E();
        if (m19430L()) {
            return;
        }
        boolean[] zArr = this.f9516z.f9538c;
        int length = this.f9511u.length;
        for (int i = 0; i < length; i++) {
            this.f9511u[i].m19312p(j, z, zArr[i]);
        }
    }
}
