package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.C4315i;
import com.google.android.exoplayer2.source.hls.p320v.C4349g;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.C1887g;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2150h;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2158l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2474o0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.m */
/* loaded from: classes.dex */
public final class C4324m extends AbstractC2293m {

    /* renamed from: k */
    private static final AtomicInteger f16218k = new AtomicInteger();

    /* renamed from: A */
    private final C2437b0 f16219A;

    /* renamed from: B */
    private final boolean f16220B;

    /* renamed from: C */
    private final boolean f16221C;

    /* renamed from: D */
    private AbstractC4325n f16222D;

    /* renamed from: E */
    private C4328q f16223E;

    /* renamed from: F */
    private int f16224F;

    /* renamed from: G */
    private boolean f16225G;

    /* renamed from: H */
    private volatile boolean f16226H;

    /* renamed from: I */
    private boolean f16227I;

    /* renamed from: J */
    private AbstractC2734q<Integer> f16228J;

    /* renamed from: K */
    private boolean f16229K;

    /* renamed from: L */
    private boolean f16230L;

    /* renamed from: l */
    public final int f16231l;

    /* renamed from: m */
    public final int f16232m;

    /* renamed from: n */
    public final Uri f16233n;

    /* renamed from: o */
    public final boolean f16234o;

    /* renamed from: p */
    public final int f16235p;

    /* renamed from: q */
    private final AbstractC4576o f16236q;

    /* renamed from: r */
    private final C4580r f16237r;

    /* renamed from: s */
    private final AbstractC4325n f16238s;

    /* renamed from: t */
    private final boolean f16239t;

    /* renamed from: u */
    private final boolean f16240u;

    /* renamed from: v */
    private final C2467m0 f16241v;

    /* renamed from: w */
    private final AbstractC4322k f16242w;

    /* renamed from: x */
    private final List<C2521v0> f16243x;

    /* renamed from: y */
    private final C1836t f16244y;

    /* renamed from: z */
    private final C2150h f16245z;

    private C4324m(AbstractC4322k abstractC4322k, AbstractC4576o abstractC4576o, C4580r c4580r, C2521v0 c2521v0, boolean z, AbstractC4576o abstractC4576o2, C4580r c4580r2, boolean z2, Uri uri, List<C2521v0> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, C2467m0 c2467m0, C1836t c1836t, AbstractC4325n abstractC4325n, C2150h c2150h, C2437b0 c2437b0, boolean z6) {
        super(abstractC4576o, c4580r, c2521v0, i, obj, j, j2, j3);
        this.f16220B = z;
        this.f16235p = i2;
        this.f16230L = z3;
        this.f16232m = i3;
        this.f16237r = c4580r2;
        this.f16236q = abstractC4576o2;
        this.f16225G = c4580r2 != null;
        this.f16221C = z2;
        this.f16233n = uri;
        this.f16239t = z5;
        this.f16241v = c2467m0;
        this.f16240u = z4;
        this.f16242w = abstractC4322k;
        this.f16243x = list;
        this.f16244y = c1836t;
        this.f16238s = abstractC4325n;
        this.f16245z = c2150h;
        this.f16219A = c2437b0;
        this.f16234o = z6;
        this.f16228J = AbstractC2734q.m16199p();
        this.f16231l = f16218k.getAndIncrement();
    }

    /* renamed from: i */
    private static AbstractC4576o m11973i(AbstractC4576o abstractC4576o, byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            C2445f.m17560e(bArr2);
            return new C4309d(abstractC4576o, bArr, bArr2);
        }
        return abstractC4576o;
    }

    /* renamed from: j */
    public static C4324m m11972j(AbstractC4322k abstractC4322k, AbstractC4576o abstractC4576o, C2521v0 c2521v0, long j, C4349g c4349g, C4315i.C4320e c4320e, Uri uri, List<C2521v0> list, int i, Object obj, boolean z, C4338t c4338t, C4324m c4324m, byte[] bArr, byte[] bArr2) {
        boolean z2;
        AbstractC4576o abstractC4576o2;
        C4580r c4580r;
        boolean z3;
        int i2;
        C2150h c2150h;
        C2437b0 c2437b0;
        AbstractC4325n abstractC4325n;
        boolean z4;
        AbstractC4325n abstractC4325n2;
        C4349g.C4354e c4354e = c4320e.f16211a;
        C4580r m11018a = new C4580r.C4582b().m11010i(C2474o0.m17459d(c4349g.f16442a, c4354e.f16426a)).m11011h(c4354e.f16434i).m11012g(c4354e.f16435j).m11017b(c4320e.f16214d ? 8 : 0).m11018a();
        boolean z5 = bArr != null;
        AbstractC4576o m11973i = m11973i(abstractC4576o, bArr, z5 ? m11970l((String) C2445f.m17560e(c4354e.f16433h)) : null);
        C4349g.C4353d c4353d = c4354e.f16427b;
        if (c4353d != null) {
            boolean z6 = bArr2 != null;
            byte[] m11970l = z6 ? m11970l((String) C2445f.m17560e(c4353d.f16433h)) : null;
            z2 = z5;
            c4580r = new C4580r(C2474o0.m17459d(c4349g.f16442a, c4353d.f16426a), c4353d.f16434i, c4353d.f16435j);
            abstractC4576o2 = m11973i(abstractC4576o, bArr2, m11970l);
            z3 = z6;
        } else {
            z2 = z5;
            abstractC4576o2 = null;
            c4580r = null;
            z3 = false;
        }
        long j2 = j + c4354e.f16430e;
        long j3 = j2 + c4354e.f16428c;
        int i3 = c4349g.f16406h + c4354e.f16429d;
        if (c4324m != null) {
            boolean z7 = uri.equals(c4324m.f16233n) && c4324m.f16227I;
            C2150h c2150h2 = c4324m.f16245z;
            C2437b0 c2437b02 = c4324m.f16219A;
            boolean z8 = !(z7 || (m11966p(c4320e, c4349g) && j2 >= c4324m.f9697h));
            if (!z7 || c4324m.f16229K) {
                i2 = i3;
            } else {
                i2 = i3;
                if (c4324m.f16232m == i2) {
                    abstractC4325n2 = c4324m.f16222D;
                    z4 = z8;
                    abstractC4325n = abstractC4325n2;
                    c2150h = c2150h2;
                    c2437b0 = c2437b02;
                }
            }
            abstractC4325n2 = null;
            z4 = z8;
            abstractC4325n = abstractC4325n2;
            c2150h = c2150h2;
            c2437b0 = c2437b02;
        } else {
            i2 = i3;
            c2150h = new C2150h();
            c2437b0 = new C2437b0(10);
            abstractC4325n = null;
            z4 = false;
        }
        return new C4324m(abstractC4322k, m11973i, m11018a, c2521v0, z2, abstractC4576o2, c4580r, z3, uri, list, i, obj, j2, j3, c4320e.f16212b, c4320e.f16213c, !c4320e.f16214d, i2, c4354e.f16436k, z, c4338t.m11864a(i2), c4354e.f16431f, abstractC4325n, c2150h, c2437b0, z4);
    }

    @RequiresNonNull({"output"})
    /* renamed from: k */
    private void m11971k(AbstractC4576o abstractC4576o, C4580r c4580r, boolean z) {
        C4580r m11020e;
        long position;
        long j;
        boolean z2 = false;
        if (z) {
            if (this.f16224F != 0) {
                z2 = true;
            }
            m11020e = c4580r;
        } else {
            m11020e = c4580r.m11020e(this.f16224F);
        }
        try {
            C1887g m11961u = m11961u(abstractC4576o, m11020e);
            if (z2) {
                m11961u.mo18891l(this.f16224F);
            }
            do {
                try {
                    if (this.f16226H) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.f9693d.f10661e & 16384) == 0) {
                        throw e;
                    }
                    this.f16222D.mo11957c();
                    position = m11961u.getPosition();
                    j = c4580r.f17547g;
                }
            } while (this.f16222D.mo11959a(m11961u));
            position = m11961u.getPosition();
            j = c4580r.f17547g;
            this.f16224F = (int) (position - j);
        } finally {
            C2476p0.m17379m(abstractC4576o);
        }
    }

    /* renamed from: l */
    private static byte[] m11970l(String str) {
        if (C2476p0.m17414U0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    /* renamed from: p */
    private static boolean m11966p(C4315i.C4320e c4320e, C4349g c4349g) {
        C4349g.C4354e c4354e = c4320e.f16211a;
        return c4354e instanceof C4349g.C4351b ? ((C4349g.C4351b) c4354e).f16419l || (c4320e.f16213c == 0 && c4349g.f16444c) : c4349g.f16444c;
    }

    @RequiresNonNull({"output"})
    /* renamed from: r */
    private void m11964r() {
        if (!this.f16239t) {
            try {
                this.f16241v.m17478k();
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        } else if (this.f16241v.m17486c() == Long.MAX_VALUE) {
            this.f16241v.m17481h(this.f9696g);
        }
        m11971k(this.f9698i, this.f9691b, this.f16220B);
    }

    @RequiresNonNull({"output"})
    /* renamed from: s */
    private void m11963s() {
        if (!this.f16225G) {
            return;
        }
        C2445f.m17560e(this.f16236q);
        C2445f.m17560e(this.f16237r);
        m11971k(this.f16236q, this.f16237r, this.f16221C);
        this.f16224F = 0;
        this.f16225G = false;
    }

    /* renamed from: t */
    private long m11962t(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18892k();
        try {
            this.f16219A.m17613L(10);
            abstractC1928k.mo18889o(this.f16219A.m17604d(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f16219A.m17618G() != 4801587) {
            return -9223372036854775807L;
        }
        this.f16219A.m17608Q(3);
        int m17622C = this.f16219A.m17622C();
        int i = m17622C + 10;
        if (i > this.f16219A.m17606b()) {
            byte[] m17604d = this.f16219A.m17604d();
            this.f16219A.m17613L(i);
            System.arraycopy(m17604d, 0, this.f16219A.m17604d(), 0, 10);
        }
        abstractC1928k.mo18889o(this.f16219A.m17604d(), 10, m17622C);
        C2110a m18592d = this.f16245z.m18592d(this.f16219A.m17604d(), m17622C);
        if (m18592d == null) {
            return -9223372036854775807L;
        }
        int m18638E = m18592d.m18638E();
        for (int i2 = 0; i2 < m18638E; i2++) {
            C2110a.AbstractC2112b m18639D = m18592d.m18639D(i2);
            if (m18639D instanceof C2158l) {
                C2158l c2158l = (C2158l) m18639D;
                if ("com.apple.streaming.transportStreamTimestamp".equals(c2158l.f9294b)) {
                    System.arraycopy(c2158l.f9295c, 0, this.f16219A.m17604d(), 0, 8);
                    this.f16219A.m17609P(0);
                    this.f16219A.m17610O(8);
                    return this.f16219A.m17585w() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    @EnsuresNonNull({"extractor"})
    @RequiresNonNull({"output"})
    /* renamed from: u */
    private C1887g m11961u(AbstractC4576o abstractC4576o, C4580r c4580r) {
        C4328q c4328q;
        long j;
        C1887g c1887g = new C1887g(abstractC4576o, c4580r.f17547g, abstractC4576o.mo7225a(c4580r));
        if (this.f16222D == null) {
            long m11962t = m11962t(c1887g);
            c1887g.mo18892k();
            AbstractC4325n abstractC4325n = this.f16238s;
            AbstractC4325n mo11954f = abstractC4325n != null ? abstractC4325n.mo11954f() : this.f16242w.mo11975a(c4580r.f17541a, this.f9693d, this.f16243x, this.f16241v, abstractC4576o.mo7224j(), c1887g);
            this.f16222D = mo11954f;
            if (mo11954f.mo11956d()) {
                c4328q = this.f16223E;
                j = m11962t != -9223372036854775807L ? this.f16241v.m17487b(m11962t) : this.f9696g;
            } else {
                c4328q = this.f16223E;
                j = 0;
            }
            c4328q.m11896m0(j);
            this.f16223E.m11914Y();
            this.f16222D.mo11958b(this.f16223E);
        }
        this.f16223E.m11900j0(this.f16244y);
        return c1887g;
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: a */
    public void mo11199a() {
        AbstractC4325n abstractC4325n;
        C2445f.m17560e(this.f16223E);
        if (this.f16222D == null && (abstractC4325n = this.f16238s) != null && abstractC4325n.mo11955e()) {
            this.f16222D = this.f16238s;
            this.f16225G = false;
        }
        m11963s();
        if (!this.f16226H) {
            if (!this.f16240u) {
                m11964r();
            }
            this.f16227I = !this.f16226H;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: c */
    public void mo11197c() {
        this.f16226H = true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m
    /* renamed from: h */
    public boolean mo11974h() {
        return this.f16227I;
    }

    /* renamed from: m */
    public int m11969m(int i) {
        C2445f.m17559f(!this.f16234o);
        if (i >= this.f16228J.size()) {
            return 0;
        }
        return this.f16228J.get(i).intValue();
    }

    /* renamed from: n */
    public void m11968n(C4328q c4328q, AbstractC2734q<Integer> abstractC2734q) {
        this.f16223E = c4328q;
        this.f16228J = abstractC2734q;
    }

    /* renamed from: o */
    public void m11967o() {
        this.f16229K = true;
    }

    /* renamed from: q */
    public boolean m11965q() {
        return this.f16230L;
    }

    /* renamed from: v */
    public void m11960v() {
        this.f16230L = true;
    }
}
