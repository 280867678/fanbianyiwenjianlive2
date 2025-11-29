package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.C4293i;
import com.google.android.exoplayer2.source.hls.p321v.C4327g;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.C1869g;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2132h;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2140l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2456o0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.m */
/* loaded from: classes.dex */
public final class C4302m extends AbstractC2275m {

    /* renamed from: k */
    private static final AtomicInteger f16205k = new AtomicInteger();

    /* renamed from: A */
    private final C2419b0 f16206A;

    /* renamed from: B */
    private final boolean f16207B;

    /* renamed from: C */
    private final boolean f16208C;

    /* renamed from: D */
    private AbstractC4303n f16209D;

    /* renamed from: E */
    private C4306q f16210E;

    /* renamed from: F */
    private int f16211F;

    /* renamed from: G */
    private boolean f16212G;

    /* renamed from: H */
    private volatile boolean f16213H;

    /* renamed from: I */
    private boolean f16214I;

    /* renamed from: J */
    private AbstractC2716q<Integer> f16215J;

    /* renamed from: K */
    private boolean f16216K;

    /* renamed from: L */
    private boolean f16217L;

    /* renamed from: l */
    public final int f16218l;

    /* renamed from: m */
    public final int f16219m;

    /* renamed from: n */
    public final Uri f16220n;

    /* renamed from: o */
    public final boolean f16221o;

    /* renamed from: p */
    public final int f16222p;

    /* renamed from: q */
    private final AbstractC4554o f16223q;

    /* renamed from: r */
    private final C4558r f16224r;

    /* renamed from: s */
    private final AbstractC4303n f16225s;

    /* renamed from: t */
    private final boolean f16226t;

    /* renamed from: u */
    private final boolean f16227u;

    /* renamed from: v */
    private final C2449m0 f16228v;

    /* renamed from: w */
    private final AbstractC4300k f16229w;

    /* renamed from: x */
    private final List<C2503v0> f16230x;

    /* renamed from: y */
    private final C1818t f16231y;

    /* renamed from: z */
    private final C2132h f16232z;

    private C4302m(AbstractC4300k abstractC4300k, AbstractC4554o abstractC4554o, C4558r c4558r, C2503v0 c2503v0, boolean z, AbstractC4554o abstractC4554o2, C4558r c4558r2, boolean z2, Uri uri, List<C2503v0> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, C2449m0 c2449m0, C1818t c1818t, AbstractC4303n abstractC4303n, C2132h c2132h, C2419b0 c2419b0, boolean z6) {
        super(abstractC4554o, c4558r, c2503v0, i, obj, j, j2, j3);
        this.f16207B = z;
        this.f16222p = i2;
        this.f16217L = z3;
        this.f16219m = i3;
        this.f16224r = c4558r2;
        this.f16223q = abstractC4554o2;
        this.f16212G = c4558r2 != null;
        this.f16208C = z2;
        this.f16220n = uri;
        this.f16226t = z5;
        this.f16228v = c2449m0;
        this.f16227u = z4;
        this.f16229w = abstractC4300k;
        this.f16230x = list;
        this.f16231y = c1818t;
        this.f16225s = abstractC4303n;
        this.f16232z = c2132h;
        this.f16206A = c2419b0;
        this.f16221o = z6;
        this.f16215J = AbstractC2716q.m13328p();
        this.f16218l = f16205k.getAndIncrement();
    }

    /* renamed from: i */
    private static AbstractC4554o m18601i(AbstractC4554o abstractC4554o, byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            C2427f.m11766e(bArr2);
            return new C4287d(abstractC4554o, bArr, bArr2);
        }
        return abstractC4554o;
    }

    /* renamed from: j */
    public static C4302m m18602j(AbstractC4300k abstractC4300k, AbstractC4554o abstractC4554o, C2503v0 c2503v0, long j, C4327g c4327g, C4293i.C4298e c4298e, Uri uri, List<C2503v0> list, int i, Object obj, boolean z, C4316t c4316t, C4302m c4302m, byte[] bArr, byte[] bArr2) {
        boolean z2;
        AbstractC4554o abstractC4554o2;
        C4558r c4558r;
        boolean z3;
        int i2;
        C2132h c2132h;
        C2419b0 c2419b0;
        AbstractC4303n abstractC4303n;
        boolean z4;
        AbstractC4303n abstractC4303n2;
        C4327g.C4332e c4332e = c4298e.f16198a;
        C4558r mo15866a = new C4558r.C4560b().mo15874i(C2456o0.m11890d(c4327g.f16429a, c4332e.f16413a)).mo15873h(c4332e.f16421i).mo15872g(c4332e.f16422j).mo15867b(c4298e.f16201d ? 8 : 0).mo15866a();
        boolean z5 = bArr != null;
        AbstractC4554o m18601i = m18601i(abstractC4554o, bArr, z5 ? m18604l((String) C2427f.m11766e(c4332e.f16420h)) : null);
        C4327g.C4331d c4331d = c4332e.f16414b;
        if (c4331d != null) {
            boolean z6 = bArr2 != null;
            byte[] m18604l = z6 ? m18604l((String) C2427f.m11766e(c4331d.f16420h)) : null;
            z2 = z5;
            c4558r = new C4558r(C2456o0.m11890d(c4327g.f16429a, c4331d.f16413a), c4331d.f16421i, c4331d.f16422j);
            abstractC4554o2 = m18601i(abstractC4554o, bArr2, m18604l);
            z3 = z6;
        } else {
            z2 = z5;
            abstractC4554o2 = null;
            c4558r = null;
            z3 = false;
        }
        long j2 = j + c4332e.f16417e;
        long j3 = j2 + c4332e.f16415c;
        int i3 = c4327g.f16393h + c4332e.f16416d;
        if (c4302m != null) {
            boolean z7 = uri.equals(c4302m.f16220n) && c4302m.f16214I;
            C2132h c2132h2 = c4302m.f16232z;
            C2419b0 c2419b02 = c4302m.f16206A;
            boolean z8 = !(z7 || (m18605p(c4298e, c4327g) && j2 >= c4302m.f9691h));
            if (!z7 || c4302m.f16216K) {
                i2 = i3;
            } else {
                i2 = i3;
                if (c4302m.f16219m == i2) {
                    abstractC4303n2 = c4302m.f16209D;
                    z4 = z8;
                    abstractC4303n = abstractC4303n2;
                    c2132h = c2132h2;
                    c2419b0 = c2419b02;
                }
            }
            abstractC4303n2 = null;
            z4 = z8;
            abstractC4303n = abstractC4303n2;
            c2132h = c2132h2;
            c2419b0 = c2419b02;
        } else {
            i2 = i3;
            c2132h = new C2132h();
            c2419b0 = new C2419b0(10);
            abstractC4303n = null;
            z4 = false;
        }
        return new C4302m(abstractC4300k, m18601i, mo15866a, c2503v0, z2, abstractC4554o2, c4558r, z3, uri, list, i, obj, j2, j3, c4298e.f16199b, c4298e.f16200c, !c4298e.f16201d, i2, c4332e.f16423k, z, c4316t.mo15266a(i2), c4332e.f16418f, abstractC4303n, c2132h, c2419b0, z4);
    }

    @RequiresNonNull({"output"})
    /* renamed from: k */
    private void m18603k(AbstractC4554o abstractC4554o, C4558r c4558r, boolean z) {
        C4558r mo15863e;
        long position;
        long j;
        boolean z2 = false;
        if (z) {
            if (this.f16211F != 0) {
                z2 = true;
            }
            mo15863e = c4558r;
        } else {
            mo15863e = c4558r.mo15863e(this.f16211F);
        }
        try {
            C1869g m18609u = m18609u(abstractC4554o, mo15863e);
            if (z2) {
                m18609u.mo7651l(this.f16211F);
            }
            do {
                try {
                    if (this.f16213H) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.f9687d.f10655e & 16384) == 0) {
                        throw e;
                    }
                    this.f16209D.mo15183c();
                    position = m18609u.getPosition();
                    j = c4558r.f17534g;
                }
            } while (this.f16209D.mo15181a(m18609u));
            position = m18609u.getPosition();
            j = c4558r.f17534g;
            this.f16211F = (int) (position - j);
        } finally {
            C2458p0.m11970m(abstractC4554o);
        }
    }

    /* renamed from: l */
    private static byte[] m18604l(String str) {
        if (C2458p0.m11935U0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    /* renamed from: p */
    private static boolean m18605p(C4293i.C4298e c4298e, C4327g c4327g) {
        C4327g.C4332e c4332e = c4298e.f16198a;
        return c4332e instanceof C4327g.C4329b ? ((C4327g.C4329b) c4332e).f16406l || (c4298e.f16200c == 0 && c4327g.f16431c) : c4327g.f16431c;
    }

    @RequiresNonNull({"output"})
    /* renamed from: r */
    private void m18606r() {
        if (!this.f16226t) {
            try {
                this.f16228v.mo8962k();
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        } else if (this.f16228v.mo8957c() == Long.MAX_VALUE) {
            this.f16228v.mo8961h(this.f9690g);
        }
        m18603k(this.f9692i, this.f9685b, this.f16207B);
    }

    @RequiresNonNull({"output"})
    /* renamed from: s */
    private void m18607s() {
        if (!this.f16212G) {
            return;
        }
        C2427f.m11766e(this.f16223q);
        C2427f.m11766e(this.f16224r);
        m18603k(this.f16223q, this.f16224r, this.f16208C);
        this.f16211F = 0;
        this.f16212G = false;
    }

    /* renamed from: t */
    private long m18608t(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7650k();
        try {
            this.f16206A.mo8861L(10);
            abstractC1910k.mo7653o(this.f16206A.mo8870d(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f16206A.mo8856G() != 4801587) {
            return -9223372036854775807L;
        }
        this.f16206A.mo8866Q(3);
        int mo8852C = this.f16206A.mo8852C();
        int i = mo8852C + 10;
        if (i > this.f16206A.mo8868b()) {
            byte[] mo8870d = this.f16206A.mo8870d();
            this.f16206A.mo8861L(i);
            System.arraycopy(mo8870d, 0, this.f16206A.mo8870d(), 0, 10);
        }
        abstractC1910k.mo7653o(this.f16206A.mo8870d(), 10, mo8852C);
        C2092a mo8087d = this.f16232z.mo8087d(this.f16206A.mo8870d(), mo8852C);
        if (mo8087d == null) {
            return -9223372036854775807L;
        }
        int mo7970E = mo8087d.mo7970E();
        for (int i2 = 0; i2 < mo7970E; i2++) {
            C2092a.AbstractC2094b mo7969D = mo8087d.mo7969D(i2);
            if (mo7969D instanceof C2140l) {
                C2140l c2140l = (C2140l) mo7969D;
                if ("com.apple.streaming.transportStreamTimestamp".equals(c2140l.f9288b)) {
                    System.arraycopy(c2140l.f9289c, 0, this.f16206A.mo8870d(), 0, 8);
                    this.f16206A.mo8865P(0);
                    this.f16206A.mo8864O(8);
                    return this.f16206A.mo8889w() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    @EnsuresNonNull({"extractor"})
    @RequiresNonNull({"output"})
    /* renamed from: u */
    private C1869g m18609u(AbstractC4554o abstractC4554o, C4558r c4558r) {
        C4306q c4306q;
        long j;
        C1869g c1869g = new C1869g(abstractC4554o, c4558r.f17534g, abstractC4554o.mo7588a(c4558r));
        if (this.f16209D == null) {
            long m18608t = m18608t(c1869g);
            c1869g.mo7650k();
            AbstractC4303n abstractC4303n = this.f16225s;
            AbstractC4303n mo15186f = abstractC4303n != null ? abstractC4303n.mo15186f() : this.f16229w.mo15188a(c4558r.f17528a, this.f9687d, this.f16230x, this.f16228v, abstractC4554o.mo8485j(), c1869g);
            this.f16209D = mo15186f;
            if (mo15186f.mo15184d()) {
                c4306q = this.f16210E;
                j = m18608t != -9223372036854775807L ? this.f16228v.mo8956b(m18608t) : this.f9690g;
            } else {
                c4306q = this.f16210E;
                j = 0;
            }
            c4306q.mo15240m0(j);
            this.f16210E.mo15229Y();
            this.f16209D.mo15182b(this.f16210E);
        }
        this.f16210E.mo15237j0(this.f16231y);
        return c1869g;
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: a */
    public void mo8367a() {
        AbstractC4303n abstractC4303n;
        C2427f.m11766e(this.f16210E);
        if (this.f16209D == null && (abstractC4303n = this.f16225s) != null && abstractC4303n.mo15185e()) {
            this.f16209D = this.f16225s;
            this.f16212G = false;
        }
        m18607s();
        if (!this.f16213H) {
            if (!this.f16227u) {
                m18606r();
            }
            this.f16214I = !this.f16213H;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: c */
    public void mo8369c() {
        this.f16213H = true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m
    /* renamed from: h */
    public boolean mo8526h() {
        return this.f16214I;
    }

    /* renamed from: m */
    public int mo15210m(int i) {
        C2427f.m11767f(!this.f16221o);
        if (i >= this.f16215J.size()) {
            return 0;
        }
        return this.f16215J.get(i).intValue();
    }

    /* renamed from: n */
    public void mo15211n(C4306q c4306q, AbstractC2716q<Integer> abstractC2716q) {
        this.f16210E = c4306q;
        this.f16215J = abstractC2716q;
    }

    /* renamed from: o */
    public void mo15212o() {
        this.f16216K = true;
    }

    /* renamed from: q */
    public boolean mo15213q() {
        return this.f16217L;
    }

    /* renamed from: v */
    public void mo15214v() {
        this.f16217L = true;
    }
}
