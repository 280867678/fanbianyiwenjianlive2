package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.source.hls.C4293i;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import com.google.android.exoplayer2.upstream.C4490f0;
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
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C1841a0;
import p063c.p118i.p119a.p120a.p129i2.C1885i;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2106a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2108b;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2140l;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2226m0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2264e;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p184b.C2733v;

/* renamed from: com.google.android.exoplayer2.source.hls.q */
/* loaded from: classes.dex */
public final class C4306q implements C4490f0.AbstractC4492b<AbstractC2264e>, C4490f0.AbstractC4496f, AbstractC2235o0, AbstractC1944l, C2226m0.AbstractC2228b {

    /* renamed from: a */
    private static final Set<Integer> f16258a = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    private int f16259A;

    /* renamed from: B */
    private int f16260B;

    /* renamed from: C */
    private boolean f16261C;

    /* renamed from: D */
    private boolean f16262D;

    /* renamed from: G */
    private int f16263G;

    /* renamed from: H */
    private C2503v0 f16264H;

    /* renamed from: I */
    private C2503v0 f16265I;

    /* renamed from: J */
    private boolean f16266J;

    /* renamed from: K */
    private C2247s0 f16267K;

    /* renamed from: L */
    private Set<C2244r0> f16268L;

    /* renamed from: M */
    private int[] f16269M;

    /* renamed from: N */
    private int f16270N;

    /* renamed from: O */
    private boolean f16271O;

    /* renamed from: R */
    private long f16274R;

    /* renamed from: S */
    private long f16275S;

    /* renamed from: T */
    private boolean f16276T;

    /* renamed from: U */
    private boolean f16277U;

    /* renamed from: V */
    private boolean f16278V;

    /* renamed from: W */
    private boolean f16279W;

    /* renamed from: X */
    private long f16280X;

    /* renamed from: Y */
    private C1818t f16281Y;

    /* renamed from: Z */
    private C4302m f16282Z;

    /* renamed from: b */
    private final int f16283b;

    /* renamed from: c */
    private final AbstractC4308b f16284c;

    /* renamed from: d */
    private final C4293i f16285d;

    /* renamed from: e */
    private final AbstractC4489f f16286e;

    /* renamed from: f */
    private final C2503v0 f16287f;

    /* renamed from: g */
    private final AbstractC1829y f16288g;

    /* renamed from: h */
    private final AbstractC1825w.C1826a f16289h;

    /* renamed from: i */
    private final AbstractC4487e0 f16290i;

    /* renamed from: k */
    private final AbstractC2204g0.C2205a f16292k;

    /* renamed from: l */
    private final int f16293l;

    /* renamed from: n */
    private final ArrayList<C4302m> f16295n;

    /* renamed from: o */
    private final List<C4302m> f16296o;

    /* renamed from: t */
    private final Map<String, C1818t> f16301t;

    /* renamed from: u */
    private AbstractC2264e f16302u;

    /* renamed from: x */
    private Set<Integer> f16305x;

    /* renamed from: y */
    private SparseIntArray f16306y;

    /* renamed from: z */
    private AbstractC1849b0 f16307z;

    /* renamed from: j */
    private final C4490f0 f16291j = new C4490f0("Loader:HlsSampleStreamWrapper");

    /* renamed from: m */
    private final C4293i.C4295b f16294m = new C4293i.C4295b();

    /* renamed from: w */
    private int[] f16304w = new int[0];

    /* renamed from: v */
    private C4310d[] f16303v = new C4310d[0];

    /* renamed from: Q */
    private boolean[] f16273Q = new boolean[0];

    /* renamed from: P */
    private boolean[] f16272P = new boolean[0];

    /* renamed from: s */
    private final ArrayList<C4305p> f16300s = new ArrayList<>();

    /* renamed from: p */
    private final Runnable f16297p = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.b
        {
            C4306q.this = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4306q.this.m18673S();
        }
    };

    /* renamed from: q */
    private final Runnable f16298q = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.a
        {
            C4306q.this = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4306q.this.m18674b0();
        }
    };

    /* renamed from: r */
    private final Handler f16299r = C2458p0.m11990w();

    /* renamed from: com.google.android.exoplayer2.source.hls.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC4308b extends AbstractC2235o0.AbstractC2236a<C4306q> {
        /* renamed from: j */
        void mo15218j(Uri uri);

        void onPrepared();
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.q$c */
    /* loaded from: classes.dex */
    private static class C4309c implements AbstractC1849b0 {

        /* renamed from: a */
        private static final C2503v0 f16308a = new C2503v0.C2505b().mo9076e0("application/id3").mo9050E();

        /* renamed from: b */
        private static final C2503v0 f16309b = new C2503v0.C2505b().mo9076e0("application/x-emsg").mo9050E();

        /* renamed from: c */
        private final C2108b f16310c = new C2108b();

        /* renamed from: d */
        private final AbstractC1849b0 f16311d;

        /* renamed from: e */
        private final C2503v0 f16312e;

        /* renamed from: f */
        private C2503v0 f16313f;

        /* renamed from: g */
        private byte[] f16314g;

        /* renamed from: h */
        private int f16315h;

        public C4309c(AbstractC1849b0 abstractC1849b0, int i) {
            C2503v0 c2503v0;
            this.f16311d = abstractC1849b0;
            if (i == 1) {
                c2503v0 = f16308a;
            } else if (i != 3) {
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unknown metadataType: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            } else {
                c2503v0 = f16309b;
            }
            this.f16312e = c2503v0;
            this.f16314g = new byte[0];
            this.f16315h = 0;
        }

        /* renamed from: g */
        private boolean m18720g(C2106a c2106a) {
            C2503v0 mo7981f = c2106a.mo7981f();
            return mo7981f != null && C2458p0.m11948b(this.f16312e.f10662l, mo7981f.f10662l);
        }

        /* renamed from: h */
        private void m18721h(int i) {
            byte[] bArr = this.f16314g;
            if (bArr.length < i) {
                this.f16314g = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        /* renamed from: i */
        private C2419b0 m18722i(int i, int i2) {
            int i3 = this.f16315h - i2;
            C2419b0 c2419b0 = new C2419b0(Arrays.copyOfRange(this.f16314g, i3 - i, i3));
            byte[] bArr = this.f16314g;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f16315h = i2;
            return c2419b0;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: a */
        public int mo7622a(AbstractC4514k abstractC4514k, int i, boolean z, int i2) {
            m18721h(this.f16315h + i);
            int read = abstractC4514k.read(this.f16314g, this.f16315h, i);
            if (read != -1) {
                this.f16315h += read;
                return read;
            } else if (!z) {
                throw new EOFException();
            } else {
                return -1;
            }
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: b */
        public /* synthetic */ int mo7623b(AbstractC4514k abstractC4514k, int i, boolean z) {
            return C1841a0.m8833a(this, abstractC4514k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: c */
        public /* synthetic */ void mo7624c(C2419b0 c2419b0, int i) {
            C1841a0.m8834b(this, c2419b0, i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: d */
        public void mo7625d(long j, int i, int i2, int i3, AbstractC1849b0.C1850a c1850a) {
            C2427f.m11766e(this.f16313f);
            C2419b0 m18722i = m18722i(i2, i3);
            if (!C2458p0.m11948b(this.f16313f.f10662l, this.f16312e.f10662l)) {
                if (!"application/x-emsg".equals(this.f16313f.f10662l)) {
                    String valueOf = String.valueOf(this.f16313f.f10662l);
                    C2467u.m12054h("EmsgUnwrappingTrackOutput", valueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(valueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                }
                C2106a mo8005c = this.f16310c.mo8005c(m18722i);
                if (!m18720g(mo8005c)) {
                    C2467u.m12054h("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f16312e.f10662l, mo8005c.mo7981f()));
                    return;
                }
                m18722i = new C2419b0((byte[]) C2427f.m11766e(mo8005c.mo7982z()));
            }
            int mo8867a = m18722i.mo8867a();
            this.f16311d.mo7624c(m18722i, mo8867a);
            this.f16311d.mo7625d(j, i, mo8867a, i3, c1850a);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: e */
        public void mo7626e(C2503v0 c2503v0) {
            this.f16313f = c2503v0;
            this.f16311d.mo7626e(this.f16312e);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: f */
        public void mo7627f(C2419b0 c2419b0, int i, int i2) {
            m18721h(this.f16315h + i);
            c2419b0.mo8876j(this.f16314g, this.f16315h, i);
            this.f16315h += i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.q$d */
    /* loaded from: classes.dex */
    public static final class C4310d extends C2226m0 {

        /* renamed from: J */
        private final Map<String, C1818t> f16316J;

        /* renamed from: K */
        private C1818t f16317K;

        private C4310d(AbstractC4489f abstractC4489f, Looper looper, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a, Map<String, C1818t> map) {
            super(abstractC4489f, looper, abstractC1829y, c1826a);
            this.f16316J = map;
        }

        /* renamed from: f0 */
        private C2092a m18729f0(C2092a c2092a) {
            if (c2092a == null) {
                return null;
            }
            int mo7970E = c2092a.mo7970E();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= mo7970E) {
                    i2 = -1;
                    break;
                }
                C2092a.AbstractC2094b mo7969D = c2092a.mo7969D(i2);
                if ((mo7969D instanceof C2140l) && "com.apple.streaming.transportStreamTimestamp".equals(((C2140l) mo7969D).f9288b)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return c2092a;
            }
            if (mo7970E == 1) {
                return null;
            }
            C2092a.AbstractC2094b[] abstractC2094bArr = new C2092a.AbstractC2094b[mo7970E - 1];
            while (i < mo7970E) {
                if (i != i2) {
                    abstractC2094bArr[i < i2 ? i : i - 1] = c2092a.mo7969D(i);
                }
                i++;
            }
            return new C2092a(abstractC2094bArr);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.C2226m0, p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: d */
        public void mo7625d(long j, int i, int i2, int i3, AbstractC1849b0.C1850a c1850a) {
            super.mo7625d(j, i, i2, i3, c1850a);
        }

        /* renamed from: g0 */
        public void mo15247g0(C1818t c1818t) {
            this.f16317K = c1818t;
            mo8404H();
        }

        /* renamed from: h0 */
        public void mo15248h0(C4302m c4302m) {
            mo8420d0(c4302m.f16218l);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.C2226m0
        /* renamed from: v */
        public C2503v0 mo8427v(C2503v0 c2503v0) {
            C1818t c1818t;
            C1818t c1818t2 = this.f16317K;
            if (c1818t2 == null) {
                c1818t2 = c2503v0.f10665o;
            }
            if (c1818t2 != null && (c1818t = this.f16316J.get(c1818t2.f7912c)) != null) {
                c1818t2 = c1818t;
            }
            C2092a m18729f0 = m18729f0(c2503v0.f10660j);
            if (c1818t2 != c2503v0.f10665o || m18729f0 != c2503v0.f10660j) {
                c2503v0 = c2503v0.mo9043l().mo9057L(c1818t2).mo9069X(m18729f0).mo9050E();
            }
            return super.mo8427v(c2503v0);
        }
    }

    public C4306q(int i, AbstractC4308b abstractC4308b, C4293i c4293i, Map<String, C1818t> map, AbstractC4489f abstractC4489f, long j, C2503v0 c2503v0, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a, AbstractC4487e0 abstractC4487e0, AbstractC2204g0.C2205a c2205a, int i2) {
        this.f16283b = i;
        this.f16284c = abstractC4308b;
        this.f16285d = c4293i;
        this.f16301t = map;
        this.f16286e = abstractC4489f;
        this.f16287f = c2503v0;
        this.f16288g = abstractC1829y;
        this.f16289h = c1826a;
        this.f16290i = abstractC4487e0;
        this.f16292k = c2205a;
        this.f16293l = i2;
        Set<Integer> set = f16258a;
        this.f16305x = new HashSet(set.size());
        this.f16306y = new SparseIntArray(set.size());
        ArrayList<C4302m> arrayList = new ArrayList<>();
        this.f16295n = arrayList;
        this.f16296o = Collections.unmodifiableList(arrayList);
        this.f16274R = j;
        this.f16275S = j;
    }

    /* renamed from: A */
    private static C1885i m18656A(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i);
        sb.append(" of type ");
        sb.append(i2);
        C2467u.m12054h("HlsSampleStreamWrapper", sb.toString());
        return new C1885i();
    }

    /* renamed from: B */
    private C2226m0 m18657B(int i, int i2) {
        int length = this.f16303v.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        C4310d c4310d = new C4310d(this.f16286e, this.f16299r.getLooper(), this.f16288g, this.f16289h, this.f16301t);
        if (z) {
            c4310d.mo15247g0(this.f16281Y);
        }
        c4310d.mo8416Y(this.f16280X);
        C4302m c4302m = this.f16282Z;
        if (c4302m != null) {
            c4310d.mo15248h0(c4302m);
        }
        c4310d.mo8418b0(this);
        int i3 = length + 1;
        int[] copyOf = Arrays.copyOf(this.f16304w, i3);
        this.f16304w = copyOf;
        copyOf[length] = i;
        this.f16303v = (C4310d[]) C2458p0.m11997z0(this.f16303v, c4310d);
        boolean[] copyOf2 = Arrays.copyOf(this.f16273Q, i3);
        this.f16273Q = copyOf2;
        copyOf2[length] = z;
        this.f16271O = copyOf2[length] | this.f16271O;
        this.f16305x.add(Integer.valueOf(i2));
        this.f16306y.append(i2, length);
        if (m18666K(i2) > m18666K(this.f16259A)) {
            this.f16260B = length;
            this.f16259A = i2;
        }
        this.f16272P = Arrays.copyOf(this.f16272P, i3);
        return c4310d;
    }

    /* renamed from: C */
    private C2247s0 m18658C(C2244r0[] c2244r0Arr) {
        for (int i = 0; i < c2244r0Arr.length; i++) {
            C2244r0 c2244r0 = c2244r0Arr[i];
            C2503v0[] c2503v0Arr = new C2503v0[c2244r0.f9622a];
            for (int i2 = 0; i2 < c2244r0.f9622a; i2++) {
                C2503v0 mo8457l = c2244r0.mo8457l(i2);
                c2503v0Arr[i2] = mo8457l.mo9036C(this.f16288g.mo7509b(mo8457l));
            }
            c2244r0Arr[i] = new C2244r0(c2503v0Arr);
        }
        return new C2247s0(c2244r0Arr);
    }

    /* renamed from: D */
    private static C2503v0 m18659D(C2503v0 c2503v0, C2503v0 c2503v02, boolean z) {
        String m12066d;
        String str;
        if (c2503v0 == null) {
            return c2503v02;
        }
        int m12074l = C2470x.m12074l(c2503v02.f10662l);
        if (C2458p0.m11910I(c2503v0.f10659i, m12074l) == 1) {
            m12066d = C2458p0.m11912J(c2503v0.f10659i, m12074l);
            str = C2470x.m12069g(m12066d);
        } else {
            m12066d = C2470x.m12066d(c2503v0.f10659i, c2503v02.f10662l);
            str = c2503v02.f10662l;
        }
        C2503v0.C2505b mo9062Q = c2503v02.mo9043l().mo9064S(c2503v0.f10651a).mo9066U(c2503v0.f10652b).mo9067V(c2503v0.f10653c).mo9078g0(c2503v0.f10654d).mo9074c0(c2503v0.f10655e).mo9052G(z ? c2503v0.f10656f : -1).mo9071Z(z ? c2503v0.f10657g : -1).mo9054I(m12066d).mo9081j0(c2503v0.f10667q).mo9062Q(c2503v0.f10668r);
        if (str != null) {
            mo9062Q.mo9076e0(str);
        }
        int i = c2503v0.f10675y;
        if (i != -1) {
            mo9062Q.mo9053H(i);
        }
        C2092a c2092a = c2503v0.f10660j;
        if (c2092a != null) {
            C2092a c2092a2 = c2503v02.f10660j;
            if (c2092a2 != null) {
                c2092a = c2092a2.mo7968C(c2092a);
            }
            mo9062Q.mo9069X(c2092a);
        }
        return mo9062Q.mo9050E();
    }

    /* renamed from: E */
    private void m18660E(int i) {
        C2427f.m11767f(!this.f16291j.mo15729j());
        while (true) {
            if (i >= this.f16295n.size()) {
                i = -1;
                break;
            } else if (m18681y(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = m18664I().f9691h;
        C4302m m18661F = m18661F(i);
        if (this.f16295n.isEmpty()) {
            this.f16275S = this.f16274R;
        } else {
            ((C4302m) C2733v.m13405b(this.f16295n)).mo15212o();
        }
        this.f16278V = false;
        this.f16292k.mo8319D(this.f16259A, m18661F.f9690g, j);
    }

    /* renamed from: F */
    private C4302m m18661F(int i) {
        C4302m c4302m = this.f16295n.get(i);
        ArrayList<C4302m> arrayList = this.f16295n;
        C2458p0.m11909H0(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.f16303v.length; i2++) {
            this.f16303v[i2].mo8426t(c4302m.mo15210m(i2));
        }
        return c4302m;
    }

    /* renamed from: G */
    private boolean m18662G(C4302m c4302m) {
        int i = c4302m.f16218l;
        int length = this.f16303v.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f16272P[i2] && this.f16303v[i2].mo8408O() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: H */
    private static boolean m18663H(C2503v0 c2503v0, C2503v0 c2503v02) {
        String str = c2503v0.f10662l;
        String str2 = c2503v02.f10662l;
        int m12074l = C2470x.m12074l(str);
        if (m12074l != 3) {
            return m12074l == C2470x.m12074l(str2);
        } else if (!C2458p0.m11948b(str, str2)) {
            return false;
        } else {
            return (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || c2503v0.f10648D == c2503v02.f10648D;
        }
    }

    /* renamed from: I */
    private C4302m m18664I() {
        ArrayList<C4302m> arrayList = this.f16295n;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: J */
    private AbstractC1849b0 m18665J(int i, int i2) {
        C2427f.m11762a(f16258a.contains(Integer.valueOf(i2)));
        int i3 = this.f16306y.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.f16305x.add(Integer.valueOf(i2))) {
            this.f16304w[i3] = i;
        }
        return this.f16304w[i3] == i ? this.f16303v[i3] : m18656A(i, i2);
    }

    /* renamed from: K */
    private static int m18666K(int i) {
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: L */
    private void m18667L(C4302m c4302m) {
        C4310d[] c4310dArr;
        this.f16282Z = c4302m;
        this.f16264H = c4302m.f9687d;
        this.f16275S = -9223372036854775807L;
        this.f16295n.add(c4302m);
        AbstractC2716q.C2717a m13325k = AbstractC2716q.m13325k();
        for (C4310d c4310d : this.f16303v) {
            m13325k.mo9747d(Integer.valueOf(c4310d.mo8403F()));
        }
        c4302m.mo15211n(this, m13325k.mo9748e());
        for (C4310d c4310d2 : this.f16303v) {
            c4310d2.mo15248h0(c4302m);
            if (c4302m.f16221o) {
                c4310d2.mo8421e0();
            }
        }
    }

    /* renamed from: M */
    private static boolean m18668M(AbstractC2264e abstractC2264e) {
        return abstractC2264e instanceof C4302m;
    }

    /* renamed from: N */
    private boolean m18669N() {
        return this.f16275S != -9223372036854775807L;
    }

    @EnsuresNonNull({"trackGroupToSampleQueueIndex"})
    @RequiresNonNull({"trackGroups"})
    /* renamed from: R */
    private void m18672R() {
        int i = this.f16267K.f9634b;
        int[] iArr = new int[i];
        this.f16269M = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                C4310d[] c4310dArr = this.f16303v;
                if (i3 >= c4310dArr.length) {
                    break;
                } else if (m18663H((C2503v0) C2427f.m11769h(c4310dArr[i3].mo8402E()), this.f16267K.mo8468l(i2).mo8457l(0))) {
                    this.f16269M[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<C4305p> it = this.f16300s.iterator();
        while (it.hasNext()) {
            it.next().mo15221b();
        }
    }

    /* renamed from: S */
    public void m18673S() {
        if (this.f16266J || this.f16269M != null || !this.f16261C) {
            return;
        }
        for (C4310d c4310d : this.f16303v) {
            if (c4310d.mo8402E() == null) {
                return;
            }
        }
        if (this.f16267K != null) {
            m18672R();
            return;
        }
        m18680x();
        m18677k0();
        this.f16284c.onPrepared();
    }

    /* renamed from: b0 */
    public void m18674b0() {
        this.f16261C = true;
        m18673S();
    }

    /* renamed from: f0 */
    private void m18675f0() {
        for (C4310d c4310d : this.f16303v) {
            c4310d.mo8413U(this.f16276T);
        }
        this.f16276T = false;
    }

    /* renamed from: g0 */
    private boolean m18676g0(long j) {
        int length = this.f16303v.length;
        for (int i = 0; i < length; i++) {
            if (!this.f16303v[i].mo8415X(j, false) && (this.f16273Q[i] || !this.f16271O)) {
                return false;
            }
        }
        return true;
    }

    @RequiresNonNull({"trackGroups", "optionalTrackGroups"})
    /* renamed from: k0 */
    private void m18677k0() {
        this.f16262D = true;
    }

    /* renamed from: p0 */
    private void m18678p0(AbstractC2231n0[] abstractC2231n0Arr) {
        this.f16300s.clear();
        for (AbstractC2231n0 abstractC2231n0 : abstractC2231n0Arr) {
            if (abstractC2231n0 != null) {
                this.f16300s.add((C4305p) abstractC2231n0);
            }
        }
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups"})
    /* renamed from: v */
    private void m18679v() {
        C2427f.m11767f(this.f16262D);
        C2427f.m11766e(this.f16267K);
        C2427f.m11766e(this.f16268L);
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups", "trackGroupToSampleQueueIndex"})
    /* renamed from: x */
    private void m18680x() {
        int length = this.f16303v.length;
        boolean z = false;
        int i = 0;
        int i2 = 7;
        int i3 = -1;
        while (true) {
            int i4 = 2;
            if (i >= length) {
                break;
            }
            String str = ((C2503v0) C2427f.m11769h(this.f16303v[i].mo8402E())).f10662l;
            if (!C2470x.m12081s(str)) {
                i4 = C2470x.m12078p(str) ? 1 : C2470x.m12080r(str) ? 3 : 7;
            }
            if (m18666K(i4) > m18666K(i2)) {
                i3 = i;
                i2 = i4;
            } else if (i4 == i2 && i3 != -1) {
                i3 = -1;
            }
            i++;
        }
        C2244r0 mo15198i = this.f16285d.mo15198i();
        int i5 = mo15198i.f9622a;
        this.f16270N = -1;
        this.f16269M = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.f16269M[i6] = i6;
        }
        C2244r0[] c2244r0Arr = new C2244r0[length];
        for (int i7 = 0; i7 < length; i7++) {
            C2503v0 c2503v0 = (C2503v0) C2427f.m11769h(this.f16303v[i7].mo8402E());
            if (i7 == i3) {
                C2503v0[] c2503v0Arr = new C2503v0[i5];
                if (i5 == 1) {
                    c2503v0Arr[0] = c2503v0.mo9039G(mo15198i.mo8457l(0));
                } else {
                    for (int i8 = 0; i8 < i5; i8++) {
                        c2503v0Arr[i8] = m18659D(mo15198i.mo8457l(i8), c2503v0, true);
                    }
                }
                c2244r0Arr[i7] = new C2244r0(c2503v0Arr);
                this.f16270N = i7;
            } else {
                c2244r0Arr[i7] = new C2244r0(m18659D((i2 != 2 || !C2470x.m12078p(c2503v0.f10662l)) ? null : this.f16287f, c2503v0, false));
            }
        }
        this.f16267K = m18658C(c2244r0Arr);
        if (this.f16268L == null) {
            z = true;
        }
        C2427f.m11767f(z);
        this.f16268L = Collections.emptySet();
    }

    /* renamed from: y */
    private boolean m18681y(int i) {
        for (int i2 = i; i2 < this.f16295n.size(); i2++) {
            if (this.f16295n.get(i2).f16221o) {
                return false;
            }
        }
        C4302m c4302m = this.f16295n.get(i);
        for (int i3 = 0; i3 < this.f16303v.length; i3++) {
            if (this.f16303v[i3].mo8400B() > c4302m.mo15210m(i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O */
    public boolean mo15223O(int i) {
        return !m18669N() && this.f16303v[i].mo8406J(this.f16278V);
    }

    /* renamed from: T */
    public void mo15224T() {
        this.f16291j.mo15042a();
        this.f16285d.mo15201m();
    }

    /* renamed from: U */
    public void mo15225U(int i) {
        mo15224T();
        this.f16303v[i].mo8407L();
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: V */
    public void mo8364k(AbstractC2264e abstractC2264e, long j, long j2, boolean z) {
        this.f16302u = null;
        C2279w c2279w = new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, abstractC2264e.mo8502f(), abstractC2264e.mo8501e(), j, j2, abstractC2264e.mo8499b());
        this.f16290i.mo15718b(abstractC2264e.f9684a);
        this.f16292k.mo8332r(c2279w, abstractC2264e.f9686c, this.f16283b, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h);
        if (!z) {
            if (m18669N() || this.f16263G == 0) {
                m18675f0();
            }
            if (this.f16263G <= 0) {
                return;
            }
            this.f16284c.mo8433i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: W */
    public void mo8365l(AbstractC2264e abstractC2264e, long j, long j2) {
        this.f16302u = null;
        this.f16285d.mo15202n(abstractC2264e);
        C2279w c2279w = new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, abstractC2264e.mo8502f(), abstractC2264e.mo8501e(), j, j2, abstractC2264e.mo8499b());
        this.f16290i.mo15718b(abstractC2264e.f9684a);
        this.f16292k.mo8335u(c2279w, abstractC2264e.f9686c, this.f16283b, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h);
        if (!this.f16262D) {
            mo8280c(this.f16274R);
        } else {
            this.f16284c.mo8433i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: X */
    public C4490f0.C4493c mo8366t(AbstractC2264e abstractC2264e, long j, long j2, IOException iOException, int i) {
        C4490f0.C4493c m19458h;
        int i2;
        boolean m18668M = m18668M(abstractC2264e);
        if (!m18668M || ((C4302m) abstractC2264e).mo15213q() || !(iOException instanceof AbstractC4476c0.C4482f) || !((i2 = ((AbstractC4476c0.C4482f) iOException).f17334c) == 410 || i2 == 404)) {
            long mo8499b = abstractC2264e.mo8499b();
            C2279w c2279w = new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, abstractC2264e.mo8502f(), abstractC2264e.mo8501e(), j, j2, mo8499b);
            AbstractC4487e0.C4488a c4488a = new AbstractC4487e0.C4488a(c2279w, new C2189a0(abstractC2264e.f9686c, this.f16283b, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, C1838i0.m8818d(abstractC2264e.f9690g), C1838i0.m8818d(abstractC2264e.f9691h)), iOException, i);
            long mo15719c = this.f16290i.mo15719c(c4488a);
            boolean z = false;
            boolean mo15200l = mo15719c != -9223372036854775807L ? this.f16285d.mo15200l(abstractC2264e, mo15719c) : false;
            if (mo15200l) {
                if (m18668M && mo8499b == 0) {
                    ArrayList<C4302m> arrayList = this.f16295n;
                    if (arrayList.remove(arrayList.size() - 1) == abstractC2264e) {
                        z = true;
                    }
                    C2427f.m11767f(z);
                    if (this.f16295n.isEmpty()) {
                        this.f16275S = this.f16274R;
                    } else {
                        ((C4302m) C2733v.m13405b(this.f16295n)).mo15212o();
                    }
                }
                m19458h = C4490f0.f17349c;
            } else {
                long mo15717a = this.f16290i.mo15717a(c4488a);
                m19458h = mo15717a != -9223372036854775807L ? C4490f0.m19458h(false, mo15717a) : C4490f0.f17350d;
            }
            C4490f0.C4493c c4493c = m19458h;
            boolean z2 = !c4493c.mo15734c();
            this.f16292k.mo8337w(c2279w, abstractC2264e.f9686c, this.f16283b, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h, iOException, z2);
            if (z2) {
                this.f16302u = null;
                this.f16290i.mo15718b(abstractC2264e.f9684a);
            }
            if (mo15200l) {
                if (!this.f16262D) {
                    mo8280c(this.f16274R);
                } else {
                    this.f16284c.mo8433i(this);
                }
            }
            return c4493c;
        }
        return C4490f0.f17347a;
    }

    /* renamed from: Y */
    public void mo15229Y() {
        this.f16305x.clear();
    }

    /* renamed from: Z */
    public boolean mo15230Z(Uri uri, long j) {
        return this.f16285d.mo15203o(uri, j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.C2226m0.AbstractC2228b
    /* renamed from: a */
    public void mo8359a(C2503v0 c2503v0) {
        this.f16299r.post(this.f16297p);
    }

    /* renamed from: a0 */
    public void mo15231a0() {
        if (this.f16295n.isEmpty()) {
            return;
        }
        C4302m c4302m = (C4302m) C2733v.m13405b(this.f16295n);
        int mo15195b = this.f16285d.mo15195b(c4302m);
        if (mo15195b == 1) {
            c4302m.mo15214v();
        } else if (mo15195b != 2 || this.f16278V || !this.f16291j.mo15729j()) {
        } else {
            this.f16291j.mo15726f();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        if (m18669N()) {
            return this.f16275S;
        }
        if (!this.f16278V) {
            return m18664I().f9691h;
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        List<C4302m> list;
        long max;
        if (this.f16278V || this.f16291j.mo15729j() || this.f16291j.mo15728i()) {
            return false;
        }
        if (m18669N()) {
            list = Collections.emptyList();
            max = this.f16275S;
            for (C4310d c4310d : this.f16303v) {
                c4310d.mo8417Z(this.f16275S);
            }
        } else {
            list = this.f16296o;
            C4302m m18664I = m18664I();
            max = m18664I.mo8526h() ? m18664I.f9691h : Math.max(this.f16274R, m18664I.f9690g);
        }
        List<C4302m> list2 = list;
        this.f16285d.mo15196d(j, max, list2, this.f16262D || !list2.isEmpty(), this.f16294m);
        C4293i.C4295b c4295b = this.f16294m;
        boolean z = c4295b.f16192b;
        AbstractC2264e abstractC2264e = c4295b.f16191a;
        Uri uri = c4295b.f16193c;
        c4295b.mo15209a();
        if (z) {
            this.f16275S = -9223372036854775807L;
            this.f16278V = true;
            return true;
        } else if (abstractC2264e == null) {
            if (uri != null) {
                this.f16284c.mo15218j(uri);
            }
            return false;
        } else {
            if (m18668M(abstractC2264e)) {
                m18667L((C4302m) abstractC2264e);
            }
            this.f16302u = abstractC2264e;
            this.f16292k.mo8316A(new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, this.f16291j.mo15733n(abstractC2264e, this, this.f16290i.mo15720d(abstractC2264e.f9686c))), abstractC2264e.f9686c, this.f16283b, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h);
            return true;
        }
    }

    /* renamed from: c0 */
    public void mo15232c0(C2244r0[] c2244r0Arr, int i, int... iArr) {
        this.f16267K = m18658C(c2244r0Arr);
        this.f16268L = new HashSet();
        for (int i2 : iArr) {
            this.f16268L.add(this.f16267K.mo8468l(i2));
        }
        this.f16270N = i;
        Handler handler = this.f16299r;
        final AbstractC4308b abstractC4308b = this.f16284c;
        Objects.requireNonNull(abstractC4308b);
        handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.c
            @Override // java.lang.Runnable
            public final void run() {
                abstractC4308b.onPrepared();
            }
        });
        m18677k0();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        return this.f16291j.mo15729j();
    }

    /* renamed from: d0 */
    public int mo15233d0(int i, C2508w0 c2508w0, C1748f c1748f, boolean z) {
        if (m18669N()) {
            return -3;
        }
        int i2 = 0;
        if (!this.f16295n.isEmpty()) {
            int i3 = 0;
            while (i3 < this.f16295n.size() - 1 && m18662G(this.f16295n.get(i3))) {
                i3++;
            }
            C2458p0.m11909H0(this.f16295n, 0, i3);
            C4302m c4302m = this.f16295n.get(0);
            C2503v0 c2503v0 = c4302m.f9687d;
            if (!c2503v0.equals(this.f16265I)) {
                this.f16292k.mo8323c(this.f16283b, c2503v0, c4302m.f9688e, c4302m.f9689f, c4302m.f9690g);
            }
            this.f16265I = c2503v0;
        }
        if (!this.f16295n.isEmpty() && !this.f16295n.get(0).mo15213q()) {
            return -3;
        }
        int mo8410Q = this.f16303v[i].mo8410Q(c2508w0, c1748f, z, this.f16278V);
        if (mo8410Q == -5) {
            C2503v0 c2503v02 = (C2503v0) C2427f.m11766e(c2508w0.f10716b);
            if (i == this.f16260B) {
                int mo8408O = this.f16303v[i].mo8408O();
                while (i2 < this.f16295n.size() && this.f16295n.get(i2).f16218l != mo8408O) {
                    i2++;
                }
                c2503v02 = c2503v02.mo9039G(i2 < this.f16295n.size() ? this.f16295n.get(i2).f9687d : (C2503v0) C2427f.m11766e(this.f16264H));
            }
            c2508w0.f10716b = c2503v02;
        }
        return mo8410Q;
    }

    /* renamed from: e0 */
    public void mo15234e0() {
        if (this.f16262D) {
            for (C4310d c4310d : this.f16303v) {
                c4310d.mo8409P();
            }
        }
        this.f16291j.mo15732m(this);
        this.f16299r.removeCallbacksAndMessages(null);
        this.f16266J = true;
        this.f16300s.clear();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: f */
    public AbstractC1849b0 mo7663f(int i, int i2) {
        AbstractC1849b0 abstractC1849b0;
        if (!f16258a.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                AbstractC1849b0[] abstractC1849b0Arr = this.f16303v;
                if (i3 >= abstractC1849b0Arr.length) {
                    abstractC1849b0 = null;
                    break;
                } else if (this.f16304w[i3] == i) {
                    abstractC1849b0 = abstractC1849b0Arr[i3];
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            abstractC1849b0 = m18665J(i, i2);
        }
        if (abstractC1849b0 == null) {
            if (this.f16279W) {
                return m18656A(i, i2);
            }
            abstractC1849b0 = m18657B(i, i2);
        }
        if (i2 == 5) {
            if (this.f16307z == null) {
                this.f16307z = new C4309c(abstractC1849b0, this.f16293l);
            }
            return this.f16307z;
        }
        return abstractC1849b0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        ArrayList<C4302m> arrayList;
        if (this.f16278V) {
            return Long.MIN_VALUE;
        }
        if (m18669N()) {
            return this.f16275S;
        }
        long j = this.f16274R;
        C4302m m18664I = m18664I();
        if (!m18664I.mo8526h()) {
            m18664I = this.f16295n.size() > 1 ? this.f16295n.get(arrayList.size() - 2) : null;
        }
        if (m18664I != null) {
            j = Math.max(j, m18664I.f9691h);
        }
        if (this.f16261C) {
            for (C4310d c4310d : this.f16303v) {
                j = Math.max(j, c4310d.mo8430y());
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
        if (this.f16291j.mo15728i() || m18669N()) {
            return;
        }
        if (this.f16291j.mo15729j()) {
            C2427f.m11766e(this.f16302u);
            if (!this.f16285d.mo15207t(j, this.f16302u, this.f16296o)) {
                return;
            }
            this.f16291j.mo15726f();
            return;
        }
        int size = this.f16296o.size();
        while (size > 0 && this.f16285d.mo15195b(this.f16296o.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f16296o.size()) {
            m18660E(size);
        }
        int mo15197g = this.f16285d.mo15197g(j, this.f16296o);
        if (mo15197g >= this.f16295n.size()) {
            return;
        }
        m18660E(mo15197g);
    }

    /* renamed from: h0 */
    public boolean mo15235h0(long j, boolean z) {
        this.f16274R = j;
        if (m18669N()) {
            this.f16275S = j;
            return true;
        }
        if (this.f16261C && !z && m18676g0(j)) {
            return false;
        }
        this.f16275S = j;
        this.f16278V = false;
        this.f16295n.clear();
        if (this.f16291j.mo15729j()) {
            if (this.f16261C) {
                for (C4310d c4310d : this.f16303v) {
                    c4310d.mo8424q();
                }
            }
            this.f16291j.mo15726f();
        } else {
            this.f16291j.mo15727g();
            m18675f0();
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: i */
    public void mo7664i(AbstractC2042y abstractC2042y) {
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo15236i0(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        boolean z3;
        m18679v();
        int i = this.f16263G;
        int i2 = 0;
        for (int i3 = 0; i3 < abstractC2399hArr.length; i3++) {
            C4305p c4305p = (C4305p) abstractC2231n0Arr[i3];
            if (c4305p != null && (abstractC2399hArr[i3] == null || !zArr[i3])) {
                this.f16263G--;
                c4305p.mo15222d();
                abstractC2231n0Arr[i3] = null;
            }
        }
        boolean z4 = z || (!this.f16277U ? j != this.f16274R : i == 0);
        AbstractC2399h mo15199j = this.f16285d.mo15199j();
        boolean z5 = z4;
        AbstractC2399h abstractC2399h = mo15199j;
        for (int i4 = 0; i4 < abstractC2399hArr.length; i4++) {
            AbstractC2399h abstractC2399h2 = abstractC2399hArr[i4];
            if (abstractC2399h2 != null) {
                int mo8463C = this.f16267K.mo8463C(abstractC2399h2.mo8742a());
                if (mo8463C == this.f16270N) {
                    this.f16285d.mo15206s(abstractC2399h2);
                    abstractC2399h = abstractC2399h2;
                }
                if (abstractC2231n0Arr[i4] == null) {
                    this.f16263G++;
                    abstractC2231n0Arr[i4] = new C4305p(this, mo8463C);
                    zArr2[i4] = true;
                    if (this.f16269M != null) {
                        ((C4305p) abstractC2231n0Arr[i4]).mo15221b();
                        if (!z5) {
                            C4310d c4310d = this.f16303v[this.f16269M[mo8463C]];
                            z5 = !c4310d.mo8415X(j, true) && c4310d.mo8400B() != 0;
                        }
                    }
                }
            }
        }
        if (this.f16263G == 0) {
            this.f16285d.mo15204p();
            this.f16265I = null;
            this.f16276T = true;
            this.f16295n.clear();
            if (this.f16291j.mo15729j()) {
                if (this.f16261C) {
                    C4310d[] c4310dArr = this.f16303v;
                    int length = c4310dArr.length;
                    while (i2 < length) {
                        c4310dArr[i2].mo8424q();
                        i2++;
                    }
                }
                this.f16291j.mo15726f();
            } else {
                m18675f0();
            }
        } else {
            if (!this.f16295n.isEmpty() && !C2458p0.m11948b(abstractC2399h, mo15199j)) {
                if (!this.f16277U) {
                    long j2 = 0;
                    if (j < 0) {
                        j2 = -j;
                    }
                    C4302m m18664I = m18664I();
                    abstractC2399h.mo8733l(j, j2, -9223372036854775807L, this.f16296o, this.f16285d.mo15194a(m18664I, j));
                    if (abstractC2399h.mo8752m() == this.f16285d.mo15198i().mo8453C(m18664I.f9687d)) {
                        z3 = false;
                        if (z3) {
                            this.f16276T = true;
                            z2 = true;
                            z5 = true;
                            if (z5) {
                                mo15235h0(j, z2);
                                while (i2 < abstractC2231n0Arr.length) {
                                    if (abstractC2231n0Arr[i2] != null) {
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
        m18678p0(abstractC2231n0Arr);
        this.f16277U = true;
        return z5;
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4496f
    /* renamed from: j */
    public void mo8363j() {
        for (C4310d c4310d : this.f16303v) {
            c4310d.mo8411R();
        }
    }

    /* renamed from: j0 */
    public void mo15237j0(C1818t c1818t) {
        if (!C2458p0.m11948b(this.f16281Y, c1818t)) {
            this.f16281Y = c1818t;
            int i = 0;
            while (true) {
                C4310d[] c4310dArr = this.f16303v;
                if (i >= c4310dArr.length) {
                    return;
                }
                if (this.f16273Q[i]) {
                    c4310dArr[i].mo15247g0(c1818t);
                }
                i++;
            }
        }
    }

    /* renamed from: l0 */
    public void mo15238l0(boolean z) {
        this.f16285d.mo15205r(z);
    }

    /* renamed from: m */
    public void mo15239m() {
        mo15224T();
        if (!this.f16278V || this.f16262D) {
            return;
        }
        throw new C1834h1("Loading finished before preparation is complete.");
    }

    /* renamed from: m0 */
    public void mo15240m0(long j) {
        if (this.f16280X != j) {
            this.f16280X = j;
            for (C4310d c4310d : this.f16303v) {
                c4310d.mo8416Y(j);
            }
        }
    }

    /* renamed from: n0 */
    public int mo15241n0(int i, long j) {
        int i2 = 0;
        if (m18669N()) {
            return 0;
        }
        C4310d c4310d = this.f16303v[i];
        int mo8401D = c4310d.mo8401D(j, this.f16278V);
        int mo8400B = c4310d.mo8400B();
        while (true) {
            if (i2 >= this.f16295n.size()) {
                break;
            }
            C4302m c4302m = this.f16295n.get(i2);
            int mo15210m = this.f16295n.get(i2).mo15210m(i);
            if (mo8400B + mo8401D <= mo15210m) {
                break;
            } else if (!c4302m.mo15213q()) {
                mo8401D = mo15210m - mo8400B;
                break;
            } else {
                i2++;
            }
        }
        c4310d.mo8419c0(mo8401D);
        return mo8401D;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: o */
    public void mo7665o() {
        this.f16279W = true;
        this.f16299r.post(this.f16298q);
    }

    /* renamed from: o0 */
    public void mo15242o0(int i) {
        m18679v();
        C2427f.m11766e(this.f16269M);
        int i2 = this.f16269M[i];
        C2427f.m11767f(this.f16272P[i2]);
        this.f16272P[i2] = false;
    }

    /* renamed from: s */
    public C2247s0 mo15243s() {
        m18679v();
        return this.f16267K;
    }

    /* renamed from: u */
    public void mo15244u(long j, boolean z) {
        if (!this.f16261C || m18669N()) {
            return;
        }
        int length = this.f16303v.length;
        for (int i = 0; i < length; i++) {
            this.f16303v[i].mo8423p(j, z, this.f16272P[i]);
        }
    }

    /* renamed from: w */
    public int mo15245w(int i) {
        m18679v();
        C2427f.m11766e(this.f16269M);
        int i2 = this.f16269M[i];
        if (i2 == -1) {
            return this.f16268L.contains(this.f16267K.mo8468l(i)) ? -3 : -2;
        }
        boolean[] zArr = this.f16272P;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: z */
    public void mo15246z() {
        if (!this.f16262D) {
            mo8280c(this.f16274R);
        }
    }
}
