package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.source.hls.C4388i;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import com.google.android.exoplayer2.upstream.C4585f0;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C1883a0;
import p063c.p120j.p121a.p122a.p131i2.C1927i;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2148a;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2150b;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2182l;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2268m0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2306e;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p186b.C2775v;

/* renamed from: com.google.android.exoplayer2.source.hls.q */
/* loaded from: classes.dex */
public final class C4401q implements C4585f0.AbstractC4587b<AbstractC2306e>, C4585f0.AbstractC4591f, AbstractC2277o0, AbstractC1986l, C2268m0.AbstractC2270b {

    /* renamed from: a */
    private static final Set<Integer> f16444a = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    private int f16445A;

    /* renamed from: B */
    private int f16446B;

    /* renamed from: C */
    private boolean f16447C;

    /* renamed from: D */
    private boolean f16448D;

    /* renamed from: G */
    private int f16449G;

    /* renamed from: H */
    private C2545v0 f16450H;

    /* renamed from: I */
    private C2545v0 f16451I;

    /* renamed from: J */
    private boolean f16452J;

    /* renamed from: K */
    private C2289s0 f16453K;

    /* renamed from: L */
    private Set<C2286r0> f16454L;

    /* renamed from: M */
    private int[] f16455M;

    /* renamed from: N */
    private int f16456N;

    /* renamed from: O */
    private boolean f16457O;

    /* renamed from: R */
    private long f16460R;

    /* renamed from: S */
    private long f16461S;

    /* renamed from: T */
    private boolean f16462T;

    /* renamed from: U */
    private boolean f16463U;

    /* renamed from: V */
    private boolean f16464V;

    /* renamed from: W */
    private boolean f16465W;

    /* renamed from: X */
    private long f16466X;

    /* renamed from: Y */
    private C1860t f16467Y;

    /* renamed from: Z */
    private C4397m f16468Z;

    /* renamed from: b */
    private final int f16469b;

    /* renamed from: c */
    private final AbstractC4403b f16470c;

    /* renamed from: d */
    private final C4388i f16471d;

    /* renamed from: e */
    private final AbstractC4584f f16472e;

    /* renamed from: f */
    private final C2545v0 f16473f;

    /* renamed from: g */
    private final AbstractC1871y f16474g;

    /* renamed from: h */
    private final AbstractC1867w.C1868a f16475h;

    /* renamed from: i */
    private final AbstractC4582e0 f16476i;

    /* renamed from: k */
    private final AbstractC2246g0.C2247a f16478k;

    /* renamed from: l */
    private final int f16479l;

    /* renamed from: n */
    private final ArrayList<C4397m> f16481n;

    /* renamed from: o */
    private final List<C4397m> f16482o;

    /* renamed from: t */
    private final Map<String, C1860t> f16487t;

    /* renamed from: u */
    private AbstractC2306e f16488u;

    /* renamed from: x */
    private Set<Integer> f16491x;

    /* renamed from: y */
    private SparseIntArray f16492y;

    /* renamed from: z */
    private AbstractC1891b0 f16493z;

    /* renamed from: j */
    private final C4585f0 f16477j = new C4585f0("Loader:HlsSampleStreamWrapper");

    /* renamed from: m */
    private final C4388i.C4390b f16480m = new C4388i.C4390b();

    /* renamed from: w */
    private int[] f16490w = new int[0];

    /* renamed from: v */
    private C4405d[] f16489v = new C4405d[0];

    /* renamed from: Q */
    private boolean[] f16459Q = new boolean[0];

    /* renamed from: P */
    private boolean[] f16458P = new boolean[0];

    /* renamed from: s */
    private final ArrayList<C4400p> f16486s = new ArrayList<>();

    /* renamed from: p */
    private final Runnable f16483p = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.b
        {
            C4401q.this = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4401q.this.m12830S();
        }
    };

    /* renamed from: q */
    private final Runnable f16484q = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.a
        {
            C4401q.this = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4401q.this.m12820b0();
        }
    };

    /* renamed from: r */
    private final Handler f16485r = C2500p0.m18366w();

    /* renamed from: com.google.android.exoplayer2.source.hls.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC4403b extends AbstractC2277o0.AbstractC2278a<C4401q> {
        /* renamed from: j */
        void mo12794j(Uri uri);

        void onPrepared();
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.q$c */
    /* loaded from: classes.dex */
    private static class C4404c implements AbstractC1891b0 {

        /* renamed from: a */
        private static final C2545v0 f16494a = new C2545v0.C2547b().m18014e0("application/id3").m18045E();

        /* renamed from: b */
        private static final C2545v0 f16495b = new C2545v0.C2547b().m18014e0("application/x-emsg").m18045E();

        /* renamed from: c */
        private final C2150b f16496c = new C2150b();

        /* renamed from: d */
        private final AbstractC1891b0 f16497d;

        /* renamed from: e */
        private final C2545v0 f16498e;

        /* renamed from: f */
        private C2545v0 f16499f;

        /* renamed from: g */
        private byte[] f16500g;

        /* renamed from: h */
        private int f16501h;

        public C4404c(AbstractC1891b0 abstractC1891b0, int i) {
            C2545v0 c2545v0;
            this.f16497d = abstractC1891b0;
            if (i == 1) {
                c2545v0 = f16494a;
            } else if (i != 3) {
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unknown metadataType: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            } else {
                c2545v0 = f16495b;
            }
            this.f16498e = c2545v0;
            this.f16500g = new byte[0];
            this.f16501h = 0;
        }

        /* renamed from: g */
        private boolean m12788g(C2148a c2148a) {
            C2545v0 mo12780f = c2148a.mo12780f();
            return mo12780f != null && C2500p0.m18408b(this.f16498e.f10696l, mo12780f.f10696l);
        }

        /* renamed from: h */
        private void m12787h(int i) {
            byte[] bArr = this.f16500g;
            if (bArr.length < i) {
                this.f16500g = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        /* renamed from: i */
        private C2461b0 m12786i(int i, int i2) {
            int i3 = this.f16501h - i2;
            C2461b0 c2461b0 = new C2461b0(Arrays.copyOfRange(this.f16500g, i3 - i, i3));
            byte[] bArr = this.f16500g;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f16501h = i2;
            return c2461b0;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: a */
        public int mo12793a(AbstractC4609k abstractC4609k, int i, boolean z, int i2) {
            m12787h(this.f16501h + i);
            int read = abstractC4609k.read(this.f16500g, this.f16501h, i);
            if (read != -1) {
                this.f16501h += read;
                return read;
            } else if (!z) {
                throw new EOFException();
            } else {
                return -1;
            }
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: b */
        public /* synthetic */ int mo12792b(AbstractC4609k abstractC4609k, int i, boolean z) {
            return C1883a0.m20592a(this, abstractC4609k, i, z);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: c */
        public /* synthetic */ void mo12791c(C2461b0 c2461b0, int i) {
            C1883a0.m20591b(this, c2461b0, i);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: d */
        public void mo12785d(long j, int i, int i2, int i3, AbstractC1891b0.C1892a c1892a) {
            C2469f.m18567e(this.f16499f);
            C2461b0 m12786i = m12786i(i2, i3);
            if (!C2500p0.m18408b(this.f16499f.f10696l, this.f16498e.f10696l)) {
                if (!"application/x-emsg".equals(this.f16499f.f10696l)) {
                    String valueOf = String.valueOf(this.f16499f.f10696l);
                    C2509u.m18303h("EmsgUnwrappingTrackOutput", valueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(valueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                }
                C2148a m19627c = this.f16496c.m19627c(m12786i);
                if (!m12788g(m19627c)) {
                    C2509u.m18303h("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f16498e.f10696l, m19627c.mo12780f()));
                    return;
                }
                m12786i = new C2461b0((byte[]) C2469f.m18567e(m19627c.mo12779z()));
            }
            int m18614a = m12786i.m18614a();
            this.f16497d.mo12791c(m12786i, m18614a);
            this.f16497d.mo12785d(j, i, m18614a, i3, c1892a);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: e */
        public void mo12790e(C2545v0 c2545v0) {
            this.f16499f = c2545v0;
            this.f16497d.mo12790e(this.f16498e);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: f */
        public void mo12789f(C2461b0 c2461b0, int i, int i2) {
            m12787h(this.f16501h + i);
            c2461b0.m18605j(this.f16500g, this.f16501h, i);
            this.f16501h += i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.q$d */
    /* loaded from: classes.dex */
    public static final class C4405d extends C2268m0 {

        /* renamed from: J */
        private final Map<String, C1860t> f16502J;

        /* renamed from: K */
        private C1860t f16503K;

        private C4405d(AbstractC4584f abstractC4584f, Looper looper, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a, Map<String, C1860t> map) {
            super(abstractC4584f, looper, abstractC1871y, c1868a);
            this.f16502J = map;
        }

        /* renamed from: f0 */
        private C2134a m12784f0(C2134a c2134a) {
            if (c2134a == null) {
                return null;
            }
            int m19645E = c2134a.m19645E();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= m19645E) {
                    i2 = -1;
                    break;
                }
                C2134a.AbstractC2136b m19646D = c2134a.m19646D(i2);
                if ((m19646D instanceof C2182l) && "com.apple.streaming.transportStreamTimestamp".equals(((C2182l) m19646D).f9322b)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return c2134a;
            }
            if (m19645E == 1) {
                return null;
            }
            C2134a.AbstractC2136b[] abstractC2136bArr = new C2134a.AbstractC2136b[m19645E - 1];
            while (i < m19645E) {
                if (i != i2) {
                    abstractC2136bArr[i < i2 ? i : i - 1] = c2134a.m19646D(i);
                }
                i++;
            }
            return new C2134a(abstractC2136bArr);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.C2268m0, p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: d */
        public void mo12785d(long j, int i, int i2, int i3, AbstractC1891b0.C1892a c1892a) {
            super.mo12785d(j, i, i2, i3, c1892a);
        }

        /* renamed from: g0 */
        public void m12783g0(C1860t c1860t) {
            this.f16503K = c1860t;
            m19345H();
        }

        /* renamed from: h0 */
        public void m12782h0(C4397m c4397m) {
            m19323d0(c4397m.f16404l);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.C2268m0
        /* renamed from: v */
        public C2545v0 mo12781v(C2545v0 c2545v0) {
            C1860t c1860t;
            C1860t c1860t2 = this.f16503K;
            if (c1860t2 == null) {
                c1860t2 = c2545v0.f10699o;
            }
            if (c1860t2 != null && (c1860t = this.f16502J.get(c1860t2.f7946c)) != null) {
                c1860t2 = c1860t;
            }
            C2134a m12784f0 = m12784f0(c2545v0.f10694j);
            if (c1860t2 != c2545v0.f10699o || m12784f0 != c2545v0.f10694j) {
                c2545v0 = c2545v0.m18052n().m18038L(c1860t2).m18026X(m12784f0).m18045E();
            }
            return super.mo12781v(c2545v0);
        }
    }

    public C4401q(int i, AbstractC4403b abstractC4403b, C4388i c4388i, Map<String, C1860t> map, AbstractC4584f abstractC4584f, long j, C2545v0 c2545v0, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a, AbstractC4582e0 abstractC4582e0, AbstractC2246g0.C2247a c2247a, int i2) {
        this.f16469b = i;
        this.f16470c = abstractC4403b;
        this.f16471d = c4388i;
        this.f16487t = map;
        this.f16472e = abstractC4584f;
        this.f16473f = c2545v0;
        this.f16474g = abstractC1871y;
        this.f16475h = c1868a;
        this.f16476i = abstractC4582e0;
        this.f16478k = c2247a;
        this.f16479l = i2;
        Set<Integer> set = f16444a;
        this.f16491x = new HashSet(set.size());
        this.f16492y = new SparseIntArray(set.size());
        ArrayList<C4397m> arrayList = new ArrayList<>();
        this.f16481n = arrayList;
        this.f16482o = Collections.unmodifiableList(arrayList);
        this.f16460R = j;
        this.f16461S = j;
    }

    /* renamed from: A */
    private static C1927i m12848A(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i);
        sb.append(" of type ");
        sb.append(i2);
        C2509u.m18303h("HlsSampleStreamWrapper", sb.toString());
        return new C1927i();
    }

    /* renamed from: B */
    private C2268m0 m12847B(int i, int i2) {
        int length = this.f16489v.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        C4405d c4405d = new C4405d(this.f16472e, this.f16485r.getLooper(), this.f16474g, this.f16475h, this.f16487t);
        if (z) {
            c4405d.m12783g0(this.f16467Y);
        }
        c4405d.m19328Y(this.f16466X);
        C4397m c4397m = this.f16468Z;
        if (c4397m != null) {
            c4405d.m12782h0(c4397m);
        }
        c4405d.m19325b0(this);
        int i3 = length + 1;
        int[] copyOf = Arrays.copyOf(this.f16490w, i3);
        this.f16490w = copyOf;
        copyOf[length] = i;
        this.f16489v = (C4405d[]) C2500p0.m18359z0(this.f16489v, c4405d);
        boolean[] copyOf2 = Arrays.copyOf(this.f16459Q, i3);
        this.f16459Q = copyOf2;
        copyOf2[length] = z;
        this.f16457O = copyOf2[length] | this.f16457O;
        this.f16491x.add(Integer.valueOf(i2));
        this.f16492y.append(i2, length);
        if (m12838K(i2) > m12838K(this.f16445A)) {
            this.f16446B = length;
            this.f16445A = i2;
        }
        this.f16458P = Arrays.copyOf(this.f16458P, i3);
        return c4405d;
    }

    /* renamed from: C */
    private C2289s0 m12846C(C2286r0[] c2286r0Arr) {
        for (int i = 0; i < c2286r0Arr.length; i++) {
            C2286r0 c2286r0 = c2286r0Arr[i];
            C2545v0[] c2545v0Arr = new C2545v0[c2286r0.f9656a];
            for (int i2 = 0; i2 < c2286r0.f9656a; i2++) {
                C2545v0 m19271n = c2286r0.m19271n(i2);
                c2545v0Arr[i2] = m19271n.m18057C(this.f16474g.mo20621b(m19271n));
            }
            c2286r0Arr[i] = new C2286r0(c2545v0Arr);
        }
        return new C2289s0(c2286r0Arr);
    }

    /* renamed from: D */
    private static C2545v0 m12845D(C2545v0 c2545v0, C2545v0 c2545v02, boolean z) {
        String m18291d;
        String str;
        if (c2545v0 == null) {
            return c2545v02;
        }
        int m18283l = C2512x.m18283l(c2545v02.f10696l);
        if (C2500p0.m18446I(c2545v0.f10693i, m18283l) == 1) {
            m18291d = C2500p0.m18444J(c2545v0.f10693i, m18283l);
            str = C2512x.m18288g(m18291d);
        } else {
            m18291d = C2512x.m18291d(c2545v0.f10693i, c2545v02.f10696l);
            str = c2545v02.f10696l;
        }
        C2545v0.C2547b m18033Q = c2545v02.m18052n().m18031S(c2545v0.f10685a).m18029U(c2545v0.f10686b).m18028V(c2545v0.f10687c).m18010g0(c2545v0.f10688d).m18018c0(c2545v0.f10689e).m18043G(z ? c2545v0.f10690f : -1).m18024Z(z ? c2545v0.f10691g : -1).m18041I(m18291d).m18004j0(c2545v0.f10701q).m18033Q(c2545v0.f10702r);
        if (str != null) {
            m18033Q.m18014e0(str);
        }
        int i = c2545v0.f10709y;
        if (i != -1) {
            m18033Q.m18042H(i);
        }
        C2134a c2134a = c2545v0.f10694j;
        if (c2134a != null) {
            C2134a c2134a2 = c2545v02.f10694j;
            if (c2134a2 != null) {
                c2134a = c2134a2.m19647C(c2134a);
            }
            m18033Q.m18026X(c2134a);
        }
        return m18033Q.m18045E();
    }

    /* renamed from: E */
    private void m12844E(int i) {
        C2469f.m18566f(!this.f16477j.m12136j());
        while (true) {
            if (i >= this.f16481n.size()) {
                i = -1;
                break;
            } else if (m12796y(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = m12840I().f9725h;
        C4397m m12843F = m12843F(i);
        if (this.f16481n.isEmpty()) {
            this.f16461S = this.f16460R;
        } else {
            ((C4397m) C2775v.m17142b(this.f16481n)).m12877o();
        }
        this.f16464V = false;
        this.f16478k.m19470D(this.f16445A, m12843F.f9724g, j);
    }

    /* renamed from: F */
    private C4397m m12843F(int i) {
        C4397m c4397m = this.f16481n.get(i);
        ArrayList<C4397m> arrayList = this.f16481n;
        C2500p0.m18447H0(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.f16489v.length; i2++) {
            this.f16489v[i2].m19308t(c4397m.m12879m(i2));
        }
        return c4397m;
    }

    /* renamed from: G */
    private boolean m12842G(C4397m c4397m) {
        int i = c4397m.f16404l;
        int length = this.f16489v.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f16458P[i2] && this.f16489v[i2].m19338O() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: H */
    private static boolean m12841H(C2545v0 c2545v0, C2545v0 c2545v02) {
        String str = c2545v0.f10696l;
        String str2 = c2545v02.f10696l;
        int m18283l = C2512x.m18283l(str);
        if (m18283l != 3) {
            return m18283l == C2512x.m18283l(str2);
        } else if (!C2500p0.m18408b(str, str2)) {
            return false;
        } else {
            return (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || c2545v0.f10682D == c2545v02.f10682D;
        }
    }

    /* renamed from: I */
    private C4397m m12840I() {
        ArrayList<C4397m> arrayList = this.f16481n;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: J */
    private AbstractC1891b0 m12839J(int i, int i2) {
        C2469f.m18571a(f16444a.contains(Integer.valueOf(i2)));
        int i3 = this.f16492y.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.f16491x.add(Integer.valueOf(i2))) {
            this.f16490w[i3] = i;
        }
        return this.f16490w[i3] == i ? this.f16489v[i3] : m12848A(i, i2);
    }

    /* renamed from: K */
    private static int m12838K(int i) {
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: L */
    private void m12837L(C4397m c4397m) {
        C4405d[] c4405dArr;
        this.f16468Z = c4397m;
        this.f16450H = c4397m.f9721d;
        this.f16461S = -9223372036854775807L;
        this.f16481n.add(c4397m);
        AbstractC2758q.C2759a m17211k = AbstractC2758q.m17211k();
        for (C4405d c4405d : this.f16489v) {
            m17211k.m17200d(Integer.valueOf(c4405d.m19347F()));
        }
        c4397m.m12878n(this, m17211k.m17199e());
        for (C4405d c4405d2 : this.f16489v) {
            c4405d2.m12782h0(c4397m);
            if (c4397m.f16407o) {
                c4405d2.m19322e0();
            }
        }
    }

    /* renamed from: M */
    private static boolean m12836M(AbstractC2306e abstractC2306e) {
        return abstractC2306e instanceof C4397m;
    }

    /* renamed from: N */
    private boolean m12835N() {
        return this.f16461S != -9223372036854775807L;
    }

    @EnsuresNonNull({"trackGroupToSampleQueueIndex"})
    @RequiresNonNull({"trackGroups"})
    /* renamed from: R */
    private void m12831R() {
        int i = this.f16453K.f9668b;
        int[] iArr = new int[i];
        this.f16455M = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                C4405d[] c4405dArr = this.f16489v;
                if (i3 >= c4405dArr.length) {
                    break;
                } else if (m12841H((C2545v0) C2469f.m18564h(c4405dArr[i3].m19348E()), this.f16453K.m19265n(i2).m19271n(0))) {
                    this.f16455M[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<C4400p> it = this.f16486s.iterator();
        while (it.hasNext()) {
            it.next().m12853b();
        }
    }

    /* renamed from: S */
    public void m12830S() {
        if (this.f16452J || this.f16455M != null || !this.f16447C) {
            return;
        }
        for (C4405d c4405d : this.f16489v) {
            if (c4405d.m19348E() == null) {
                return;
            }
        }
        if (this.f16453K != null) {
            m12831R();
            return;
        }
        m12797x();
        m12809k0();
        this.f16470c.onPrepared();
    }

    /* renamed from: b0 */
    public void m12820b0() {
        this.f16447C = true;
        m12830S();
    }

    /* renamed from: f0 */
    private void m12815f0() {
        for (C4405d c4405d : this.f16489v) {
            c4405d.m19332U(this.f16462T);
        }
        this.f16462T = false;
    }

    /* renamed from: g0 */
    private boolean m12814g0(long j) {
        int length = this.f16489v.length;
        for (int i = 0; i < length; i++) {
            if (!this.f16489v[i].m19329X(j, false) && (this.f16459Q[i] || !this.f16457O)) {
                return false;
            }
        }
        return true;
    }

    @RequiresNonNull({"trackGroups", "optionalTrackGroups"})
    /* renamed from: k0 */
    private void m12809k0() {
        this.f16448D = true;
    }

    /* renamed from: p0 */
    private void m12802p0(AbstractC2273n0[] abstractC2273n0Arr) {
        this.f16486s.clear();
        for (AbstractC2273n0 abstractC2273n0 : abstractC2273n0Arr) {
            if (abstractC2273n0 != null) {
                this.f16486s.add((C4400p) abstractC2273n0);
            }
        }
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups"})
    /* renamed from: v */
    private void m12799v() {
        C2469f.m18566f(this.f16448D);
        C2469f.m18567e(this.f16453K);
        C2469f.m18567e(this.f16454L);
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups", "trackGroupToSampleQueueIndex"})
    /* renamed from: x */
    private void m12797x() {
        int length = this.f16489v.length;
        boolean z = false;
        int i = 0;
        int i2 = 7;
        int i3 = -1;
        while (true) {
            int i4 = 2;
            if (i >= length) {
                break;
            }
            String str = ((C2545v0) C2469f.m18564h(this.f16489v[i].m19348E())).f10696l;
            if (!C2512x.m18276s(str)) {
                i4 = C2512x.m18279p(str) ? 1 : C2512x.m18277r(str) ? 3 : 7;
            }
            if (m12838K(i4) > m12838K(i2)) {
                i3 = i;
                i2 = i4;
            } else if (i4 == i2 && i3 != -1) {
                i3 = -1;
            }
            i++;
        }
        C2286r0 m12906i = this.f16471d.m12906i();
        int i5 = m12906i.f9656a;
        this.f16456N = -1;
        this.f16455M = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.f16455M[i6] = i6;
        }
        C2286r0[] c2286r0Arr = new C2286r0[length];
        for (int i7 = 0; i7 < length; i7++) {
            C2545v0 c2545v0 = (C2545v0) C2469f.m18564h(this.f16489v[i7].m19348E());
            if (i7 == i3) {
                C2545v0[] c2545v0Arr = new C2545v0[i5];
                if (i5 == 1) {
                    c2545v0Arr[0] = c2545v0.m18053G(m12906i.m19271n(0));
                } else {
                    for (int i8 = 0; i8 < i5; i8++) {
                        c2545v0Arr[i8] = m12845D(m12906i.m19271n(i8), c2545v0, true);
                    }
                }
                c2286r0Arr[i7] = new C2286r0(c2545v0Arr);
                this.f16456N = i7;
            } else {
                c2286r0Arr[i7] = new C2286r0(m12845D((i2 != 2 || !C2512x.m18279p(c2545v0.f10696l)) ? null : this.f16473f, c2545v0, false));
            }
        }
        this.f16453K = m12846C(c2286r0Arr);
        if (this.f16454L == null) {
            z = true;
        }
        C2469f.m18566f(z);
        this.f16454L = Collections.emptySet();
    }

    /* renamed from: y */
    private boolean m12796y(int i) {
        for (int i2 = i; i2 < this.f16481n.size(); i2++) {
            if (this.f16481n.get(i2).f16407o) {
                return false;
            }
        }
        C4397m c4397m = this.f16481n.get(i);
        for (int i3 = 0; i3 < this.f16489v.length; i3++) {
            if (this.f16489v[i3].m19351B() > c4397m.m12879m(i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O */
    public boolean m12834O(int i) {
        return !m12835N() && this.f16489v[i].m19343J(this.f16464V);
    }

    /* renamed from: T */
    public void m12829T() {
        this.f16477j.mo12118a();
        this.f16471d.m12902m();
    }

    /* renamed from: U */
    public void m12828U(int i) {
        m12829T();
        this.f16489v[i].m19341L();
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: V */
    public void mo12131k(AbstractC2306e abstractC2306e, long j, long j2, boolean z) {
        this.f16488u = null;
        C2321w c2321w = new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, abstractC2306e.m19243f(), abstractC2306e.m19244e(), j, j2, abstractC2306e.m19246b());
        this.f16476i.mo11860b(abstractC2306e.f9718a);
        this.f16478k.m19450r(c2321w, abstractC2306e.f9720c, this.f16469b, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h);
        if (!z) {
            if (m12835N() || this.f16449G == 0) {
                m12815f0();
            }
            if (this.f16449G <= 0) {
                return;
            }
            this.f16470c.mo12627i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: W */
    public void mo12130l(AbstractC2306e abstractC2306e, long j, long j2) {
        this.f16488u = null;
        this.f16471d.m12901n(abstractC2306e);
        C2321w c2321w = new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, abstractC2306e.m19243f(), abstractC2306e.m19244e(), j, j2, abstractC2306e.m19246b());
        this.f16476i.mo11860b(abstractC2306e.f9718a);
        this.f16478k.m19447u(c2321w, abstractC2306e.f9720c, this.f16469b, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h);
        if (!this.f16448D) {
            mo12633c(this.f16460R);
        } else {
            this.f16470c.mo12627i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: X */
    public C4585f0.C4588c mo12129t(AbstractC2306e abstractC2306e, long j, long j2, IOException iOException, int i) {
        C4585f0.C4588c m12138h;
        int i2;
        boolean m12836M = m12836M(abstractC2306e);
        if (!m12836M || ((C4397m) abstractC2306e).m12875q() || !(iOException instanceof AbstractC4571c0.C4577f) || !((i2 = ((AbstractC4571c0.C4577f) iOException).f17520c) == 410 || i2 == 404)) {
            long m19246b = abstractC2306e.m19246b();
            C2321w c2321w = new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, abstractC2306e.m19243f(), abstractC2306e.m19244e(), j, j2, m19246b);
            AbstractC4582e0.C4583a c4583a = new AbstractC4582e0.C4583a(c2321w, new C2231a0(abstractC2306e.f9720c, this.f16469b, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, C1880i0.m20605d(abstractC2306e.f9724g), C1880i0.m20605d(abstractC2306e.f9725h)), iOException, i);
            long mo11859c = this.f16476i.mo11859c(c4583a);
            boolean z = false;
            boolean m12903l = mo11859c != -9223372036854775807L ? this.f16471d.m12903l(abstractC2306e, mo11859c) : false;
            if (m12903l) {
                if (m12836M && m19246b == 0) {
                    ArrayList<C4397m> arrayList = this.f16481n;
                    if (arrayList.remove(arrayList.size() - 1) == abstractC2306e) {
                        z = true;
                    }
                    C2469f.m18566f(z);
                    if (this.f16481n.isEmpty()) {
                        this.f16461S = this.f16460R;
                    } else {
                        ((C4397m) C2775v.m17142b(this.f16481n)).m12877o();
                    }
                }
                m12138h = C4585f0.f17535c;
            } else {
                long mo11861a = this.f16476i.mo11861a(c4583a);
                m12138h = mo11861a != -9223372036854775807L ? C4585f0.m12138h(false, mo11861a) : C4585f0.f17536d;
            }
            C4585f0.C4588c c4588c = m12138h;
            boolean z2 = !c4588c.m12126c();
            this.f16478k.m19445w(c2321w, abstractC2306e.f9720c, this.f16469b, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h, iOException, z2);
            if (z2) {
                this.f16488u = null;
                this.f16476i.mo11860b(abstractC2306e.f9718a);
            }
            if (m12903l) {
                if (!this.f16448D) {
                    mo12633c(this.f16460R);
                } else {
                    this.f16470c.mo12627i(this);
                }
            }
            return c4588c;
        }
        return C4585f0.f17533a;
    }

    /* renamed from: Y */
    public void m12824Y() {
        this.f16491x.clear();
    }

    /* renamed from: Z */
    public boolean m12823Z(Uri uri, long j) {
        return this.f16471d.m12900o(uri, j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.C2268m0.AbstractC2270b
    /* renamed from: a */
    public void mo12822a(C2545v0 c2545v0) {
        this.f16485r.post(this.f16483p);
    }

    /* renamed from: a0 */
    public void m12821a0() {
        if (this.f16481n.isEmpty()) {
            return;
        }
        C4397m c4397m = (C4397m) C2775v.m17142b(this.f16481n);
        int m12913b = this.f16471d.m12913b(c4397m);
        if (m12913b == 1) {
            c4397m.m12870v();
        } else if (m12913b != 2 || this.f16464V || !this.f16477j.m12136j()) {
        } else {
            this.f16477j.m12140f();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public long mo12634b() {
        if (m12835N()) {
            return this.f16461S;
        }
        if (!this.f16464V) {
            return m12840I().f9725h;
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        List<C4397m> list;
        long max;
        if (this.f16464V || this.f16477j.m12136j() || this.f16477j.m12137i()) {
            return false;
        }
        if (m12835N()) {
            list = Collections.emptyList();
            max = this.f16461S;
            for (C4405d c4405d : this.f16489v) {
                c4405d.m19327Z(this.f16461S);
            }
        } else {
            list = this.f16482o;
            C4397m m12840I = m12840I();
            max = m12840I.mo12884h() ? m12840I.f9725h : Math.max(this.f16460R, m12840I.f9724g);
        }
        List<C4397m> list2 = list;
        this.f16471d.m12911d(j, max, list2, this.f16448D || !list2.isEmpty(), this.f16480m);
        C4388i.C4390b c4390b = this.f16480m;
        boolean z = c4390b.f16378b;
        AbstractC2306e abstractC2306e = c4390b.f16377a;
        Uri uri = c4390b.f16379c;
        c4390b.m12891a();
        if (z) {
            this.f16461S = -9223372036854775807L;
            this.f16464V = true;
            return true;
        } else if (abstractC2306e == null) {
            if (uri != null) {
                this.f16470c.mo12794j(uri);
            }
            return false;
        } else {
            if (m12836M(abstractC2306e)) {
                m12837L((C4397m) abstractC2306e);
            }
            this.f16488u = abstractC2306e;
            this.f16478k.m19473A(new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, this.f16477j.m12132n(abstractC2306e, this, this.f16476i.mo11858d(abstractC2306e.f9720c))), abstractC2306e.f9720c, this.f16469b, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h);
            return true;
        }
    }

    /* renamed from: c0 */
    public void m12819c0(C2286r0[] c2286r0Arr, int i, int... iArr) {
        this.f16453K = m12846C(c2286r0Arr);
        this.f16454L = new HashSet();
        for (int i2 : iArr) {
            this.f16454L.add(this.f16453K.m19265n(i2));
        }
        this.f16456N = i;
        Handler handler = this.f16485r;
        final AbstractC4403b abstractC4403b = this.f16470c;
        Objects.requireNonNull(abstractC4403b);
        handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.c
            @Override // java.lang.Runnable
            public final void run() {
                abstractC4403b.onPrepared();
            }
        });
        m12809k0();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        return this.f16477j.m12136j();
    }

    /* renamed from: d0 */
    public int m12818d0(int i, C2550w0 c2550w0, C1790f c1790f, boolean z) {
        if (m12835N()) {
            return -3;
        }
        int i2 = 0;
        if (!this.f16481n.isEmpty()) {
            int i3 = 0;
            while (i3 < this.f16481n.size() - 1 && m12842G(this.f16481n.get(i3))) {
                i3++;
            }
            C2500p0.m18447H0(this.f16481n, 0, i3);
            C4397m c4397m = this.f16481n.get(0);
            C2545v0 c2545v0 = c4397m.f9721d;
            if (!c2545v0.equals(this.f16451I)) {
                this.f16478k.m19465c(this.f16469b, c2545v0, c4397m.f9722e, c4397m.f9723f, c4397m.f9724g);
            }
            this.f16451I = c2545v0;
        }
        if (!this.f16481n.isEmpty() && !this.f16481n.get(0).m12875q()) {
            return -3;
        }
        int m19336Q = this.f16489v[i].m19336Q(c2550w0, c1790f, z, this.f16464V);
        if (m19336Q == -5) {
            C2545v0 c2545v02 = (C2545v0) C2469f.m18567e(c2550w0.f10750b);
            if (i == this.f16446B) {
                int m19338O = this.f16489v[i].m19338O();
                while (i2 < this.f16481n.size() && this.f16481n.get(i2).f16404l != m19338O) {
                    i2++;
                }
                c2545v02 = c2545v02.m18053G(i2 < this.f16481n.size() ? this.f16481n.get(i2).f9721d : (C2545v0) C2469f.m18567e(this.f16450H));
            }
            c2550w0.f10750b = c2545v02;
        }
        return m19336Q;
    }

    /* renamed from: e0 */
    public void m12817e0() {
        if (this.f16448D) {
            for (C4405d c4405d : this.f16489v) {
                c4405d.m19337P();
            }
        }
        this.f16477j.m12133m(this);
        this.f16485r.removeCallbacksAndMessages(null);
        this.f16452J = true;
        this.f16486s.clear();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: f */
    public AbstractC1891b0 mo12816f(int i, int i2) {
        AbstractC1891b0 abstractC1891b0;
        if (!f16444a.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                AbstractC1891b0[] abstractC1891b0Arr = this.f16489v;
                if (i3 >= abstractC1891b0Arr.length) {
                    abstractC1891b0 = null;
                    break;
                } else if (this.f16490w[i3] == i) {
                    abstractC1891b0 = abstractC1891b0Arr[i3];
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            abstractC1891b0 = m12839J(i, i2);
        }
        if (abstractC1891b0 == null) {
            if (this.f16465W) {
                return m12848A(i, i2);
            }
            abstractC1891b0 = m12847B(i, i2);
        }
        if (i2 == 5) {
            if (this.f16493z == null) {
                this.f16493z = new C4404c(abstractC1891b0, this.f16479l);
            }
            return this.f16493z;
        }
        return abstractC1891b0;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public long mo12629g() {
        ArrayList<C4397m> arrayList;
        if (this.f16464V) {
            return Long.MIN_VALUE;
        }
        if (m12835N()) {
            return this.f16461S;
        }
        long j = this.f16460R;
        C4397m m12840I = m12840I();
        if (!m12840I.mo12884h()) {
            m12840I = this.f16481n.size() > 1 ? this.f16481n.get(arrayList.size() - 2) : null;
        }
        if (m12840I != null) {
            j = Math.max(j, m12840I.f9725h);
        }
        if (this.f16447C) {
            for (C4405d c4405d : this.f16489v) {
                j = Math.max(j, c4405d.m19304y());
            }
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public void mo12628h(long j) {
        if (this.f16477j.m12137i() || m12835N()) {
            return;
        }
        if (this.f16477j.m12136j()) {
            C2469f.m18567e(this.f16488u);
            if (!this.f16471d.m12895t(j, this.f16488u, this.f16482o)) {
                return;
            }
            this.f16477j.m12140f();
            return;
        }
        int size = this.f16482o.size();
        while (size > 0 && this.f16471d.m12913b(this.f16482o.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f16482o.size()) {
            m12844E(size);
        }
        int m12908g = this.f16471d.m12908g(j, this.f16482o);
        if (m12908g >= this.f16481n.size()) {
            return;
        }
        m12844E(m12908g);
    }

    /* renamed from: h0 */
    public boolean m12813h0(long j, boolean z) {
        this.f16460R = j;
        if (m12835N()) {
            this.f16461S = j;
            return true;
        }
        if (this.f16447C && !z && m12814g0(j)) {
            return false;
        }
        this.f16461S = j;
        this.f16464V = false;
        this.f16481n.clear();
        if (this.f16477j.m12136j()) {
            if (this.f16447C) {
                for (C4405d c4405d : this.f16489v) {
                    c4405d.m19311q();
                }
            }
            this.f16477j.m12140f();
        } else {
            this.f16477j.m12139g();
            m12815f0();
        }
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: i */
    public void mo12812i(AbstractC2084y abstractC2084y) {
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m12811i0(AbstractC2441h[] abstractC2441hArr, boolean[] zArr, AbstractC2273n0[] abstractC2273n0Arr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        boolean z3;
        m12799v();
        int i = this.f16449G;
        int i2 = 0;
        for (int i3 = 0; i3 < abstractC2441hArr.length; i3++) {
            C4400p c4400p = (C4400p) abstractC2273n0Arr[i3];
            if (c4400p != null && (abstractC2441hArr[i3] == null || !zArr[i3])) {
                this.f16449G--;
                c4400p.m12851d();
                abstractC2273n0Arr[i3] = null;
            }
        }
        boolean z4 = z || (!this.f16463U ? j != this.f16460R : i == 0);
        AbstractC2441h m12905j = this.f16471d.m12905j();
        boolean z5 = z4;
        AbstractC2441h abstractC2441h = m12905j;
        for (int i4 = 0; i4 < abstractC2441hArr.length; i4++) {
            AbstractC2441h abstractC2441h2 = abstractC2441hArr[i4];
            if (abstractC2441h2 != null) {
                int m19267C = this.f16453K.m19267C(abstractC2441h2.mo18676a());
                if (m19267C == this.f16456N) {
                    this.f16471d.m12896s(abstractC2441h2);
                    abstractC2441h = abstractC2441h2;
                }
                if (abstractC2273n0Arr[i4] == null) {
                    this.f16449G++;
                    abstractC2273n0Arr[i4] = new C4400p(this, m19267C);
                    zArr2[i4] = true;
                    if (this.f16455M != null) {
                        ((C4400p) abstractC2273n0Arr[i4]).m12853b();
                        if (!z5) {
                            C4405d c4405d = this.f16489v[this.f16455M[m19267C]];
                            z5 = !c4405d.m19329X(j, true) && c4405d.m19351B() != 0;
                        }
                    }
                }
            }
        }
        if (this.f16449G == 0) {
            this.f16471d.m12899p();
            this.f16451I = null;
            this.f16462T = true;
            this.f16481n.clear();
            if (this.f16477j.m12136j()) {
                if (this.f16447C) {
                    C4405d[] c4405dArr = this.f16489v;
                    int length = c4405dArr.length;
                    while (i2 < length) {
                        c4405dArr[i2].m19311q();
                        i2++;
                    }
                }
                this.f16477j.m12140f();
            } else {
                m12815f0();
            }
        } else {
            if (!this.f16481n.isEmpty() && !C2500p0.m18408b(abstractC2441h, m12905j)) {
                if (!this.f16463U) {
                    long j2 = 0;
                    if (j < 0) {
                        j2 = -j;
                    }
                    C4397m m12840I = m12840I();
                    abstractC2441h.mo12889l(j, j2, -9223372036854775807L, this.f16482o, this.f16471d.m12914a(m12840I, j));
                    if (abstractC2441h.mo18694m() == this.f16471d.m12906i().m19272C(m12840I.f9721d)) {
                        z3 = false;
                        if (z3) {
                            this.f16462T = true;
                            z2 = true;
                            z5 = true;
                            if (z5) {
                                m12813h0(j, z2);
                                while (i2 < abstractC2273n0Arr.length) {
                                    if (abstractC2273n0Arr[i2] != null) {
                                        zArr2[i2] = true;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                }
                z3 = true;
                if (z3) {
                }
            }
            z2 = z;
            if (z5) {
            }
        }
        m12802p0(abstractC2273n0Arr);
        this.f16463U = true;
        return z5;
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4591f
    /* renamed from: j */
    public void mo12119j() {
        for (C4405d c4405d : this.f16489v) {
            c4405d.m19335R();
        }
    }

    /* renamed from: j0 */
    public void m12810j0(C1860t c1860t) {
        if (!C2500p0.m18408b(this.f16467Y, c1860t)) {
            this.f16467Y = c1860t;
            int i = 0;
            while (true) {
                C4405d[] c4405dArr = this.f16489v;
                if (i >= c4405dArr.length) {
                    return;
                }
                if (this.f16459Q[i]) {
                    c4405dArr[i].m12783g0(c1860t);
                }
                i++;
            }
        }
    }

    /* renamed from: l0 */
    public void m12808l0(boolean z) {
        this.f16471d.m12897r(z);
    }

    /* renamed from: m */
    public void m12807m() {
        m12829T();
        if (!this.f16464V || this.f16448D) {
            return;
        }
        throw new C1876h1("Loading finished before preparation is complete.");
    }

    /* renamed from: m0 */
    public void m12806m0(long j) {
        if (this.f16466X != j) {
            this.f16466X = j;
            for (C4405d c4405d : this.f16489v) {
                c4405d.m19328Y(j);
            }
        }
    }

    /* renamed from: n0 */
    public int m12805n0(int i, long j) {
        int i2 = 0;
        if (m12835N()) {
            return 0;
        }
        C4405d c4405d = this.f16489v[i];
        int m19349D = c4405d.m19349D(j, this.f16464V);
        int m19351B = c4405d.m19351B();
        while (true) {
            if (i2 >= this.f16481n.size()) {
                break;
            }
            C4397m c4397m = this.f16481n.get(i2);
            int m12879m = this.f16481n.get(i2).m12879m(i);
            if (m19351B + m19349D <= m12879m) {
                break;
            } else if (!c4397m.m12875q()) {
                m19349D = m12879m - m19351B;
                break;
            } else {
                i2++;
            }
        }
        c4405d.m19324c0(m19349D);
        return m19349D;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: o */
    public void mo12804o() {
        this.f16465W = true;
        this.f16485r.post(this.f16484q);
    }

    /* renamed from: o0 */
    public void m12803o0(int i) {
        m12799v();
        C2469f.m18567e(this.f16455M);
        int i2 = this.f16455M[i];
        C2469f.m18566f(this.f16458P[i2]);
        this.f16458P[i2] = false;
    }

    /* renamed from: s */
    public C2289s0 m12801s() {
        m12799v();
        return this.f16453K;
    }

    /* renamed from: u */
    public void m12800u(long j, boolean z) {
        if (!this.f16447C || m12835N()) {
            return;
        }
        int length = this.f16489v.length;
        for (int i = 0; i < length; i++) {
            this.f16489v[i].m19312p(j, z, this.f16458P[i]);
        }
    }

    /* renamed from: w */
    public int m12798w(int i) {
        m12799v();
        C2469f.m18567e(this.f16455M);
        int i2 = this.f16455M[i];
        if (i2 == -1) {
            return this.f16454L.contains(this.f16453K.m19265n(i)) ? -3 : -2;
        }
        boolean[] zArr = this.f16458P;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: z */
    public void m12795z() {
        if (!this.f16448D) {
            mo12633c(this.f16460R);
        }
    }
}
