package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4512f0;
import com.google.android.exoplayer2.upstream.C4535j0;
import com.google.android.exoplayer2.upstream.C4580r;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p146l.C2133b;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.C2244m0;
import p063c.p118i.p119a.p120a.p151m2.C2275v;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2462k;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.m2.j0 */
/* loaded from: classes.dex */
public final class C2230j0 implements AbstractC2209b0, AbstractC1962l, C4512f0.AbstractC4514b<C2231a>, C4512f0.AbstractC4518f, C2244m0.AbstractC2246b {

    /* renamed from: a */
    private static final Map<String, String> f9449a = m18427H();

    /* renamed from: b */
    private static final C2521v0 f9450b = new C2521v0.C2523b().m17024S("icy").m17007e0("application/x-icy").m17038E();

    /* renamed from: A */
    private AbstractC2060y f9451A;

    /* renamed from: C */
    private boolean f9453C;

    /* renamed from: G */
    private boolean f9455G;

    /* renamed from: H */
    private boolean f9456H;

    /* renamed from: I */
    private int f9457I;

    /* renamed from: K */
    private long f9459K;

    /* renamed from: M */
    private boolean f9461M;

    /* renamed from: N */
    private int f9462N;

    /* renamed from: O */
    private boolean f9463O;

    /* renamed from: P */
    private boolean f9464P;

    /* renamed from: c */
    private final Uri f9465c;

    /* renamed from: d */
    private final AbstractC4576o f9466d;

    /* renamed from: e */
    private final AbstractC1847y f9467e;

    /* renamed from: f */
    private final AbstractC4509e0 f9468f;

    /* renamed from: g */
    private final AbstractC2222g0.C2223a f9469g;

    /* renamed from: h */
    private final AbstractC1843w.C1844a f9470h;

    /* renamed from: i */
    private final AbstractC2232b f9471i;

    /* renamed from: j */
    private final AbstractC4511f f9472j;

    /* renamed from: k */
    private final String f9473k;

    /* renamed from: l */
    private final long f9474l;

    /* renamed from: n */
    private final AbstractC2228i0 f9476n;

    /* renamed from: s */
    private AbstractC2209b0.AbstractC2210a f9481s;

    /* renamed from: t */
    private C2133b f9482t;

    /* renamed from: w */
    private boolean f9485w;

    /* renamed from: x */
    private boolean f9486x;

    /* renamed from: y */
    private boolean f9487y;

    /* renamed from: z */
    private C2235e f9488z;

    /* renamed from: m */
    private final C4512f0 f9475m = new C4512f0("Loader:ProgressiveMediaPeriod");

    /* renamed from: o */
    private final C2462k f9477o = new C2462k();

    /* renamed from: p */
    private final Runnable f9478p = new Runnable() { // from class: c.i.a.a.m2.h
        @Override // java.lang.Runnable
        public final void run() {
            C2230j0.this.m18416S();
        }
    };

    /* renamed from: q */
    private final Runnable f9479q = new Runnable() { // from class: c.i.a.a.m2.j
        @Override // java.lang.Runnable
        public final void run() {
            C2230j0.this.m18419P();
        }
    };

    /* renamed from: r */
    private final Handler f9480r = C2476p0.m17359w();

    /* renamed from: v */
    private C2234d[] f9484v = new C2234d[0];

    /* renamed from: u */
    private C2244m0[] f9483u = new C2244m0[0];

    /* renamed from: L */
    private long f9460L = -9223372036854775807L;

    /* renamed from: J */
    private long f9458J = -1;

    /* renamed from: B */
    private long f9452B = -9223372036854775807L;

    /* renamed from: D */
    private int f9454D = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.m2.j0$a */
    /* loaded from: classes.dex */
    public final class C2231a implements C4512f0.AbstractC4517e, C2275v.AbstractC2276a {

        /* renamed from: b */
        private final Uri f9490b;

        /* renamed from: c */
        private final C4535j0 f9491c;

        /* renamed from: d */
        private final AbstractC2228i0 f9492d;

        /* renamed from: e */
        private final AbstractC1962l f9493e;

        /* renamed from: f */
        private final C2462k f9494f;

        /* renamed from: h */
        private volatile boolean f9496h;

        /* renamed from: j */
        private long f9498j;

        /* renamed from: m */
        private AbstractC1867b0 f9501m;

        /* renamed from: n */
        private boolean f9502n;

        /* renamed from: g */
        private final C2059x f9495g = new C2059x();

        /* renamed from: i */
        private boolean f9497i = true;

        /* renamed from: l */
        private long f9500l = -1;

        /* renamed from: a */
        private final long f9489a = C2297w.m18195a();

        /* renamed from: k */
        private C4580r f9499k = m18389j(0);

        public C2231a(Uri uri, AbstractC4576o abstractC4576o, AbstractC2228i0 abstractC2228i0, AbstractC1962l abstractC1962l, C2462k c2462k) {
            this.f9490b = uri;
            this.f9491c = new C4535j0(abstractC4576o);
            this.f9492d = abstractC2228i0;
            this.f9493e = abstractC1962l;
            this.f9494f = c2462k;
        }

        /* renamed from: j */
        private C4580r m18389j(long j) {
            return new C4580r.C4582b().m11010i(this.f9490b).m11011h(j).m11013f(C2230j0.this.f9473k).m11017b(6).m11014e(C2230j0.f9449a).m11018a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m18388k(long j, long j2) {
            this.f9495g.f9027a = j;
            this.f9498j = j2;
            this.f9497i = true;
            this.f9502n = false;
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
        /* renamed from: a */
        public void mo11199a() {
            int i = 0;
            while (i == 0 && !this.f9496h) {
                try {
                    long j = this.f9495g.f9027a;
                    C4580r m18389j = m18389j(j);
                    this.f9499k = m18389j;
                    long mo7225a = this.f9491c.mo7225a(m18389j);
                    this.f9500l = mo7225a;
                    if (mo7225a != -1) {
                        this.f9500l = mo7225a + j;
                    }
                    C2230j0.this.f9482t = C2133b.m18611l(this.f9491c.mo7224j());
                    AbstractC4536k abstractC4536k = this.f9491c;
                    if (C2230j0.this.f9482t != null && C2230j0.this.f9482t.f9252f != -1) {
                        abstractC4536k = new C2275v(this.f9491c, C2230j0.this.f9482t.f9252f, this);
                        AbstractC1867b0 m18424K = C2230j0.this.m18424K();
                        this.f9501m = m18424K;
                        m18424K.mo11880e(C2230j0.f9450b);
                    }
                    long j2 = j;
                    this.f9492d.mo18350a(abstractC4536k, this.f9490b, this.f9491c.mo7224j(), j, this.f9500l, this.f9493e);
                    if (C2230j0.this.f9482t != null) {
                        this.f9492d.mo18346e();
                    }
                    if (this.f9497i) {
                        this.f9492d.mo18348c(j2, this.f9498j);
                        this.f9497i = false;
                    }
                    while (true) {
                        long j3 = j2;
                        while (i == 0 && !this.f9496h) {
                            try {
                                this.f9494f.m17508a();
                                i = this.f9492d.mo18349b(this.f9495g);
                                j2 = this.f9492d.mo18347d();
                                if (j2 > C2230j0.this.f9474l + j3) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f9494f.m17507b();
                        C2230j0.this.f9480r.post(C2230j0.this.f9479q);
                    }
                    if (i == 1) {
                        i = 0;
                    } else if (this.f9492d.mo18347d() != -1) {
                        this.f9495g.f9027a = this.f9492d.mo18347d();
                    }
                    C2476p0.m17379m(this.f9491c);
                } catch (Throwable th) {
                    if (i != 1 && this.f9492d.mo18347d() != -1) {
                        this.f9495g.f9027a = this.f9492d.mo18347d();
                    }
                    C2476p0.m17379m(this.f9491c);
                    throw th;
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.C2275v.AbstractC2276a
        /* renamed from: b */
        public void mo18247b(C2437b0 c2437b0) {
            long max = !this.f9502n ? this.f9498j : Math.max(C2230j0.this.m18425J(), this.f9498j);
            int m17607a = c2437b0.m17607a();
            AbstractC1867b0 abstractC1867b0 = (AbstractC1867b0) C2445f.m17560e(this.f9501m);
            abstractC1867b0.mo11881c(c2437b0, m17607a);
            abstractC1867b0.mo11875d(max, 1, m17607a, 0, null);
            this.f9502n = true;
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
        /* renamed from: c */
        public void mo11197c() {
            this.f9496h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.m2.j0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2232b {
        /* renamed from: g */
        void mo18371g(long j, boolean z, boolean z2);
    }

    /* renamed from: c.i.a.a.m2.j0$c */
    /* loaded from: classes.dex */
    private final class C2233c implements AbstractC2249n0 {

        /* renamed from: a */
        private final int f9504a;

        public C2233c(int i) {
            this.f9504a = i;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: a */
        public void mo11944a() {
            C2230j0.this.m18412W(this.f9504a);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: f */
        public int mo11940f(C2526w0 c2526w0, C1766f c1766f, boolean z) {
            return C2230j0.this.m18407b0(this.f9504a, c2526w0, c1766f, z);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: i */
        public int mo11939i(long j) {
            return C2230j0.this.m18403f0(this.f9504a, j);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        public boolean isReady() {
            return C2230j0.this.m18422M(this.f9504a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.j0$d */
    /* loaded from: classes.dex */
    public static final class C2234d {

        /* renamed from: a */
        public final int f9506a;

        /* renamed from: b */
        public final boolean f9507b;

        public C2234d(int i, boolean z) {
            this.f9506a = i;
            this.f9507b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2234d.class != obj.getClass()) {
                return false;
            }
            C2234d c2234d = (C2234d) obj;
            return this.f9506a == c2234d.f9506a && this.f9507b == c2234d.f9507b;
        }

        public int hashCode() {
            return (this.f9506a * 31) + (this.f9507b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.j0$e */
    /* loaded from: classes.dex */
    public static final class C2235e {

        /* renamed from: a */
        public final C2265s0 f9508a;

        /* renamed from: b */
        public final boolean[] f9509b;

        /* renamed from: c */
        public final boolean[] f9510c;

        /* renamed from: d */
        public final boolean[] f9511d;

        public C2235e(C2265s0 c2265s0, boolean[] zArr) {
            this.f9508a = c2265s0;
            this.f9509b = zArr;
            int i = c2265s0.f9640b;
            this.f9510c = new boolean[i];
            this.f9511d = new boolean[i];
        }
    }

    public C2230j0(Uri uri, AbstractC4576o abstractC4576o, AbstractC2038o abstractC2038o, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a, AbstractC4509e0 abstractC4509e0, AbstractC2222g0.C2223a c2223a, AbstractC2232b abstractC2232b, AbstractC4511f abstractC4511f, String str, int i) {
        this.f9465c = uri;
        this.f9466d = abstractC4576o;
        this.f9467e = abstractC1847y;
        this.f9470h = c1844a;
        this.f9468f = abstractC4509e0;
        this.f9469g = c2223a;
        this.f9471i = abstractC2232b;
        this.f9472j = abstractC4511f;
        this.f9473k = str;
        this.f9474l = i;
        this.f9476n = new C2243m(abstractC2038o);
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    /* renamed from: E */
    private void m18430E() {
        C2445f.m17559f(this.f9486x);
        C2445f.m17560e(this.f9488z);
        C2445f.m17560e(this.f9451A);
    }

    /* renamed from: F */
    private boolean m18429F(C2231a c2231a, int i) {
        AbstractC2060y abstractC2060y;
        if (this.f9458J != -1 || ((abstractC2060y = this.f9451A) != null && abstractC2060y.mo18881i() != -9223372036854775807L)) {
            this.f9462N = i;
            return true;
        }
        if (this.f9486x && !m18401h0()) {
            this.f9461M = true;
            return false;
        }
        this.f9456H = this.f9486x;
        this.f9459K = 0L;
        this.f9462N = 0;
        for (C2244m0 c2244m0 : this.f9483u) {
            c2244m0.m18326T();
        }
        c2231a.m18388k(0L, 0L);
        return true;
    }

    /* renamed from: G */
    private void m18428G(C2231a c2231a) {
        if (this.f9458J == -1) {
            this.f9458J = c2231a.f9500l;
        }
    }

    /* renamed from: H */
    private static Map<String, String> m18427H() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", SdkVersion.MINI_VERSION);
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: I */
    private int m18426I() {
        int i = 0;
        for (C2244m0 c2244m0 : this.f9483u) {
            i += c2244m0.m18340F();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public long m18425J() {
        long j = Long.MIN_VALUE;
        for (C2244m0 c2244m0 : this.f9483u) {
            j = Math.max(j, c2244m0.m18297y());
        }
        return j;
    }

    /* renamed from: L */
    private boolean m18423L() {
        return this.f9460L != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void m18419P() {
        if (!this.f9464P) {
            ((AbstractC2209b0.AbstractC2210a) C2445f.m17560e(this.f9481s)).mo11717i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m18416S() {
        if (this.f9464P || this.f9486x || !this.f9485w || this.f9451A == null) {
            return;
        }
        for (C2244m0 c2244m0 : this.f9483u) {
            if (c2244m0.m18341E() == null) {
                return;
            }
        }
        this.f9477o.m17507b();
        int length = this.f9483u.length;
        C2262r0[] c2262r0Arr = new C2262r0[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            C2521v0 c2521v0 = (C2521v0) C2445f.m17560e(this.f9483u[i].m18341E());
            String str = c2521v0.f10668l;
            boolean m17272p = C2488x.m17272p(str);
            boolean z = m17272p || C2488x.m17269s(str);
            zArr[i] = z;
            this.f9487y = z | this.f9487y;
            C2133b c2133b = this.f9482t;
            if (c2133b != null) {
                if (m17272p || this.f9484v[i].f9507b) {
                    C2110a c2110a = c2521v0.f10666j;
                    c2521v0 = c2521v0.m17045l().m17019X(c2110a == null ? new C2110a(c2133b) : c2110a.m18637l(c2133b)).m17038E();
                }
                if (m17272p && c2521v0.f10662f == -1 && c2521v0.f10663g == -1 && c2133b.f9247a != -1) {
                    c2521v0 = c2521v0.m17045l().m17036G(c2133b.f9247a).m17038E();
                }
            }
            c2262r0Arr[i] = new C2262r0(c2521v0.m17050C(this.f9467e.mo19614b(c2521v0)));
        }
        this.f9488z = new C2235e(new C2265s0(c2262r0Arr), zArr);
        this.f9486x = true;
        ((AbstractC2209b0.AbstractC2210a) C2445f.m17560e(this.f9481s)).mo17103k(this);
    }

    /* renamed from: T */
    private void m18415T(int i) {
        m18430E();
        C2235e c2235e = this.f9488z;
        boolean[] zArr = c2235e.f9511d;
        if (!zArr[i]) {
            C2521v0 m18264l = c2235e.f9508a.m18258l(i).m18264l(0);
            this.f9469g.m18458c(C2488x.m17276l(m18264l.f10668l), m18264l, 0, null, this.f9459K);
            zArr[i] = true;
        }
    }

    /* renamed from: U */
    private void m18414U(int i) {
        m18430E();
        boolean[] zArr = this.f9488z.f9509b;
        if (!this.f9461M || !zArr[i]) {
            return;
        }
        if (this.f9483u[i].m18336J(false)) {
            return;
        }
        this.f9460L = 0L;
        this.f9461M = false;
        this.f9456H = true;
        this.f9459K = 0L;
        this.f9462N = 0;
        for (C2244m0 c2244m0 : this.f9483u) {
            c2244m0.m18326T();
        }
        ((AbstractC2209b0.AbstractC2210a) C2445f.m17560e(this.f9481s)).mo11717i(this);
    }

    /* renamed from: a0 */
    private AbstractC1867b0 m18408a0(C2234d c2234d) {
        int length = this.f9483u.length;
        for (int i = 0; i < length; i++) {
            if (c2234d.equals(this.f9484v[i])) {
                return this.f9483u[i];
            }
        }
        C2244m0 m18311j = C2244m0.m18311j(this.f9472j, this.f9480r.getLooper(), this.f9467e, this.f9470h);
        m18311j.m18318b0(this);
        int i2 = length + 1;
        C2234d[] c2234dArr = (C2234d[]) Arrays.copyOf(this.f9484v, i2);
        c2234dArr[length] = c2234d;
        this.f9484v = (C2234d[]) C2476p0.m17385j(c2234dArr);
        C2244m0[] c2244m0Arr = (C2244m0[]) Arrays.copyOf(this.f9483u, i2);
        c2244m0Arr[length] = m18311j;
        this.f9483u = (C2244m0[]) C2476p0.m17385j(c2244m0Arr);
        return m18311j;
    }

    /* renamed from: d0 */
    private boolean m18405d0(boolean[] zArr, long j) {
        int length = this.f9483u.length;
        for (int i = 0; i < length; i++) {
            if (!this.f9483u[i].m18322X(j, false) && (zArr[i] || !this.f9487y)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public void m18417R(AbstractC2060y abstractC2060y) {
        this.f9451A = this.f9482t == null ? abstractC2060y : new AbstractC2060y.C2062b(-9223372036854775807L);
        this.f9452B = abstractC2060y.mo18881i();
        int i = 1;
        boolean z = this.f9458J == -1 && abstractC2060y.mo18881i() == -9223372036854775807L;
        this.f9453C = z;
        if (z) {
            i = 7;
        }
        this.f9454D = i;
        this.f9471i.mo18371g(this.f9452B, abstractC2060y.mo18883f(), this.f9453C);
        if (!this.f9486x) {
            m18416S();
        }
    }

    /* renamed from: g0 */
    private void m18402g0() {
        C2231a c2231a = new C2231a(this.f9465c, this.f9466d, this.f9476n, this, this.f9477o);
        if (this.f9486x) {
            C2445f.m17559f(m18423L());
            long j = this.f9452B;
            if (j != -9223372036854775807L && this.f9460L > j) {
                this.f9463O = true;
                this.f9460L = -9223372036854775807L;
                return;
            }
            c2231a.m18388k(((AbstractC2060y) C2445f.m17560e(this.f9451A)).mo18882h(this.f9460L).f9028a.f9034c, this.f9460L);
            for (C2244m0 c2244m0 : this.f9483u) {
                c2244m0.m18320Z(this.f9460L);
            }
            this.f9460L = -9223372036854775807L;
        }
        this.f9462N = m18426I();
        this.f9469g.m18466A(new C2297w(c2231a.f9489a, c2231a.f9499k, this.f9475m.m11222n(c2231a, this, this.f9468f.mo10948d(this.f9454D))), 1, -1, null, 0, null, c2231a.f9498j, this.f9452B);
    }

    /* renamed from: h0 */
    private boolean m18401h0() {
        return this.f9456H || m18423L();
    }

    /* renamed from: K */
    AbstractC1867b0 m18424K() {
        return m18408a0(new C2234d(0, true));
    }

    /* renamed from: M */
    boolean m18422M(int i) {
        return !m18401h0() && this.f9483u[i].m18336J(this.f9463O);
    }

    /* renamed from: V */
    void m18413V() {
        this.f9475m.m11225k(this.f9468f.mo10948d(this.f9454D));
    }

    /* renamed from: W */
    void m18412W(int i) {
        this.f9483u[i].m18334L();
        m18413V();
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: X */
    public void mo11221k(C2231a c2231a, long j, long j2, boolean z) {
        C4535j0 c4535j0 = c2231a.f9491c;
        C2297w c2297w = new C2297w(c2231a.f9489a, c2231a.f9499k, c4535j0.m11187q(), c4535j0.m11186r(), j, j2, c4535j0.m11188p());
        this.f9468f.mo10950b(c2231a.f9489a);
        this.f9469g.m18443r(c2297w, 1, -1, null, 0, null, c2231a.f9498j, this.f9452B);
        if (!z) {
            m18428G(c2231a);
            for (C2244m0 c2244m0 : this.f9483u) {
                c2244m0.m18326T();
            }
            if (this.f9457I <= 0) {
                return;
            }
            ((AbstractC2209b0.AbstractC2210a) C2445f.m17560e(this.f9481s)).mo11717i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: Y */
    public void mo11220l(C2231a c2231a, long j, long j2) {
        AbstractC2060y abstractC2060y;
        if (this.f9452B == -9223372036854775807L && (abstractC2060y = this.f9451A) != null) {
            boolean mo18883f = abstractC2060y.mo18883f();
            long m18425J = m18425J();
            long j3 = m18425J == Long.MIN_VALUE ? 0L : m18425J + 10000;
            this.f9452B = j3;
            this.f9471i.mo18371g(j3, mo18883f, this.f9453C);
        }
        C4535j0 c4535j0 = c2231a.f9491c;
        C2297w c2297w = new C2297w(c2231a.f9489a, c2231a.f9499k, c4535j0.m11187q(), c4535j0.m11186r(), j, j2, c4535j0.m11188p());
        this.f9468f.mo10950b(c2231a.f9489a);
        this.f9469g.m18440u(c2297w, 1, -1, null, 0, null, c2231a.f9498j, this.f9452B);
        m18428G(c2231a);
        this.f9463O = true;
        ((AbstractC2209b0.AbstractC2210a) C2445f.m17560e(this.f9481s)).mo11717i(this);
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: Z */
    public C4512f0.C4515c mo11219t(C2231a c2231a, long j, long j2, IOException iOException, int i) {
        boolean z;
        C2231a c2231a2;
        C4512f0.C4515c m11228h;
        m18428G(c2231a);
        C4535j0 c4535j0 = c2231a.f9491c;
        C2297w c2297w = new C2297w(c2231a.f9489a, c2231a.f9499k, c4535j0.m11187q(), c4535j0.m11186r(), j, j2, c4535j0.m11188p());
        long mo10951a = this.f9468f.mo10951a(new AbstractC4509e0.C4510a(c2297w, new C2207a0(1, -1, null, 0, null, C1856i0.m19598d(c2231a.f9498j), C1856i0.m19598d(this.f9452B)), iOException, i));
        if (mo10951a == -9223372036854775807L) {
            m11228h = C4512f0.f17363d;
        } else {
            int m18426I = m18426I();
            if (m18426I > this.f9462N) {
                c2231a2 = c2231a;
                z = true;
            } else {
                z = false;
                c2231a2 = c2231a;
            }
            m11228h = m18429F(c2231a2, m18426I) ? C4512f0.m11228h(z, mo10951a) : C4512f0.f17362c;
        }
        boolean z2 = !m11228h.m11216c();
        this.f9469g.m18438w(c2297w, 1, -1, null, 0, null, c2231a.f9498j, this.f9452B, iOException, z2);
        if (z2) {
            this.f9468f.mo10950b(c2231a.f9489a);
        }
        return m11228h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.C2244m0.AbstractC2246b
    /* renamed from: a */
    public void mo11912a(C2521v0 c2521v0) {
        this.f9480r.post(this.f9478p);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        if (this.f9457I == 0) {
            return Long.MIN_VALUE;
        }
        return mo11719g();
    }

    /* renamed from: b0 */
    int m18407b0(int i, C2526w0 c2526w0, C1766f c1766f, boolean z) {
        if (m18401h0()) {
            return -3;
        }
        m18415T(i);
        int m18329Q = this.f9483u[i].m18329Q(c2526w0, c1766f, z, this.f9463O);
        if (m18329Q == -3) {
            m18414U(i);
        }
        return m18329Q;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        if (this.f9463O || this.f9475m.m11227i() || this.f9461M) {
            return false;
        }
        if (this.f9486x && this.f9457I == 0) {
            return false;
        }
        boolean m17505d = this.f9477o.m17505d();
        if (this.f9475m.m11226j()) {
            return m17505d;
        }
        m18402g0();
        return true;
    }

    /* renamed from: c0 */
    public void m18406c0() {
        if (this.f9486x) {
            for (C2244m0 c2244m0 : this.f9483u) {
                c2244m0.m18330P();
            }
        }
        this.f9475m.m11223m(this);
        this.f9480r.removeCallbacksAndMessages(null);
        this.f9481s = null;
        this.f9464P = true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        return this.f9475m.m11226j() && this.f9477o.m17506c();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: e */
    public long mo11721e(long j, C2524v1 c2524v1) {
        m18430E();
        if (!this.f9451A.mo18883f()) {
            return 0L;
        }
        AbstractC2060y.C2061a mo18882h = this.f9451A.mo18882h(j);
        return c2524v1.m16980a(j, mo18882h.f9028a.f9033b, mo18882h.f9029b.f9033b);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: f */
    public AbstractC1867b0 mo11906f(int i, int i2) {
        return m18408a0(new C2234d(i, false));
    }

    /* renamed from: f0 */
    int m18403f0(int i, long j) {
        if (m18401h0()) {
            return 0;
        }
        m18415T(i);
        C2244m0 c2244m0 = this.f9483u[i];
        int m18342D = c2244m0.m18342D(j, this.f9463O);
        c2244m0.m18317c0(m18342D);
        if (m18342D == 0) {
            m18414U(i);
        }
        return m18342D;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        long j;
        m18430E();
        boolean[] zArr = this.f9488z.f9509b;
        if (this.f9463O) {
            return Long.MIN_VALUE;
        }
        if (m18423L()) {
            return this.f9460L;
        }
        if (this.f9487y) {
            int length = this.f9483u.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.f9483u[i].m18337I()) {
                    j = Math.min(j, this.f9483u[i].m18297y());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = m18425J();
        }
        return j == Long.MIN_VALUE ? this.f9459K : j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: i */
    public void mo11902i(final AbstractC2060y abstractC2060y) {
        this.f9480r.post(new Runnable() { // from class: c.i.a.a.m2.i
            @Override // java.lang.Runnable
            public final void run() {
                C2230j0.this.m18417R(abstractC2060y);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4518f
    /* renamed from: j */
    public void mo11209j() {
        for (C2244m0 c2244m0 : this.f9483u) {
            c2244m0.m18328R();
        }
        this.f9476n.release();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: m */
    public void mo11715m() {
        m18413V();
        if (!this.f9463O || this.f9486x) {
            return;
        }
        throw new C1852h1("Loading finished before preparation is complete.");
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: n */
    public long mo11714n(long j) {
        m18430E();
        boolean[] zArr = this.f9488z.f9509b;
        if (!this.f9451A.mo18883f()) {
            j = 0;
        }
        int i = 0;
        this.f9456H = false;
        this.f9459K = j;
        if (m18423L()) {
            this.f9460L = j;
            return j;
        } else if (this.f9454D != 7 && m18405d0(zArr, j)) {
            return j;
        } else {
            this.f9461M = false;
            this.f9460L = j;
            this.f9463O = false;
            if (this.f9475m.m11226j()) {
                C2244m0[] c2244m0Arr = this.f9483u;
                int length = c2244m0Arr.length;
                while (i < length) {
                    c2244m0Arr[i].m18304q();
                    i++;
                }
                this.f9475m.m11230f();
            } else {
                this.f9475m.m11229g();
                C2244m0[] c2244m0Arr2 = this.f9483u;
                int length2 = c2244m0Arr2.length;
                while (i < length2) {
                    c2244m0Arr2[i].m18326T();
                    i++;
                }
            }
            return j;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: o */
    public void mo11894o() {
        this.f9485w = true;
        this.f9480r.post(this.f9478p);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: p */
    public long mo11712p() {
        if (this.f9456H) {
            if (!this.f9463O && m18426I() <= this.f9462N) {
                return -9223372036854775807L;
            }
            this.f9456H = false;
            return this.f9459K;
        }
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: q */
    public void mo11711q(AbstractC2209b0.AbstractC2210a abstractC2210a, long j) {
        this.f9481s = abstractC2210a;
        this.f9477o.m17505d();
        m18402g0();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: r */
    public long mo11710r(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr2, long j) {
        m18430E();
        C2235e c2235e = this.f9488z;
        C2265s0 c2265s0 = c2235e.f9508a;
        boolean[] zArr3 = c2235e.f9510c;
        int i = this.f9457I;
        int i2 = 0;
        for (int i3 = 0; i3 < abstractC2417hArr.length; i3++) {
            if (abstractC2249n0Arr[i3] != null && (abstractC2417hArr[i3] == null || !zArr[i3])) {
                int i4 = ((C2233c) abstractC2249n0Arr[i3]).f9504a;
                C2445f.m17559f(zArr3[i4]);
                this.f9457I--;
                zArr3[i4] = false;
                abstractC2249n0Arr[i3] = null;
            }
        }
        boolean z = !this.f9455G ? j != 0 : i == 0;
        for (int i5 = 0; i5 < abstractC2417hArr.length; i5++) {
            if (abstractC2249n0Arr[i5] == null && abstractC2417hArr[i5] != null) {
                AbstractC2417h abstractC2417h = abstractC2417hArr[i5];
                C2445f.m17559f(abstractC2417h.length() == 1);
                C2445f.m17559f(abstractC2417h.mo17667i(0) == 0);
                int m18260C = c2265s0.m18260C(abstractC2417h.mo17669a());
                C2445f.m17559f(!zArr3[m18260C]);
                this.f9457I++;
                zArr3[m18260C] = true;
                abstractC2249n0Arr[i5] = new C2233c(m18260C);
                zArr2[i5] = true;
                if (!z) {
                    C2244m0 c2244m0 = this.f9483u[m18260C];
                    z = !c2244m0.m18322X(j, true) && c2244m0.m18344B() != 0;
                }
            }
        }
        if (this.f9457I == 0) {
            this.f9461M = false;
            this.f9456H = false;
            if (this.f9475m.m11226j()) {
                C2244m0[] c2244m0Arr = this.f9483u;
                int length = c2244m0Arr.length;
                while (i2 < length) {
                    c2244m0Arr[i2].m18304q();
                    i2++;
                }
                this.f9475m.m11230f();
            } else {
                C2244m0[] c2244m0Arr2 = this.f9483u;
                int length2 = c2244m0Arr2.length;
                while (i2 < length2) {
                    c2244m0Arr2[i2].m18326T();
                    i2++;
                }
            }
        } else if (z) {
            j = mo11714n(j);
            while (i2 < abstractC2249n0Arr.length) {
                if (abstractC2249n0Arr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f9455G = true;
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: s */
    public C2265s0 mo11709s() {
        m18430E();
        return this.f9488z.f9508a;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: u */
    public void mo11707u(long j, boolean z) {
        m18430E();
        if (m18423L()) {
            return;
        }
        boolean[] zArr = this.f9488z.f9510c;
        int length = this.f9483u.length;
        for (int i = 0; i < length; i++) {
            this.f9483u[i].m18305p(j, z, zArr[i]);
        }
    }
}
