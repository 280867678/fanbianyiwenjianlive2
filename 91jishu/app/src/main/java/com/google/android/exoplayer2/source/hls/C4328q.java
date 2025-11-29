package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.source.hls.C4315i;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import com.google.android.exoplayer2.upstream.C4512f0;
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
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C1859a0;
import p063c.p118i.p119a.p120a.p129i2.C1903i;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2124a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2126b;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2158l;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2244m0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2282e;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p184b.C2751v;

/* renamed from: com.google.android.exoplayer2.source.hls.q */
/* loaded from: classes.dex */
public final class C4328q implements C4512f0.AbstractC4514b<AbstractC2282e>, C4512f0.AbstractC4518f, AbstractC2253o0, AbstractC1962l, C2244m0.AbstractC2246b {

    /* renamed from: a */
    private static final Set<Integer> f16271a = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    private int f16272A;

    /* renamed from: B */
    private int f16273B;

    /* renamed from: C */
    private boolean f16274C;

    /* renamed from: D */
    private boolean f16275D;

    /* renamed from: G */
    private int f16276G;

    /* renamed from: H */
    private C2521v0 f16277H;

    /* renamed from: I */
    private C2521v0 f16278I;

    /* renamed from: J */
    private boolean f16279J;

    /* renamed from: K */
    private C2265s0 f16280K;

    /* renamed from: L */
    private Set<C2262r0> f16281L;

    /* renamed from: M */
    private int[] f16282M;

    /* renamed from: N */
    private int f16283N;

    /* renamed from: O */
    private boolean f16284O;

    /* renamed from: R */
    private long f16287R;

    /* renamed from: S */
    private long f16288S;

    /* renamed from: T */
    private boolean f16289T;

    /* renamed from: U */
    private boolean f16290U;

    /* renamed from: V */
    private boolean f16291V;

    /* renamed from: W */
    private boolean f16292W;

    /* renamed from: X */
    private long f16293X;

    /* renamed from: Y */
    private C1836t f16294Y;

    /* renamed from: Z */
    private C4324m f16295Z;

    /* renamed from: b */
    private final int f16296b;

    /* renamed from: c */
    private final AbstractC4330b f16297c;

    /* renamed from: d */
    private final C4315i f16298d;

    /* renamed from: e */
    private final AbstractC4511f f16299e;

    /* renamed from: f */
    private final C2521v0 f16300f;

    /* renamed from: g */
    private final AbstractC1847y f16301g;

    /* renamed from: h */
    private final AbstractC1843w.C1844a f16302h;

    /* renamed from: i */
    private final AbstractC4509e0 f16303i;

    /* renamed from: k */
    private final AbstractC2222g0.C2223a f16305k;

    /* renamed from: l */
    private final int f16306l;

    /* renamed from: n */
    private final ArrayList<C4324m> f16308n;

    /* renamed from: o */
    private final List<C4324m> f16309o;

    /* renamed from: t */
    private final Map<String, C1836t> f16314t;

    /* renamed from: u */
    private AbstractC2282e f16315u;

    /* renamed from: x */
    private Set<Integer> f16318x;

    /* renamed from: y */
    private SparseIntArray f16319y;

    /* renamed from: z */
    private AbstractC1867b0 f16320z;

    /* renamed from: j */
    private final C4512f0 f16304j = new C4512f0("Loader:HlsSampleStreamWrapper");

    /* renamed from: m */
    private final C4315i.C4317b f16307m = new C4315i.C4317b();

    /* renamed from: w */
    private int[] f16317w = new int[0];

    /* renamed from: v */
    private C4332d[] f16316v = new C4332d[0];

    /* renamed from: Q */
    private boolean[] f16286Q = new boolean[0];

    /* renamed from: P */
    private boolean[] f16285P = new boolean[0];

    /* renamed from: s */
    private final ArrayList<C4327p> f16313s = new ArrayList<>();

    /* renamed from: p */
    private final Runnable f16310p = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.b
        {
            C4328q.this = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4328q.this.m11920S();
        }
    };

    /* renamed from: q */
    private final Runnable f16311q = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.a
        {
            C4328q.this = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4328q.this.m11910b0();
        }
    };

    /* renamed from: r */
    private final Handler f16312r = C2476p0.m17359w();

    /* renamed from: com.google.android.exoplayer2.source.hls.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC4330b extends AbstractC2253o0.AbstractC2254a<C4328q> {
        /* renamed from: j */
        void mo11884j(Uri uri);

        void onPrepared();
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.q$c */
    /* loaded from: classes.dex */
    private static class C4331c implements AbstractC1867b0 {

        /* renamed from: a */
        private static final C2521v0 f16321a = new C2521v0.C2523b().m17007e0("application/id3").m17038E();

        /* renamed from: b */
        private static final C2521v0 f16322b = new C2521v0.C2523b().m17007e0("application/x-emsg").m17038E();

        /* renamed from: c */
        private final C2126b f16323c = new C2126b();

        /* renamed from: d */
        private final AbstractC1867b0 f16324d;

        /* renamed from: e */
        private final C2521v0 f16325e;

        /* renamed from: f */
        private C2521v0 f16326f;

        /* renamed from: g */
        private byte[] f16327g;

        /* renamed from: h */
        private int f16328h;

        public C4331c(AbstractC1867b0 abstractC1867b0, int i) {
            C2521v0 c2521v0;
            this.f16324d = abstractC1867b0;
            if (i == 1) {
                c2521v0 = f16321a;
            } else if (i != 3) {
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unknown metadataType: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            } else {
                c2521v0 = f16322b;
            }
            this.f16325e = c2521v0;
            this.f16327g = new byte[0];
            this.f16328h = 0;
        }

        /* renamed from: g */
        private boolean m11878g(C2124a c2124a) {
            C2521v0 mo11870f = c2124a.mo11870f();
            return mo11870f != null && C2476p0.m17401b(this.f16325e.f10668l, mo11870f.f10668l);
        }

        /* renamed from: h */
        private void m11877h(int i) {
            byte[] bArr = this.f16327g;
            if (bArr.length < i) {
                this.f16327g = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        /* renamed from: i */
        private C2437b0 m11876i(int i, int i2) {
            int i3 = this.f16328h - i2;
            C2437b0 c2437b0 = new C2437b0(Arrays.copyOfRange(this.f16327g, i3 - i, i3));
            byte[] bArr = this.f16327g;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f16328h = i2;
            return c2437b0;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: a */
        public int mo11883a(AbstractC4536k abstractC4536k, int i, boolean z, int i2) {
            m11877h(this.f16328h + i);
            int read = abstractC4536k.read(this.f16327g, this.f16328h, i);
            if (read != -1) {
                this.f16328h += read;
                return read;
            } else if (!z) {
                throw new EOFException();
            } else {
                return -1;
            }
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: b */
        public /* synthetic */ int mo11882b(AbstractC4536k abstractC4536k, int i, boolean z) {
            return C1859a0.m19585a(this, abstractC4536k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: c */
        public /* synthetic */ void mo11881c(C2437b0 c2437b0, int i) {
            C1859a0.m19584b(this, c2437b0, i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: d */
        public void mo11875d(long j, int i, int i2, int i3, AbstractC1867b0.C1868a c1868a) {
            C2445f.m17560e(this.f16326f);
            C2437b0 m11876i = m11876i(i2, i3);
            if (!C2476p0.m17401b(this.f16326f.f10668l, this.f16325e.f10668l)) {
                if (!"application/x-emsg".equals(this.f16326f.f10668l)) {
                    String valueOf = String.valueOf(this.f16326f.f10668l);
                    C2485u.m17296h("EmsgUnwrappingTrackOutput", valueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(valueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                }
                C2124a m18620c = this.f16323c.m18620c(m11876i);
                if (!m11878g(m18620c)) {
                    C2485u.m17296h("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f16325e.f10668l, m18620c.mo11870f()));
                    return;
                }
                m11876i = new C2437b0((byte[]) C2445f.m17560e(m18620c.mo11869z()));
            }
            int m17607a = m11876i.m17607a();
            this.f16324d.mo11881c(m11876i, m17607a);
            this.f16324d.mo11875d(j, i, m17607a, i3, c1868a);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: e */
        public void mo11880e(C2521v0 c2521v0) {
            this.f16326f = c2521v0;
            this.f16324d.mo11880e(this.f16325e);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: f */
        public void mo11879f(C2437b0 c2437b0, int i, int i2) {
            m11877h(this.f16328h + i);
            c2437b0.m17598j(this.f16327g, this.f16328h, i);
            this.f16328h += i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.q$d */
    /* loaded from: classes.dex */
    public static final class C4332d extends C2244m0 {

        /* renamed from: J */
        private final Map<String, C1836t> f16329J;

        /* renamed from: K */
        private C1836t f16330K;

        private C4332d(AbstractC4511f abstractC4511f, Looper looper, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a, Map<String, C1836t> map) {
            super(abstractC4511f, looper, abstractC1847y, c1844a);
            this.f16329J = map;
        }

        /* renamed from: f0 */
        private C2110a m11874f0(C2110a c2110a) {
            if (c2110a == null) {
                return null;
            }
            int m18638E = c2110a.m18638E();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= m18638E) {
                    i2 = -1;
                    break;
                }
                C2110a.AbstractC2112b m18639D = c2110a.m18639D(i2);
                if ((m18639D instanceof C2158l) && "com.apple.streaming.transportStreamTimestamp".equals(((C2158l) m18639D).f9294b)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return c2110a;
            }
            if (m18638E == 1) {
                return null;
            }
            C2110a.AbstractC2112b[] abstractC2112bArr = new C2110a.AbstractC2112b[m18638E - 1];
            while (i < m18638E) {
                if (i != i2) {
                    abstractC2112bArr[i < i2 ? i : i - 1] = c2110a.m18639D(i);
                }
                i++;
            }
            return new C2110a(abstractC2112bArr);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.C2244m0, p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: d */
        public void mo11875d(long j, int i, int i2, int i3, AbstractC1867b0.C1868a c1868a) {
            super.mo11875d(j, i, i2, i3, c1868a);
        }

        /* renamed from: g0 */
        public void m11873g0(C1836t c1836t) {
            this.f16330K = c1836t;
            m18338H();
        }

        /* renamed from: h0 */
        public void m11872h0(C4324m c4324m) {
            m18316d0(c4324m.f16231l);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.C2244m0
        /* renamed from: v */
        public C2521v0 mo11871v(C2521v0 c2521v0) {
            C1836t c1836t;
            C1836t c1836t2 = this.f16330K;
            if (c1836t2 == null) {
                c1836t2 = c2521v0.f10671o;
            }
            if (c1836t2 != null && (c1836t = this.f16329J.get(c1836t2.f7918c)) != null) {
                c1836t2 = c1836t;
            }
            C2110a m11874f0 = m11874f0(c2521v0.f10666j);
            if (c1836t2 != c2521v0.f10671o || m11874f0 != c2521v0.f10666j) {
                c2521v0 = c2521v0.m17045l().m17031L(c1836t2).m17019X(m11874f0).m17038E();
            }
            return super.mo11871v(c2521v0);
        }
    }

    public C4328q(int i, AbstractC4330b abstractC4330b, C4315i c4315i, Map<String, C1836t> map, AbstractC4511f abstractC4511f, long j, C2521v0 c2521v0, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a, AbstractC4509e0 abstractC4509e0, AbstractC2222g0.C2223a c2223a, int i2) {
        this.f16296b = i;
        this.f16297c = abstractC4330b;
        this.f16298d = c4315i;
        this.f16314t = map;
        this.f16299e = abstractC4511f;
        this.f16300f = c2521v0;
        this.f16301g = abstractC1847y;
        this.f16302h = c1844a;
        this.f16303i = abstractC4509e0;
        this.f16305k = c2223a;
        this.f16306l = i2;
        Set<Integer> set = f16271a;
        this.f16318x = new HashSet(set.size());
        this.f16319y = new SparseIntArray(set.size());
        ArrayList<C4324m> arrayList = new ArrayList<>();
        this.f16308n = arrayList;
        this.f16309o = Collections.unmodifiableList(arrayList);
        this.f16287R = j;
        this.f16288S = j;
    }

    /* renamed from: A */
    private static C1903i m11938A(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i);
        sb.append(" of type ");
        sb.append(i2);
        C2485u.m17296h("HlsSampleStreamWrapper", sb.toString());
        return new C1903i();
    }

    /* renamed from: B */
    private C2244m0 m11937B(int i, int i2) {
        int length = this.f16316v.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        C4332d c4332d = new C4332d(this.f16299e, this.f16312r.getLooper(), this.f16301g, this.f16302h, this.f16314t);
        if (z) {
            c4332d.m11873g0(this.f16294Y);
        }
        c4332d.m18321Y(this.f16293X);
        C4324m c4324m = this.f16295Z;
        if (c4324m != null) {
            c4332d.m11872h0(c4324m);
        }
        c4332d.m18318b0(this);
        int i3 = length + 1;
        int[] copyOf = Arrays.copyOf(this.f16317w, i3);
        this.f16317w = copyOf;
        copyOf[length] = i;
        this.f16316v = (C4332d[]) C2476p0.m17352z0(this.f16316v, c4332d);
        boolean[] copyOf2 = Arrays.copyOf(this.f16286Q, i3);
        this.f16286Q = copyOf2;
        copyOf2[length] = z;
        this.f16284O = copyOf2[length] | this.f16284O;
        this.f16318x.add(Integer.valueOf(i2));
        this.f16319y.append(i2, length);
        if (m11928K(i2) > m11928K(this.f16272A)) {
            this.f16273B = length;
            this.f16272A = i2;
        }
        this.f16285P = Arrays.copyOf(this.f16285P, i3);
        return c4332d;
    }

    /* renamed from: C */
    private C2265s0 m11936C(C2262r0[] c2262r0Arr) {
        for (int i = 0; i < c2262r0Arr.length; i++) {
            C2262r0 c2262r0 = c2262r0Arr[i];
            C2521v0[] c2521v0Arr = new C2521v0[c2262r0.f9628a];
            for (int i2 = 0; i2 < c2262r0.f9628a; i2++) {
                C2521v0 m18264l = c2262r0.m18264l(i2);
                c2521v0Arr[i2] = m18264l.m17050C(this.f16301g.mo19614b(m18264l));
            }
            c2262r0Arr[i] = new C2262r0(c2521v0Arr);
        }
        return new C2265s0(c2262r0Arr);
    }

    /* renamed from: D */
    private static C2521v0 m11935D(C2521v0 c2521v0, C2521v0 c2521v02, boolean z) {
        String m17284d;
        String str;
        if (c2521v0 == null) {
            return c2521v02;
        }
        int m17276l = C2488x.m17276l(c2521v02.f10668l);
        if (C2476p0.m17439I(c2521v0.f10665i, m17276l) == 1) {
            m17284d = C2476p0.m17437J(c2521v0.f10665i, m17276l);
            str = C2488x.m17281g(m17284d);
        } else {
            m17284d = C2488x.m17284d(c2521v0.f10665i, c2521v02.f10668l);
            str = c2521v02.f10668l;
        }
        C2521v0.C2523b m17026Q = c2521v02.m17045l().m17024S(c2521v0.f10657a).m17022U(c2521v0.f10658b).m17021V(c2521v0.f10659c).m17003g0(c2521v0.f10660d).m17011c0(c2521v0.f10661e).m17036G(z ? c2521v0.f10662f : -1).m17017Z(z ? c2521v0.f10663g : -1).m17034I(m17284d).m16997j0(c2521v0.f10673q).m17026Q(c2521v0.f10674r);
        if (str != null) {
            m17026Q.m17007e0(str);
        }
        int i = c2521v0.f10681y;
        if (i != -1) {
            m17026Q.m17035H(i);
        }
        C2110a c2110a = c2521v0.f10666j;
        if (c2110a != null) {
            C2110a c2110a2 = c2521v02.f10666j;
            if (c2110a2 != null) {
                c2110a = c2110a2.m18640C(c2110a);
            }
            m17026Q.m17019X(c2110a);
        }
        return m17026Q.m17038E();
    }

    /* renamed from: E */
    private void m11934E(int i) {
        C2445f.m17559f(!this.f16304j.m11226j());
        while (true) {
            if (i >= this.f16308n.size()) {
                i = -1;
                break;
            } else if (m11886y(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = m11930I().f9697h;
        C4324m m11933F = m11933F(i);
        if (this.f16308n.isEmpty()) {
            this.f16288S = this.f16287R;
        } else {
            ((C4324m) C2751v.m16135b(this.f16308n)).m11967o();
        }
        this.f16291V = false;
        this.f16305k.m18463D(this.f16272A, m11933F.f9696g, j);
    }

    /* renamed from: F */
    private C4324m m11933F(int i) {
        C4324m c4324m = this.f16308n.get(i);
        ArrayList<C4324m> arrayList = this.f16308n;
        C2476p0.m17440H0(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.f16316v.length; i2++) {
            this.f16316v[i2].m18301t(c4324m.m11969m(i2));
        }
        return c4324m;
    }

    /* renamed from: G */
    private boolean m11932G(C4324m c4324m) {
        int i = c4324m.f16231l;
        int length = this.f16316v.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f16285P[i2] && this.f16316v[i2].m18331O() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: H */
    private static boolean m11931H(C2521v0 c2521v0, C2521v0 c2521v02) {
        String str = c2521v0.f10668l;
        String str2 = c2521v02.f10668l;
        int m17276l = C2488x.m17276l(str);
        if (m17276l != 3) {
            return m17276l == C2488x.m17276l(str2);
        } else if (!C2476p0.m17401b(str, str2)) {
            return false;
        } else {
            return (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || c2521v0.f10654D == c2521v02.f10654D;
        }
    }

    /* renamed from: I */
    private C4324m m11930I() {
        ArrayList<C4324m> arrayList = this.f16308n;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: J */
    private AbstractC1867b0 m11929J(int i, int i2) {
        C2445f.m17564a(f16271a.contains(Integer.valueOf(i2)));
        int i3 = this.f16319y.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.f16318x.add(Integer.valueOf(i2))) {
            this.f16317w[i3] = i;
        }
        return this.f16317w[i3] == i ? this.f16316v[i3] : m11938A(i, i2);
    }

    /* renamed from: K */
    private static int m11928K(int i) {
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: L */
    private void m11927L(C4324m c4324m) {
        C4332d[] c4332dArr;
        this.f16295Z = c4324m;
        this.f16277H = c4324m.f9693d;
        this.f16288S = -9223372036854775807L;
        this.f16308n.add(c4324m);
        AbstractC2734q.C2735a m16204k = AbstractC2734q.m16204k();
        for (C4332d c4332d : this.f16316v) {
            m16204k.m16193d(Integer.valueOf(c4332d.m18340F()));
        }
        c4324m.m11968n(this, m16204k.m16192e());
        for (C4332d c4332d2 : this.f16316v) {
            c4332d2.m11872h0(c4324m);
            if (c4324m.f16234o) {
                c4332d2.m18315e0();
            }
        }
    }

    /* renamed from: M */
    private static boolean m11926M(AbstractC2282e abstractC2282e) {
        return abstractC2282e instanceof C4324m;
    }

    /* renamed from: N */
    private boolean m11925N() {
        return this.f16288S != -9223372036854775807L;
    }

    @EnsuresNonNull({"trackGroupToSampleQueueIndex"})
    @RequiresNonNull({"trackGroups"})
    /* renamed from: R */
    private void m11921R() {
        int i = this.f16280K.f9640b;
        int[] iArr = new int[i];
        this.f16282M = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                C4332d[] c4332dArr = this.f16316v;
                if (i3 >= c4332dArr.length) {
                    break;
                } else if (m11931H((C2521v0) C2445f.m17557h(c4332dArr[i3].m18341E()), this.f16280K.m18258l(i2).m18264l(0))) {
                    this.f16282M[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<C4327p> it = this.f16313s.iterator();
        while (it.hasNext()) {
            it.next().m11943b();
        }
    }

    /* renamed from: S */
    public void m11920S() {
        if (this.f16279J || this.f16282M != null || !this.f16274C) {
            return;
        }
        for (C4332d c4332d : this.f16316v) {
            if (c4332d.m18341E() == null) {
                return;
            }
        }
        if (this.f16280K != null) {
            m11921R();
            return;
        }
        m11887x();
        m11899k0();
        this.f16297c.onPrepared();
    }

    /* renamed from: b0 */
    public void m11910b0() {
        this.f16274C = true;
        m11920S();
    }

    /* renamed from: f0 */
    private void m11905f0() {
        for (C4332d c4332d : this.f16316v) {
            c4332d.m18325U(this.f16289T);
        }
        this.f16289T = false;
    }

    /* renamed from: g0 */
    private boolean m11904g0(long j) {
        int length = this.f16316v.length;
        for (int i = 0; i < length; i++) {
            if (!this.f16316v[i].m18322X(j, false) && (this.f16286Q[i] || !this.f16284O)) {
                return false;
            }
        }
        return true;
    }

    @RequiresNonNull({"trackGroups", "optionalTrackGroups"})
    /* renamed from: k0 */
    private void m11899k0() {
        this.f16275D = true;
    }

    /* renamed from: p0 */
    private void m11892p0(AbstractC2249n0[] abstractC2249n0Arr) {
        this.f16313s.clear();
        for (AbstractC2249n0 abstractC2249n0 : abstractC2249n0Arr) {
            if (abstractC2249n0 != null) {
                this.f16313s.add((C4327p) abstractC2249n0);
            }
        }
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups"})
    /* renamed from: v */
    private void m11889v() {
        C2445f.m17559f(this.f16275D);
        C2445f.m17560e(this.f16280K);
        C2445f.m17560e(this.f16281L);
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups", "trackGroupToSampleQueueIndex"})
    /* renamed from: x */
    private void m11887x() {
        int length = this.f16316v.length;
        boolean z = false;
        int i = 0;
        int i2 = 7;
        int i3 = -1;
        while (true) {
            int i4 = 2;
            if (i >= length) {
                break;
            }
            String str = ((C2521v0) C2445f.m17557h(this.f16316v[i].m18341E())).f10668l;
            if (!C2488x.m17269s(str)) {
                i4 = C2488x.m17272p(str) ? 1 : C2488x.m17270r(str) ? 3 : 7;
            }
            if (m11928K(i4) > m11928K(i2)) {
                i3 = i;
                i2 = i4;
            } else if (i4 == i2 && i3 != -1) {
                i3 = -1;
            }
            i++;
        }
        C2262r0 m11996i = this.f16298d.m11996i();
        int i5 = m11996i.f9628a;
        this.f16283N = -1;
        this.f16282M = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.f16282M[i6] = i6;
        }
        C2262r0[] c2262r0Arr = new C2262r0[length];
        for (int i7 = 0; i7 < length; i7++) {
            C2521v0 c2521v0 = (C2521v0) C2445f.m17557h(this.f16316v[i7].m18341E());
            if (i7 == i3) {
                C2521v0[] c2521v0Arr = new C2521v0[i5];
                if (i5 == 1) {
                    c2521v0Arr[0] = c2521v0.m17046G(m11996i.m18264l(0));
                } else {
                    for (int i8 = 0; i8 < i5; i8++) {
                        c2521v0Arr[i8] = m11935D(m11996i.m18264l(i8), c2521v0, true);
                    }
                }
                c2262r0Arr[i7] = new C2262r0(c2521v0Arr);
                this.f16283N = i7;
            } else {
                c2262r0Arr[i7] = new C2262r0(m11935D((i2 != 2 || !C2488x.m17272p(c2521v0.f10668l)) ? null : this.f16300f, c2521v0, false));
            }
        }
        this.f16280K = m11936C(c2262r0Arr);
        if (this.f16281L == null) {
            z = true;
        }
        C2445f.m17559f(z);
        this.f16281L = Collections.emptySet();
    }

    /* renamed from: y */
    private boolean m11886y(int i) {
        for (int i2 = i; i2 < this.f16308n.size(); i2++) {
            if (this.f16308n.get(i2).f16234o) {
                return false;
            }
        }
        C4324m c4324m = this.f16308n.get(i);
        for (int i3 = 0; i3 < this.f16316v.length; i3++) {
            if (this.f16316v[i3].m18344B() > c4324m.m11969m(i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O */
    public boolean m11924O(int i) {
        return !m11925N() && this.f16316v[i].m18336J(this.f16291V);
    }

    /* renamed from: T */
    public void m11919T() {
        this.f16304j.mo11208a();
        this.f16298d.m11992m();
    }

    /* renamed from: U */
    public void m11918U(int i) {
        m11919T();
        this.f16316v[i].m18334L();
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: V */
    public void mo11221k(AbstractC2282e abstractC2282e, long j, long j2, boolean z) {
        this.f16315u = null;
        C2297w c2297w = new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, abstractC2282e.m18236f(), abstractC2282e.m18237e(), j, j2, abstractC2282e.m18239b());
        this.f16303i.mo10950b(abstractC2282e.f9690a);
        this.f16305k.m18443r(c2297w, abstractC2282e.f9692c, this.f16296b, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h);
        if (!z) {
            if (m11925N() || this.f16276G == 0) {
                m11905f0();
            }
            if (this.f16276G <= 0) {
                return;
            }
            this.f16297c.mo11717i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: W */
    public void mo11220l(AbstractC2282e abstractC2282e, long j, long j2) {
        this.f16315u = null;
        this.f16298d.m11991n(abstractC2282e);
        C2297w c2297w = new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, abstractC2282e.m18236f(), abstractC2282e.m18237e(), j, j2, abstractC2282e.m18239b());
        this.f16303i.mo10950b(abstractC2282e.f9690a);
        this.f16305k.m18440u(c2297w, abstractC2282e.f9692c, this.f16296b, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h);
        if (!this.f16275D) {
            mo11723c(this.f16287R);
        } else {
            this.f16297c.mo11717i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: X */
    public C4512f0.C4515c mo11219t(AbstractC2282e abstractC2282e, long j, long j2, IOException iOException, int i) {
        C4512f0.C4515c m11228h;
        int i2;
        boolean m11926M = m11926M(abstractC2282e);
        if (!m11926M || ((C4324m) abstractC2282e).m11965q() || !(iOException instanceof AbstractC4498c0.C4504f) || !((i2 = ((AbstractC4498c0.C4504f) iOException).f17347c) == 410 || i2 == 404)) {
            long m18239b = abstractC2282e.m18239b();
            C2297w c2297w = new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, abstractC2282e.m18236f(), abstractC2282e.m18237e(), j, j2, m18239b);
            AbstractC4509e0.C4510a c4510a = new AbstractC4509e0.C4510a(c2297w, new C2207a0(abstractC2282e.f9692c, this.f16296b, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, C1856i0.m19598d(abstractC2282e.f9696g), C1856i0.m19598d(abstractC2282e.f9697h)), iOException, i);
            long mo10949c = this.f16303i.mo10949c(c4510a);
            boolean z = false;
            boolean m11993l = mo10949c != -9223372036854775807L ? this.f16298d.m11993l(abstractC2282e, mo10949c) : false;
            if (m11993l) {
                if (m11926M && m18239b == 0) {
                    ArrayList<C4324m> arrayList = this.f16308n;
                    if (arrayList.remove(arrayList.size() - 1) == abstractC2282e) {
                        z = true;
                    }
                    C2445f.m17559f(z);
                    if (this.f16308n.isEmpty()) {
                        this.f16288S = this.f16287R;
                    } else {
                        ((C4324m) C2751v.m16135b(this.f16308n)).m11967o();
                    }
                }
                m11228h = C4512f0.f17362c;
            } else {
                long mo10951a = this.f16303i.mo10951a(c4510a);
                m11228h = mo10951a != -9223372036854775807L ? C4512f0.m11228h(false, mo10951a) : C4512f0.f17363d;
            }
            C4512f0.C4515c c4515c = m11228h;
            boolean z2 = !c4515c.m11216c();
            this.f16305k.m18438w(c2297w, abstractC2282e.f9692c, this.f16296b, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h, iOException, z2);
            if (z2) {
                this.f16315u = null;
                this.f16303i.mo10950b(abstractC2282e.f9690a);
            }
            if (m11993l) {
                if (!this.f16275D) {
                    mo11723c(this.f16287R);
                } else {
                    this.f16297c.mo11717i(this);
                }
            }
            return c4515c;
        }
        return C4512f0.f17360a;
    }

    /* renamed from: Y */
    public void m11914Y() {
        this.f16318x.clear();
    }

    /* renamed from: Z */
    public boolean m11913Z(Uri uri, long j) {
        return this.f16298d.m11990o(uri, j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.C2244m0.AbstractC2246b
    /* renamed from: a */
    public void mo11912a(C2521v0 c2521v0) {
        this.f16312r.post(this.f16310p);
    }

    /* renamed from: a0 */
    public void m11911a0() {
        if (this.f16308n.isEmpty()) {
            return;
        }
        C4324m c4324m = (C4324m) C2751v.m16135b(this.f16308n);
        int m12003b = this.f16298d.m12003b(c4324m);
        if (m12003b == 1) {
            c4324m.m11960v();
        } else if (m12003b != 2 || this.f16291V || !this.f16304j.m11226j()) {
        } else {
            this.f16304j.m11230f();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        if (m11925N()) {
            return this.f16288S;
        }
        if (!this.f16291V) {
            return m11930I().f9697h;
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        List<C4324m> list;
        long max;
        if (this.f16291V || this.f16304j.m11226j() || this.f16304j.m11227i()) {
            return false;
        }
        if (m11925N()) {
            list = Collections.emptyList();
            max = this.f16288S;
            for (C4332d c4332d : this.f16316v) {
                c4332d.m18320Z(this.f16288S);
            }
        } else {
            list = this.f16309o;
            C4324m m11930I = m11930I();
            max = m11930I.mo11974h() ? m11930I.f9697h : Math.max(this.f16287R, m11930I.f9696g);
        }
        List<C4324m> list2 = list;
        this.f16298d.m12001d(j, max, list2, this.f16275D || !list2.isEmpty(), this.f16307m);
        C4315i.C4317b c4317b = this.f16307m;
        boolean z = c4317b.f16205b;
        AbstractC2282e abstractC2282e = c4317b.f16204a;
        Uri uri = c4317b.f16206c;
        c4317b.m11981a();
        if (z) {
            this.f16288S = -9223372036854775807L;
            this.f16291V = true;
            return true;
        } else if (abstractC2282e == null) {
            if (uri != null) {
                this.f16297c.mo11884j(uri);
            }
            return false;
        } else {
            if (m11926M(abstractC2282e)) {
                m11927L((C4324m) abstractC2282e);
            }
            this.f16315u = abstractC2282e;
            this.f16305k.m18466A(new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, this.f16304j.m11222n(abstractC2282e, this, this.f16303i.mo10948d(abstractC2282e.f9692c))), abstractC2282e.f9692c, this.f16296b, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h);
            return true;
        }
    }

    /* renamed from: c0 */
    public void m11909c0(C2262r0[] c2262r0Arr, int i, int... iArr) {
        this.f16280K = m11936C(c2262r0Arr);
        this.f16281L = new HashSet();
        for (int i2 : iArr) {
            this.f16281L.add(this.f16280K.m18258l(i2));
        }
        this.f16283N = i;
        Handler handler = this.f16312r;
        final AbstractC4330b abstractC4330b = this.f16297c;
        Objects.requireNonNull(abstractC4330b);
        handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.c
            @Override // java.lang.Runnable
            public final void run() {
                abstractC4330b.onPrepared();
            }
        });
        m11899k0();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        return this.f16304j.m11226j();
    }

    /* renamed from: d0 */
    public int m11908d0(int i, C2526w0 c2526w0, C1766f c1766f, boolean z) {
        if (m11925N()) {
            return -3;
        }
        int i2 = 0;
        if (!this.f16308n.isEmpty()) {
            int i3 = 0;
            while (i3 < this.f16308n.size() - 1 && m11932G(this.f16308n.get(i3))) {
                i3++;
            }
            C2476p0.m17440H0(this.f16308n, 0, i3);
            C4324m c4324m = this.f16308n.get(0);
            C2521v0 c2521v0 = c4324m.f9693d;
            if (!c2521v0.equals(this.f16278I)) {
                this.f16305k.m18458c(this.f16296b, c2521v0, c4324m.f9694e, c4324m.f9695f, c4324m.f9696g);
            }
            this.f16278I = c2521v0;
        }
        if (!this.f16308n.isEmpty() && !this.f16308n.get(0).m11965q()) {
            return -3;
        }
        int m18329Q = this.f16316v[i].m18329Q(c2526w0, c1766f, z, this.f16291V);
        if (m18329Q == -5) {
            C2521v0 c2521v02 = (C2521v0) C2445f.m17560e(c2526w0.f10722b);
            if (i == this.f16273B) {
                int m18331O = this.f16316v[i].m18331O();
                while (i2 < this.f16308n.size() && this.f16308n.get(i2).f16231l != m18331O) {
                    i2++;
                }
                c2521v02 = c2521v02.m17046G(i2 < this.f16308n.size() ? this.f16308n.get(i2).f9693d : (C2521v0) C2445f.m17560e(this.f16277H));
            }
            c2526w0.f10722b = c2521v02;
        }
        return m18329Q;
    }

    /* renamed from: e0 */
    public void m11907e0() {
        if (this.f16275D) {
            for (C4332d c4332d : this.f16316v) {
                c4332d.m18330P();
            }
        }
        this.f16304j.m11223m(this);
        this.f16312r.removeCallbacksAndMessages(null);
        this.f16279J = true;
        this.f16313s.clear();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: f */
    public AbstractC1867b0 mo11906f(int i, int i2) {
        AbstractC1867b0 abstractC1867b0;
        if (!f16271a.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                AbstractC1867b0[] abstractC1867b0Arr = this.f16316v;
                if (i3 >= abstractC1867b0Arr.length) {
                    abstractC1867b0 = null;
                    break;
                } else if (this.f16317w[i3] == i) {
                    abstractC1867b0 = abstractC1867b0Arr[i3];
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            abstractC1867b0 = m11929J(i, i2);
        }
        if (abstractC1867b0 == null) {
            if (this.f16292W) {
                return m11938A(i, i2);
            }
            abstractC1867b0 = m11937B(i, i2);
        }
        if (i2 == 5) {
            if (this.f16320z == null) {
                this.f16320z = new C4331c(abstractC1867b0, this.f16306l);
            }
            return this.f16320z;
        }
        return abstractC1867b0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        ArrayList<C4324m> arrayList;
        if (this.f16291V) {
            return Long.MIN_VALUE;
        }
        if (m11925N()) {
            return this.f16288S;
        }
        long j = this.f16287R;
        C4324m m11930I = m11930I();
        if (!m11930I.mo11974h()) {
            m11930I = this.f16308n.size() > 1 ? this.f16308n.get(arrayList.size() - 2) : null;
        }
        if (m11930I != null) {
            j = Math.max(j, m11930I.f9697h);
        }
        if (this.f16274C) {
            for (C4332d c4332d : this.f16316v) {
                j = Math.max(j, c4332d.m18297y());
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
        if (this.f16304j.m11227i() || m11925N()) {
            return;
        }
        if (this.f16304j.m11226j()) {
            C2445f.m17560e(this.f16315u);
            if (!this.f16298d.m11985t(j, this.f16315u, this.f16309o)) {
                return;
            }
            this.f16304j.m11230f();
            return;
        }
        int size = this.f16309o.size();
        while (size > 0 && this.f16298d.m12003b(this.f16309o.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f16309o.size()) {
            m11934E(size);
        }
        int m11998g = this.f16298d.m11998g(j, this.f16309o);
        if (m11998g >= this.f16308n.size()) {
            return;
        }
        m11934E(m11998g);
    }

    /* renamed from: h0 */
    public boolean m11903h0(long j, boolean z) {
        this.f16287R = j;
        if (m11925N()) {
            this.f16288S = j;
            return true;
        }
        if (this.f16274C && !z && m11904g0(j)) {
            return false;
        }
        this.f16288S = j;
        this.f16291V = false;
        this.f16308n.clear();
        if (this.f16304j.m11226j()) {
            if (this.f16274C) {
                for (C4332d c4332d : this.f16316v) {
                    c4332d.m18304q();
                }
            }
            this.f16304j.m11230f();
        } else {
            this.f16304j.m11229g();
            m11905f0();
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: i */
    public void mo11902i(AbstractC2060y abstractC2060y) {
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m11901i0(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        boolean z3;
        m11889v();
        int i = this.f16276G;
        int i2 = 0;
        for (int i3 = 0; i3 < abstractC2417hArr.length; i3++) {
            C4327p c4327p = (C4327p) abstractC2249n0Arr[i3];
            if (c4327p != null && (abstractC2417hArr[i3] == null || !zArr[i3])) {
                this.f16276G--;
                c4327p.m11941d();
                abstractC2249n0Arr[i3] = null;
            }
        }
        boolean z4 = z || (!this.f16290U ? j != this.f16287R : i == 0);
        AbstractC2417h m11995j = this.f16298d.m11995j();
        boolean z5 = z4;
        AbstractC2417h abstractC2417h = m11995j;
        for (int i4 = 0; i4 < abstractC2417hArr.length; i4++) {
            AbstractC2417h abstractC2417h2 = abstractC2417hArr[i4];
            if (abstractC2417h2 != null) {
                int m18260C = this.f16280K.m18260C(abstractC2417h2.mo17669a());
                if (m18260C == this.f16283N) {
                    this.f16298d.m11986s(abstractC2417h2);
                    abstractC2417h = abstractC2417h2;
                }
                if (abstractC2249n0Arr[i4] == null) {
                    this.f16276G++;
                    abstractC2249n0Arr[i4] = new C4327p(this, m18260C);
                    zArr2[i4] = true;
                    if (this.f16282M != null) {
                        ((C4327p) abstractC2249n0Arr[i4]).m11943b();
                        if (!z5) {
                            C4332d c4332d = this.f16316v[this.f16282M[m18260C]];
                            z5 = !c4332d.m18322X(j, true) && c4332d.m18344B() != 0;
                        }
                    }
                }
            }
        }
        if (this.f16276G == 0) {
            this.f16298d.m11989p();
            this.f16278I = null;
            this.f16289T = true;
            this.f16308n.clear();
            if (this.f16304j.m11226j()) {
                if (this.f16274C) {
                    C4332d[] c4332dArr = this.f16316v;
                    int length = c4332dArr.length;
                    while (i2 < length) {
                        c4332dArr[i2].m18304q();
                        i2++;
                    }
                }
                this.f16304j.m11230f();
            } else {
                m11905f0();
            }
        } else {
            if (!this.f16308n.isEmpty() && !C2476p0.m17401b(abstractC2417h, m11995j)) {
                if (!this.f16290U) {
                    long j2 = 0;
                    if (j < 0) {
                        j2 = -j;
                    }
                    C4324m m11930I = m11930I();
                    abstractC2417h.mo11979l(j, j2, -9223372036854775807L, this.f16309o, this.f16298d.m12004a(m11930I, j));
                    if (abstractC2417h.mo17687m() == this.f16298d.m11996i().m18265C(m11930I.f9693d)) {
                        z3 = false;
                        if (z3) {
                            this.f16289T = true;
                            z2 = true;
                            z5 = true;
                            if (z5) {
                                m11903h0(j, z2);
                                while (i2 < abstractC2249n0Arr.length) {
                                    if (abstractC2249n0Arr[i2] != null) {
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
        m11892p0(abstractC2249n0Arr);
        this.f16290U = true;
        return z5;
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4518f
    /* renamed from: j */
    public void mo11209j() {
        for (C4332d c4332d : this.f16316v) {
            c4332d.m18328R();
        }
    }

    /* renamed from: j0 */
    public void m11900j0(C1836t c1836t) {
        if (!C2476p0.m17401b(this.f16294Y, c1836t)) {
            this.f16294Y = c1836t;
            int i = 0;
            while (true) {
                C4332d[] c4332dArr = this.f16316v;
                if (i >= c4332dArr.length) {
                    return;
                }
                if (this.f16286Q[i]) {
                    c4332dArr[i].m11873g0(c1836t);
                }
                i++;
            }
        }
    }

    /* renamed from: l0 */
    public void m11898l0(boolean z) {
        this.f16298d.m11987r(z);
    }

    /* renamed from: m */
    public void m11897m() {
        m11919T();
        if (!this.f16291V || this.f16275D) {
            return;
        }
        throw new C1852h1("Loading finished before preparation is complete.");
    }

    /* renamed from: m0 */
    public void m11896m0(long j) {
        if (this.f16293X != j) {
            this.f16293X = j;
            for (C4332d c4332d : this.f16316v) {
                c4332d.m18321Y(j);
            }
        }
    }

    /* renamed from: n0 */
    public int m11895n0(int i, long j) {
        int i2 = 0;
        if (m11925N()) {
            return 0;
        }
        C4332d c4332d = this.f16316v[i];
        int m18342D = c4332d.m18342D(j, this.f16291V);
        int m18344B = c4332d.m18344B();
        while (true) {
            if (i2 >= this.f16308n.size()) {
                break;
            }
            C4324m c4324m = this.f16308n.get(i2);
            int m11969m = this.f16308n.get(i2).m11969m(i);
            if (m18344B + m18342D <= m11969m) {
                break;
            } else if (!c4324m.m11965q()) {
                m18342D = m11969m - m18344B;
                break;
            } else {
                i2++;
            }
        }
        c4332d.m18317c0(m18342D);
        return m18342D;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: o */
    public void mo11894o() {
        this.f16292W = true;
        this.f16312r.post(this.f16311q);
    }

    /* renamed from: o0 */
    public void m11893o0(int i) {
        m11889v();
        C2445f.m17560e(this.f16282M);
        int i2 = this.f16282M[i];
        C2445f.m17559f(this.f16285P[i2]);
        this.f16285P[i2] = false;
    }

    /* renamed from: s */
    public C2265s0 m11891s() {
        m11889v();
        return this.f16280K;
    }

    /* renamed from: u */
    public void m11890u(long j, boolean z) {
        if (!this.f16274C || m11925N()) {
            return;
        }
        int length = this.f16316v.length;
        for (int i = 0; i < length; i++) {
            this.f16316v[i].m18305p(j, z, this.f16285P[i]);
        }
    }

    /* renamed from: w */
    public int m11888w(int i) {
        m11889v();
        C2445f.m17560e(this.f16282M);
        int i2 = this.f16282M[i];
        if (i2 == -1) {
            return this.f16281L.contains(this.f16280K.m18258l(i)) ? -3 : -2;
        }
        boolean[] zArr = this.f16285P;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: z */
    public void m11885z() {
        if (!this.f16275D) {
            mo11723c(this.f16287R);
        }
    }
}
