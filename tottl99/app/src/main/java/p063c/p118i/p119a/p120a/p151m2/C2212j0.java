package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4490f0;
import com.google.android.exoplayer2.upstream.C4513j0;
import com.google.android.exoplayer2.upstream.C4558r;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p146l.C2115b;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.C2226m0;
import p063c.p118i.p119a.p120a.p151m2.C2257v;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2444k;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.m2.j0 */
/* loaded from: classes.dex */
public final class C2212j0 implements AbstractC2191b0, AbstractC1944l, C4490f0.AbstractC4492b<C2213a>, C4490f0.AbstractC4496f, C2226m0.AbstractC2228b {

    /* renamed from: a */
    private static final Map<String, String> f9443a = m10549H();

    /* renamed from: b */
    private static final C2503v0 f9444b = new C2503v0.C2505b().mo9064S("icy").mo9076e0("application/x-icy").mo9050E();

    /* renamed from: A */
    private AbstractC2042y f9445A;

    /* renamed from: C */
    private boolean f9447C;

    /* renamed from: G */
    private boolean f9449G;

    /* renamed from: H */
    private boolean f9450H;

    /* renamed from: I */
    private int f9451I;

    /* renamed from: K */
    private long f9453K;

    /* renamed from: M */
    private boolean f9455M;

    /* renamed from: N */
    private int f9456N;

    /* renamed from: O */
    private boolean f9457O;

    /* renamed from: P */
    private boolean f9458P;

    /* renamed from: c */
    private final Uri f9459c;

    /* renamed from: d */
    private final AbstractC4554o f9460d;

    /* renamed from: e */
    private final AbstractC1829y f9461e;

    /* renamed from: f */
    private final AbstractC4487e0 f9462f;

    /* renamed from: g */
    private final AbstractC2204g0.C2205a f9463g;

    /* renamed from: h */
    private final AbstractC1825w.C1826a f9464h;

    /* renamed from: i */
    private final AbstractC2214b f9465i;

    /* renamed from: j */
    private final AbstractC4489f f9466j;

    /* renamed from: k */
    private final String f9467k;

    /* renamed from: l */
    private final long f9468l;

    /* renamed from: n */
    private final AbstractC2210i0 f9470n;

    /* renamed from: s */
    private AbstractC2191b0.AbstractC2192a f9475s;

    /* renamed from: t */
    private C2115b f9476t;

    /* renamed from: w */
    private boolean f9479w;

    /* renamed from: x */
    private boolean f9480x;

    /* renamed from: y */
    private boolean f9481y;

    /* renamed from: z */
    private C2217e f9482z;

    /* renamed from: m */
    private final C4490f0 f9469m = new C4490f0("Loader:ProgressiveMediaPeriod");

    /* renamed from: o */
    private final C2444k f9471o = new C2444k();

    /* renamed from: p */
    private final Runnable f9472p = new Runnable() { // from class: c.i.a.a.m2.h
        @Override // java.lang.Runnable
        public final void run() {
            C2212j0.this.m10556S();
        }
    };

    /* renamed from: q */
    private final Runnable f9473q = new Runnable() { // from class: c.i.a.a.m2.j
        @Override // java.lang.Runnable
        public final void run() {
            C2212j0.this.mo8352P();
        }
    };

    /* renamed from: r */
    private final Handler f9474r = C2458p0.m11990w();

    /* renamed from: v */
    private C2216d[] f9478v = new C2216d[0];

    /* renamed from: u */
    private C2226m0[] f9477u = new C2226m0[0];

    /* renamed from: L */
    private long f9454L = -9223372036854775807L;

    /* renamed from: J */
    private long f9452J = -1;

    /* renamed from: B */
    private long f9446B = -9223372036854775807L;

    /* renamed from: D */
    private int f9448D = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.m2.j0$a */
    /* loaded from: classes.dex */
    public final class C2213a implements C4490f0.AbstractC4495e, C2257v.AbstractC2258a {

        /* renamed from: b */
        private final Uri f9484b;

        /* renamed from: c */
        private final C4513j0 f9485c;

        /* renamed from: d */
        private final AbstractC2210i0 f9486d;

        /* renamed from: e */
        private final AbstractC1944l f9487e;

        /* renamed from: f */
        private final C2444k f9488f;

        /* renamed from: h */
        private volatile boolean f9490h;

        /* renamed from: j */
        private long f9492j;

        /* renamed from: m */
        private AbstractC1849b0 f9495m;

        /* renamed from: n */
        private boolean f9496n;

        /* renamed from: g */
        private final C2041x f9489g = new C2041x();

        /* renamed from: i */
        private boolean f9491i = true;

        /* renamed from: l */
        private long f9494l = -1;

        /* renamed from: a */
        private final long f9483a = C2279w.m10957a();

        /* renamed from: k */
        private C4558r f9493k = m10608j(0);

        public C2213a(Uri uri, AbstractC4554o abstractC4554o, AbstractC2210i0 abstractC2210i0, AbstractC1944l abstractC1944l, C2444k c2444k) {
            this.f9484b = uri;
            this.f9485c = new C4513j0(abstractC4554o);
            this.f9486d = abstractC2210i0;
            this.f9487e = abstractC1944l;
            this.f9488f = c2444k;
        }

        /* renamed from: j */
        private C4558r m10608j(long j) {
            return new C4558r.C4560b().mo15874i(this.f9484b).mo15873h(j).mo15871f(C2212j0.this.f9467k).mo15867b(6).mo15870e(C2212j0.f9443a).mo15866a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m10609k(long j, long j2) {
            this.f9489g.f9021a = j;
            this.f9492j = j2;
            this.f9491i = true;
            this.f9496n = false;
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
        /* renamed from: a */
        public void mo8367a() {
            int i = 0;
            while (i == 0 && !this.f9490h) {
                try {
                    long j = this.f9489g.f9021a;
                    C4558r m10608j = m10608j(j);
                    this.f9493k = m10608j;
                    long mo7588a = this.f9485c.mo7588a(m10608j);
                    this.f9494l = mo7588a;
                    if (mo7588a != -1) {
                        this.f9494l = mo7588a + j;
                    }
                    C2212j0.this.f9476t = C2115b.m10247l(this.f9485c.mo8485j());
                    AbstractC4514k abstractC4514k = this.f9485c;
                    if (C2212j0.this.f9476t != null && C2212j0.this.f9476t.f9246f != -1) {
                        abstractC4514k = new C2257v(this.f9485c, C2212j0.this.f9476t.f9246f, this);
                        AbstractC1849b0 mo8350K = C2212j0.this.mo8350K();
                        this.f9495m = mo8350K;
                        mo8350K.mo7626e(C2212j0.f9444b);
                    }
                    long j2 = j;
                    this.f9486d.mo8343a(abstractC4514k, this.f9484b, this.f9485c.mo8485j(), j, this.f9494l, this.f9487e);
                    if (C2212j0.this.f9476t != null) {
                        this.f9486d.mo8347e();
                    }
                    if (this.f9491i) {
                        this.f9486d.mo8345c(j2, this.f9492j);
                        this.f9491i = false;
                    }
                    while (true) {
                        long j3 = j2;
                        while (i == 0 && !this.f9490h) {
                            try {
                                this.f9488f.mo8931a();
                                i = this.f9486d.mo8344b(this.f9489g);
                                j2 = this.f9486d.mo8346d();
                                if (j2 > C2212j0.this.f9468l + j3) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f9488f.mo8932b();
                        C2212j0.this.f9474r.post(C2212j0.this.f9473q);
                    }
                    if (i == 1) {
                        i = 0;
                    } else if (this.f9486d.mo8346d() != -1) {
                        this.f9489g.f9021a = this.f9486d.mo8346d();
                    }
                    C2458p0.m11970m(this.f9485c);
                } catch (Throwable th) {
                    if (i != 1 && this.f9486d.mo8346d() != -1) {
                        this.f9489g.f9021a = this.f9486d.mo8346d();
                    }
                    C2458p0.m11970m(this.f9485c);
                    throw th;
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.C2257v.AbstractC2258a
        /* renamed from: b */
        public void mo8368b(C2419b0 c2419b0) {
            long max = !this.f9496n ? this.f9492j : Math.max(C2212j0.this.m10551J(), this.f9492j);
            int mo8867a = c2419b0.mo8867a();
            AbstractC1849b0 abstractC1849b0 = (AbstractC1849b0) C2427f.m11766e(this.f9495m);
            abstractC1849b0.mo7624c(c2419b0, mo8867a);
            abstractC1849b0.mo7625d(max, 1, mo8867a, 0, null);
            this.f9496n = true;
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
        /* renamed from: c */
        public void mo8369c() {
            this.f9490h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.m2.j0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2214b {
        /* renamed from: g */
        void mo8370g(long j, boolean z, boolean z2);
    }

    /* renamed from: c.i.a.a.m2.j0$c */
    /* loaded from: classes.dex */
    private final class C2215c implements AbstractC2231n0 {

        /* renamed from: a */
        private final int f9498a;

        public C2215c(int i) {
            this.f9498a = i;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: a */
        public void mo8371a() {
            C2212j0.this.mo8355W(this.f9498a);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: f */
        public int mo8372f(C2508w0 c2508w0, C1748f c1748f, boolean z) {
            return C2212j0.this.mo8360b0(this.f9498a, c2508w0, c1748f, z);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: i */
        public int mo8373i(long j) {
            return C2212j0.this.mo8362f0(this.f9498a, j);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        public boolean isReady() {
            return C2212j0.this.mo8351M(this.f9498a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.j0$d */
    /* loaded from: classes.dex */
    public static final class C2216d {

        /* renamed from: a */
        public final int f9500a;

        /* renamed from: b */
        public final boolean f9501b;

        public C2216d(int i, boolean z) {
            this.f9500a = i;
            this.f9501b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2216d.class != obj.getClass()) {
                return false;
            }
            C2216d c2216d = (C2216d) obj;
            return this.f9500a == c2216d.f9500a && this.f9501b == c2216d.f9501b;
        }

        public int hashCode() {
            return (this.f9500a * 31) + (this.f9501b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.j0$e */
    /* loaded from: classes.dex */
    public static final class C2217e {

        /* renamed from: a */
        public final C2247s0 f9502a;

        /* renamed from: b */
        public final boolean[] f9503b;

        /* renamed from: c */
        public final boolean[] f9504c;

        /* renamed from: d */
        public final boolean[] f9505d;

        public C2217e(C2247s0 c2247s0, boolean[] zArr) {
            this.f9502a = c2247s0;
            this.f9503b = zArr;
            int i = c2247s0.f9634b;
            this.f9504c = new boolean[i];
            this.f9505d = new boolean[i];
        }
    }

    public C2212j0(Uri uri, AbstractC4554o abstractC4554o, AbstractC2020o abstractC2020o, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a, AbstractC4487e0 abstractC4487e0, AbstractC2204g0.C2205a c2205a, AbstractC2214b abstractC2214b, AbstractC4489f abstractC4489f, String str, int i) {
        this.f9459c = uri;
        this.f9460d = abstractC4554o;
        this.f9461e = abstractC1829y;
        this.f9464h = c1826a;
        this.f9462f = abstractC4487e0;
        this.f9463g = c2205a;
        this.f9465i = abstractC2214b;
        this.f9466j = abstractC4489f;
        this.f9467k = str;
        this.f9468l = i;
        this.f9470n = new C2225m(abstractC2020o);
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    /* renamed from: E */
    private void m10546E() {
        C2427f.m11767f(this.f9480x);
        C2427f.m11766e(this.f9482z);
        C2427f.m11766e(this.f9445A);
    }

    /* renamed from: F */
    private boolean m10547F(C2213a c2213a, int i) {
        AbstractC2042y abstractC2042y;
        if (this.f9452J != -1 || ((abstractC2042y = this.f9445A) != null && abstractC2042y.mo7617i() != -9223372036854775807L)) {
            this.f9456N = i;
            return true;
        }
        if (this.f9480x && !m10563h0()) {
            this.f9455M = true;
            return false;
        }
        this.f9450H = this.f9480x;
        this.f9453K = 0L;
        this.f9456N = 0;
        for (C2226m0 c2226m0 : this.f9477u) {
            c2226m0.mo8412T();
        }
        c2213a.m10609k(0L, 0L);
        return true;
    }

    /* renamed from: G */
    private void m10548G(C2213a c2213a) {
        if (this.f9452J == -1) {
            this.f9452J = c2213a.f9494l;
        }
    }

    /* renamed from: H */
    private static Map<String, String> m10549H() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", SdkVersion.MINI_VERSION);
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: I */
    private int m10550I() {
        int i = 0;
        for (C2226m0 c2226m0 : this.f9477u) {
            i += c2226m0.mo8403F();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public long m10551J() {
        long j = Long.MIN_VALUE;
        for (C2226m0 c2226m0 : this.f9477u) {
            j = Math.max(j, c2226m0.mo8430y());
        }
        return j;
    }

    /* renamed from: L */
    private boolean m10552L() {
        return this.f9454L != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void mo8352P() {
        if (!this.f9458P) {
            ((AbstractC2191b0.AbstractC2192a) C2427f.m11766e(this.f9475s)).mo8433i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m10556S() {
        if (this.f9458P || this.f9480x || !this.f9479w || this.f9445A == null) {
            return;
        }
        for (C2226m0 c2226m0 : this.f9477u) {
            if (c2226m0.mo8402E() == null) {
                return;
            }
        }
        this.f9471o.mo8932b();
        int length = this.f9477u.length;
        C2244r0[] c2244r0Arr = new C2244r0[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            C2503v0 c2503v0 = (C2503v0) C2427f.m11766e(this.f9477u[i].mo8402E());
            String str = c2503v0.f10662l;
            boolean m12078p = C2470x.m12078p(str);
            boolean z = m12078p || C2470x.m12081s(str);
            zArr[i] = z;
            this.f9481y = z | this.f9481y;
            C2115b c2115b = this.f9476t;
            if (c2115b != null) {
                if (m12078p || this.f9478v[i].f9501b) {
                    C2092a c2092a = c2503v0.f10660j;
                    c2503v0 = c2503v0.mo9043l().mo9069X(c2092a == null ? new C2092a(c2115b) : c2092a.mo7974l(c2115b)).mo9050E();
                }
                if (m12078p && c2503v0.f10656f == -1 && c2503v0.f10657g == -1 && c2115b.f9241a != -1) {
                    c2503v0 = c2503v0.mo9043l().mo9052G(c2115b.f9241a).mo9050E();
                }
            }
            c2244r0Arr[i] = new C2244r0(c2503v0.mo9036C(this.f9461e.mo7509b(c2503v0)));
        }
        this.f9482z = new C2217e(new C2247s0(c2244r0Arr), zArr);
        this.f9480x = true;
        ((AbstractC2191b0.AbstractC2192a) C2427f.m11766e(this.f9475s)).mo8292k(this);
    }

    /* renamed from: T */
    private void m10557T(int i) {
        m10546E();
        C2217e c2217e = this.f9482z;
        boolean[] zArr = c2217e.f9505d;
        if (!zArr[i]) {
            C2503v0 mo8457l = c2217e.f9502a.mo8468l(i).mo8457l(0);
            this.f9463g.mo8323c(C2470x.m12074l(mo8457l.f10662l), mo8457l, 0, null, this.f9453K);
            zArr[i] = true;
        }
    }

    /* renamed from: U */
    private void m10558U(int i) {
        m10546E();
        boolean[] zArr = this.f9482z.f9503b;
        if (!this.f9455M || !zArr[i]) {
            return;
        }
        if (this.f9477u[i].mo8406J(false)) {
            return;
        }
        this.f9454L = 0L;
        this.f9455M = false;
        this.f9450H = true;
        this.f9453K = 0L;
        this.f9456N = 0;
        for (C2226m0 c2226m0 : this.f9477u) {
            c2226m0.mo8412T();
        }
        ((AbstractC2191b0.AbstractC2192a) C2427f.m11766e(this.f9475s)).mo8433i(this);
    }

    /* renamed from: a0 */
    private AbstractC1849b0 m10559a0(C2216d c2216d) {
        int length = this.f9477u.length;
        for (int i = 0; i < length; i++) {
            if (c2216d.equals(this.f9478v[i])) {
                return this.f9477u[i];
            }
        }
        C2226m0 m10684j = C2226m0.m10684j(this.f9466j, this.f9474r.getLooper(), this.f9461e, this.f9464h);
        m10684j.mo8418b0(this);
        int i2 = length + 1;
        C2216d[] c2216dArr = (C2216d[]) Arrays.copyOf(this.f9478v, i2);
        c2216dArr[length] = c2216d;
        this.f9478v = (C2216d[]) C2458p0.m11964j(c2216dArr);
        C2226m0[] c2226m0Arr = (C2226m0[]) Arrays.copyOf(this.f9477u, i2);
        c2226m0Arr[length] = m10684j;
        this.f9477u = (C2226m0[]) C2458p0.m11964j(c2226m0Arr);
        return m10684j;
    }

    /* renamed from: d0 */
    private boolean m10560d0(boolean[] zArr, long j) {
        int length = this.f9477u.length;
        for (int i = 0; i < length; i++) {
            if (!this.f9477u[i].mo8415X(j, false) && (zArr[i] || !this.f9481y)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public void mo8353R(AbstractC2042y abstractC2042y) {
        this.f9445A = this.f9476t == null ? abstractC2042y : new AbstractC2042y.C2044b(-9223372036854775807L);
        this.f9446B = abstractC2042y.mo7617i();
        int i = 1;
        boolean z = this.f9452J == -1 && abstractC2042y.mo7617i() == -9223372036854775807L;
        this.f9447C = z;
        if (z) {
            i = 7;
        }
        this.f9448D = i;
        this.f9465i.mo8370g(this.f9446B, abstractC2042y.mo7615f(), this.f9447C);
        if (!this.f9480x) {
            m10556S();
        }
    }

    /* renamed from: g0 */
    private void m10562g0() {
        C2213a c2213a = new C2213a(this.f9459c, this.f9460d, this.f9470n, this, this.f9471o);
        if (this.f9480x) {
            C2427f.m11767f(m10552L());
            long j = this.f9446B;
            if (j != -9223372036854775807L && this.f9454L > j) {
                this.f9457O = true;
                this.f9454L = -9223372036854775807L;
                return;
            }
            c2213a.m10609k(((AbstractC2042y) C2427f.m11766e(this.f9445A)).mo7616h(this.f9454L).f9022a.f9028c, this.f9454L);
            for (C2226m0 c2226m0 : this.f9477u) {
                c2226m0.mo8417Z(this.f9454L);
            }
            this.f9454L = -9223372036854775807L;
        }
        this.f9456N = m10550I();
        this.f9463g.mo8316A(new C2279w(c2213a.f9483a, c2213a.f9493k, this.f9469m.mo15733n(c2213a, this, this.f9462f.mo15720d(this.f9448D))), 1, -1, null, 0, null, c2213a.f9492j, this.f9446B);
    }

    /* renamed from: h0 */
    private boolean m10563h0() {
        return this.f9450H || m10552L();
    }

    /* renamed from: K */
    AbstractC1849b0 mo8350K() {
        return m10559a0(new C2216d(0, true));
    }

    /* renamed from: M */
    boolean mo8351M(int i) {
        return !m10563h0() && this.f9477u[i].mo8406J(this.f9457O);
    }

    /* renamed from: V */
    void mo8354V() {
        this.f9469m.mo15730k(this.f9462f.mo15720d(this.f9448D));
    }

    /* renamed from: W */
    void mo8355W(int i) {
        this.f9477u[i].mo8407L();
        mo8354V();
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: X */
    public void mo8364k(C2213a c2213a, long j, long j2, boolean z) {
        C4513j0 c4513j0 = c2213a.f9485c;
        C2279w c2279w = new C2279w(c2213a.f9483a, c2213a.f9493k, c4513j0.mo15758q(), c4513j0.mo15759r(), j, j2, c4513j0.mo15757p());
        this.f9462f.mo15718b(c2213a.f9483a);
        this.f9463g.mo8332r(c2279w, 1, -1, null, 0, null, c2213a.f9492j, this.f9446B);
        if (!z) {
            m10548G(c2213a);
            for (C2226m0 c2226m0 : this.f9477u) {
                c2226m0.mo8412T();
            }
            if (this.f9451I <= 0) {
                return;
            }
            ((AbstractC2191b0.AbstractC2192a) C2427f.m11766e(this.f9475s)).mo8433i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: Y */
    public void mo8365l(C2213a c2213a, long j, long j2) {
        AbstractC2042y abstractC2042y;
        if (this.f9446B == -9223372036854775807L && (abstractC2042y = this.f9445A) != null) {
            boolean mo7615f = abstractC2042y.mo7615f();
            long m10551J = m10551J();
            long j3 = m10551J == Long.MIN_VALUE ? 0L : m10551J + 10000;
            this.f9446B = j3;
            this.f9465i.mo8370g(j3, mo7615f, this.f9447C);
        }
        C4513j0 c4513j0 = c2213a.f9485c;
        C2279w c2279w = new C2279w(c2213a.f9483a, c2213a.f9493k, c4513j0.mo15758q(), c4513j0.mo15759r(), j, j2, c4513j0.mo15757p());
        this.f9462f.mo15718b(c2213a.f9483a);
        this.f9463g.mo8335u(c2279w, 1, -1, null, 0, null, c2213a.f9492j, this.f9446B);
        m10548G(c2213a);
        this.f9457O = true;
        ((AbstractC2191b0.AbstractC2192a) C2427f.m11766e(this.f9475s)).mo8433i(this);
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: Z */
    public C4490f0.C4493c mo8366t(C2213a c2213a, long j, long j2, IOException iOException, int i) {
        boolean z;
        C2213a c2213a2;
        C4490f0.C4493c m19458h;
        m10548G(c2213a);
        C4513j0 c4513j0 = c2213a.f9485c;
        C2279w c2279w = new C2279w(c2213a.f9483a, c2213a.f9493k, c4513j0.mo15758q(), c4513j0.mo15759r(), j, j2, c4513j0.mo15757p());
        long mo15717a = this.f9462f.mo15717a(new AbstractC4487e0.C4488a(c2279w, new C2189a0(1, -1, null, 0, null, C1838i0.m8818d(c2213a.f9492j), C1838i0.m8818d(this.f9446B)), iOException, i));
        if (mo15717a == -9223372036854775807L) {
            m19458h = C4490f0.f17350d;
        } else {
            int m10550I = m10550I();
            if (m10550I > this.f9456N) {
                c2213a2 = c2213a;
                z = true;
            } else {
                z = false;
                c2213a2 = c2213a;
            }
            m19458h = m10547F(c2213a2, m10550I) ? C4490f0.m19458h(z, mo15717a) : C4490f0.f17349c;
        }
        boolean z2 = !m19458h.mo15734c();
        this.f9463g.mo8337w(c2279w, 1, -1, null, 0, null, c2213a.f9492j, this.f9446B, iOException, z2);
        if (z2) {
            this.f9462f.mo15718b(c2213a.f9483a);
        }
        return m19458h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.C2226m0.AbstractC2228b
    /* renamed from: a */
    public void mo8359a(C2503v0 c2503v0) {
        this.f9474r.post(this.f9472p);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        if (this.f9451I == 0) {
            return Long.MIN_VALUE;
        }
        return mo8283g();
    }

    /* renamed from: b0 */
    int mo8360b0(int i, C2508w0 c2508w0, C1748f c1748f, boolean z) {
        if (m10563h0()) {
            return -3;
        }
        m10557T(i);
        int mo8410Q = this.f9477u[i].mo8410Q(c2508w0, c1748f, z, this.f9457O);
        if (mo8410Q == -3) {
            m10558U(i);
        }
        return mo8410Q;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        if (this.f9457O || this.f9469m.mo15728i() || this.f9455M) {
            return false;
        }
        if (this.f9480x && this.f9451I == 0) {
            return false;
        }
        boolean mo8934d = this.f9471o.mo8934d();
        if (this.f9469m.mo15729j()) {
            return mo8934d;
        }
        m10562g0();
        return true;
    }

    /* renamed from: c0 */
    public void mo8361c0() {
        if (this.f9480x) {
            for (C2226m0 c2226m0 : this.f9477u) {
                c2226m0.mo8409P();
            }
        }
        this.f9469m.mo15732m(this);
        this.f9474r.removeCallbacksAndMessages(null);
        this.f9475s = null;
        this.f9458P = true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        return this.f9469m.mo15729j() && this.f9471o.mo8933c();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: e */
    public long mo8282e(long j, C2506v1 c2506v1) {
        m10546E();
        if (!this.f9445A.mo7615f()) {
            return 0L;
        }
        AbstractC2042y.C2043a mo7616h = this.f9445A.mo7616h(j);
        return c2506v1.mo9082a(j, mo7616h.f9022a.f9027b, mo7616h.f9023b.f9027b);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: f */
    public AbstractC1849b0 mo7663f(int i, int i2) {
        return m10559a0(new C2216d(i, false));
    }

    /* renamed from: f0 */
    int mo8362f0(int i, long j) {
        if (m10563h0()) {
            return 0;
        }
        m10557T(i);
        C2226m0 c2226m0 = this.f9477u[i];
        int mo8401D = c2226m0.mo8401D(j, this.f9457O);
        c2226m0.mo8419c0(mo8401D);
        if (mo8401D == 0) {
            m10558U(i);
        }
        return mo8401D;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        long j;
        m10546E();
        boolean[] zArr = this.f9482z.f9503b;
        if (this.f9457O) {
            return Long.MIN_VALUE;
        }
        if (m10552L()) {
            return this.f9454L;
        }
        if (this.f9481y) {
            int length = this.f9477u.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.f9477u[i].mo8405I()) {
                    j = Math.min(j, this.f9477u[i].mo8430y());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = m10551J();
        }
        return j == Long.MIN_VALUE ? this.f9453K : j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: i */
    public void mo7664i(final AbstractC2042y abstractC2042y) {
        this.f9474r.post(new Runnable() { // from class: c.i.a.a.m2.i
            @Override // java.lang.Runnable
            public final void run() {
                C2212j0.this.mo8353R(abstractC2042y);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4496f
    /* renamed from: j */
    public void mo8363j() {
        for (C2226m0 c2226m0 : this.f9477u) {
            c2226m0.mo8411R();
        }
        this.f9470n.release();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: m */
    public void mo8285m() {
        mo8354V();
        if (!this.f9457O || this.f9480x) {
            return;
        }
        throw new C1834h1("Loading finished before preparation is complete.");
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: n */
    public long mo8286n(long j) {
        m10546E();
        boolean[] zArr = this.f9482z.f9503b;
        if (!this.f9445A.mo7615f()) {
            j = 0;
        }
        int i = 0;
        this.f9450H = false;
        this.f9453K = j;
        if (m10552L()) {
            this.f9454L = j;
            return j;
        } else if (this.f9448D != 7 && m10560d0(zArr, j)) {
            return j;
        } else {
            this.f9455M = false;
            this.f9454L = j;
            this.f9457O = false;
            if (this.f9469m.mo15729j()) {
                C2226m0[] c2226m0Arr = this.f9477u;
                int length = c2226m0Arr.length;
                while (i < length) {
                    c2226m0Arr[i].mo8424q();
                    i++;
                }
                this.f9469m.mo15726f();
            } else {
                this.f9469m.mo15727g();
                C2226m0[] c2226m0Arr2 = this.f9477u;
                int length2 = c2226m0Arr2.length;
                while (i < length2) {
                    c2226m0Arr2[i].mo8412T();
                    i++;
                }
            }
            return j;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: o */
    public void mo7665o() {
        this.f9479w = true;
        this.f9474r.post(this.f9472p);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: p */
    public long mo8287p() {
        if (this.f9450H) {
            if (!this.f9457O && m10550I() <= this.f9456N) {
                return -9223372036854775807L;
            }
            this.f9450H = false;
            return this.f9453K;
        }
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: q */
    public void mo8288q(AbstractC2191b0.AbstractC2192a abstractC2192a, long j) {
        this.f9475s = abstractC2192a;
        this.f9471o.mo8934d();
        m10562g0();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: r */
    public long mo8289r(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr2, long j) {
        m10546E();
        C2217e c2217e = this.f9482z;
        C2247s0 c2247s0 = c2217e.f9502a;
        boolean[] zArr3 = c2217e.f9504c;
        int i = this.f9451I;
        int i2 = 0;
        for (int i3 = 0; i3 < abstractC2399hArr.length; i3++) {
            if (abstractC2231n0Arr[i3] != null && (abstractC2399hArr[i3] == null || !zArr[i3])) {
                int i4 = ((C2215c) abstractC2231n0Arr[i3]).f9498a;
                C2427f.m11767f(zArr3[i4]);
                this.f9451I--;
                zArr3[i4] = false;
                abstractC2231n0Arr[i3] = null;
            }
        }
        boolean z = !this.f9449G ? j != 0 : i == 0;
        for (int i5 = 0; i5 < abstractC2399hArr.length; i5++) {
            if (abstractC2231n0Arr[i5] == null && abstractC2399hArr[i5] != null) {
                AbstractC2399h abstractC2399h = abstractC2399hArr[i5];
                C2427f.m11767f(abstractC2399h.length() == 1);
                C2427f.m11767f(abstractC2399h.mo8749i(0) == 0);
                int mo8463C = c2247s0.mo8463C(abstractC2399h.mo8742a());
                C2427f.m11767f(!zArr3[mo8463C]);
                this.f9451I++;
                zArr3[mo8463C] = true;
                abstractC2231n0Arr[i5] = new C2215c(mo8463C);
                zArr2[i5] = true;
                if (!z) {
                    C2226m0 c2226m0 = this.f9477u[mo8463C];
                    z = !c2226m0.mo8415X(j, true) && c2226m0.mo8400B() != 0;
                }
            }
        }
        if (this.f9451I == 0) {
            this.f9455M = false;
            this.f9450H = false;
            if (this.f9469m.mo15729j()) {
                C2226m0[] c2226m0Arr = this.f9477u;
                int length = c2226m0Arr.length;
                while (i2 < length) {
                    c2226m0Arr[i2].mo8424q();
                    i2++;
                }
                this.f9469m.mo15726f();
            } else {
                C2226m0[] c2226m0Arr2 = this.f9477u;
                int length2 = c2226m0Arr2.length;
                while (i2 < length2) {
                    c2226m0Arr2[i2].mo8412T();
                    i2++;
                }
            }
        } else if (z) {
            j = mo8286n(j);
            while (i2 < abstractC2231n0Arr.length) {
                if (abstractC2231n0Arr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f9449G = true;
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: s */
    public C2247s0 mo8290s() {
        m10546E();
        return this.f9482z.f9502a;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: u */
    public void mo8291u(long j, boolean z) {
        m10546E();
        if (m10552L()) {
            return;
        }
        boolean[] zArr = this.f9482z.f9504c;
        int length = this.f9477u.length;
        for (int i = 0; i < length; i++) {
            this.f9477u[i].mo8423p(j, z, zArr[i]);
        }
    }
}
