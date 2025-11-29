package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.C4388i;
import com.google.android.exoplayer2.source.hls.p325v.C4422g;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4653r;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.C1911g;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2174h;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2182l;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2498o0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.m */
/* loaded from: classes.dex */
public final class C4397m extends AbstractC2317m {

    /* renamed from: k */
    private static final AtomicInteger f16391k = new AtomicInteger();

    /* renamed from: A */
    private final C2461b0 f16392A;

    /* renamed from: B */
    private final boolean f16393B;

    /* renamed from: C */
    private final boolean f16394C;

    /* renamed from: D */
    private AbstractC4398n f16395D;

    /* renamed from: E */
    private C4401q f16396E;

    /* renamed from: F */
    private int f16397F;

    /* renamed from: G */
    private boolean f16398G;

    /* renamed from: H */
    private volatile boolean f16399H;

    /* renamed from: I */
    private boolean f16400I;

    /* renamed from: J */
    private AbstractC2758q<Integer> f16401J;

    /* renamed from: K */
    private boolean f16402K;

    /* renamed from: L */
    private boolean f16403L;

    /* renamed from: l */
    public final int f16404l;

    /* renamed from: m */
    public final int f16405m;

    /* renamed from: n */
    public final Uri f16406n;

    /* renamed from: o */
    public final boolean f16407o;

    /* renamed from: p */
    public final int f16408p;

    /* renamed from: q */
    private final AbstractC4649o f16409q;

    /* renamed from: r */
    private final C4653r f16410r;

    /* renamed from: s */
    private final AbstractC4398n f16411s;

    /* renamed from: t */
    private final boolean f16412t;

    /* renamed from: u */
    private final boolean f16413u;

    /* renamed from: v */
    private final C2491m0 f16414v;

    /* renamed from: w */
    private final AbstractC4395k f16415w;

    /* renamed from: x */
    private final List<C2545v0> f16416x;

    /* renamed from: y */
    private final C1860t f16417y;

    /* renamed from: z */
    private final C2174h f16418z;

    private C4397m(AbstractC4395k abstractC4395k, AbstractC4649o abstractC4649o, C4653r c4653r, C2545v0 c2545v0, boolean z, AbstractC4649o abstractC4649o2, C4653r c4653r2, boolean z2, Uri uri, List<C2545v0> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, C2491m0 c2491m0, C1860t c1860t, AbstractC4398n abstractC4398n, C2174h c2174h, C2461b0 c2461b0, boolean z6) {
        super(abstractC4649o, c4653r, c2545v0, i, obj, j, j2, j3);
        this.f16393B = z;
        this.f16408p = i2;
        this.f16403L = z3;
        this.f16405m = i3;
        this.f16410r = c4653r2;
        this.f16409q = abstractC4649o2;
        this.f16398G = c4653r2 != null;
        this.f16394C = z2;
        this.f16406n = uri;
        this.f16412t = z5;
        this.f16414v = c2491m0;
        this.f16413u = z4;
        this.f16415w = abstractC4395k;
        this.f16416x = list;
        this.f16417y = c1860t;
        this.f16411s = abstractC4398n;
        this.f16418z = c2174h;
        this.f16392A = c2461b0;
        this.f16407o = z6;
        this.f16401J = AbstractC2758q.m17206p();
        this.f16404l = f16391k.getAndIncrement();
    }

    /* renamed from: i */
    private static AbstractC4649o m12883i(AbstractC4649o abstractC4649o, byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            C2469f.m18567e(bArr2);
            return new C4382d(abstractC4649o, bArr, bArr2);
        }
        return abstractC4649o;
    }

    /* renamed from: j */
    public static C4397m m12882j(AbstractC4395k abstractC4395k, AbstractC4649o abstractC4649o, C2545v0 c2545v0, long j, C4422g c4422g, C4388i.C4393e c4393e, Uri uri, List<C2545v0> list, int i, Object obj, boolean z, C4411t c4411t, C4397m c4397m, byte[] bArr, byte[] bArr2) {
        boolean z2;
        AbstractC4649o abstractC4649o2;
        C4653r c4653r;
        boolean z3;
        int i2;
        C2174h c2174h;
        C2461b0 c2461b0;
        AbstractC4398n abstractC4398n;
        boolean z4;
        AbstractC4398n abstractC4398n2;
        C4422g.C4427e c4427e = c4393e.f16384a;
        C4653r m11928a = new C4653r.C4655b().m11920i(C2498o0.m18466d(c4422g.f16615a, c4427e.f16599a)).m11921h(c4427e.f16607i).m11922g(c4427e.f16608j).m11927b(c4393e.f16387d ? 8 : 0).m11928a();
        boolean z5 = bArr != null;
        AbstractC4649o m12883i = m12883i(abstractC4649o, bArr, z5 ? m12880l((String) C2469f.m18567e(c4427e.f16606h)) : null);
        C4422g.C4426d c4426d = c4427e.f16600b;
        if (c4426d != null) {
            boolean z6 = bArr2 != null;
            byte[] m12880l = z6 ? m12880l((String) C2469f.m18567e(c4426d.f16606h)) : null;
            z2 = z5;
            c4653r = new C4653r(C2498o0.m18466d(c4422g.f16615a, c4426d.f16599a), c4426d.f16607i, c4426d.f16608j);
            abstractC4649o2 = m12883i(abstractC4649o, bArr2, m12880l);
            z3 = z6;
        } else {
            z2 = z5;
            abstractC4649o2 = null;
            c4653r = null;
            z3 = false;
        }
        long j2 = j + c4427e.f16603e;
        long j3 = j2 + c4427e.f16601c;
        int i3 = c4422g.f16579h + c4427e.f16602d;
        if (c4397m != null) {
            boolean z7 = uri.equals(c4397m.f16406n) && c4397m.f16400I;
            C2174h c2174h2 = c4397m.f16418z;
            C2461b0 c2461b02 = c4397m.f16392A;
            boolean z8 = !(z7 || (m12876p(c4393e, c4422g) && j2 >= c4397m.f9725h));
            if (!z7 || c4397m.f16402K) {
                i2 = i3;
            } else {
                i2 = i3;
                if (c4397m.f16405m == i2) {
                    abstractC4398n2 = c4397m.f16395D;
                    z4 = z8;
                    abstractC4398n = abstractC4398n2;
                    c2174h = c2174h2;
                    c2461b0 = c2461b02;
                }
            }
            abstractC4398n2 = null;
            z4 = z8;
            abstractC4398n = abstractC4398n2;
            c2174h = c2174h2;
            c2461b0 = c2461b02;
        } else {
            i2 = i3;
            c2174h = new C2174h();
            c2461b0 = new C2461b0(10);
            abstractC4398n = null;
            z4 = false;
        }
        return new C4397m(abstractC4395k, m12883i, m11928a, c2545v0, z2, abstractC4649o2, c4653r, z3, uri, list, i, obj, j2, j3, c4393e.f16385b, c4393e.f16386c, !c4393e.f16387d, i2, c4427e.f16609k, z, c4411t.m12774a(i2), c4427e.f16604f, abstractC4398n, c2174h, c2461b0, z4);
    }

    @RequiresNonNull({"output"})
    /* renamed from: k */
    private void m12881k(AbstractC4649o abstractC4649o, C4653r c4653r, boolean z) {
        C4653r m11930e;
        long position;
        long j;
        boolean z2 = false;
        if (z) {
            if (this.f16397F != 0) {
                z2 = true;
            }
            m11930e = c4653r;
        } else {
            m11930e = c4653r.m11930e(this.f16397F);
        }
        try {
            C1911g m12871u = m12871u(abstractC4649o, m11930e);
            if (z2) {
                m12871u.mo19898l(this.f16397F);
            }
            do {
                try {
                    if (this.f16399H) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.f9721d.f10689e & 16384) == 0) {
                        throw e;
                    }
                    this.f16395D.mo12867c();
                    position = m12871u.getPosition();
                    j = c4653r.f17720g;
                }
            } while (this.f16395D.mo12869a(m12871u));
            position = m12871u.getPosition();
            j = c4653r.f17720g;
            this.f16397F = (int) (position - j);
        } finally {
            C2500p0.m18386m(abstractC4649o);
        }
    }

    /* renamed from: l */
    private static byte[] m12880l(String str) {
        if (C2500p0.m18421U0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    /* renamed from: p */
    private static boolean m12876p(C4388i.C4393e c4393e, C4422g c4422g) {
        C4422g.C4427e c4427e = c4393e.f16384a;
        return c4427e instanceof C4422g.C4424b ? ((C4422g.C4424b) c4427e).f16592l || (c4393e.f16386c == 0 && c4422g.f16617c) : c4422g.f16617c;
    }

    @RequiresNonNull({"output"})
    /* renamed from: r */
    private void m12874r() {
        if (!this.f16412t) {
            try {
                this.f16414v.m18485k();
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        } else if (this.f16414v.m18493c() == Long.MAX_VALUE) {
            this.f16414v.m18488h(this.f9724g);
        }
        m12881k(this.f9726i, this.f9719b, this.f16393B);
    }

    @RequiresNonNull({"output"})
    /* renamed from: s */
    private void m12873s() {
        if (!this.f16398G) {
            return;
        }
        C2469f.m18567e(this.f16409q);
        C2469f.m18567e(this.f16410r);
        m12881k(this.f16409q, this.f16410r, this.f16394C);
        this.f16397F = 0;
        this.f16398G = false;
    }

    /* renamed from: t */
    private long m12872t(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19899k();
        try {
            this.f16392A.m18620L(10);
            abstractC1952k.mo19896o(this.f16392A.m18611d(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f16392A.m18625G() != 4801587) {
            return -9223372036854775807L;
        }
        this.f16392A.m18615Q(3);
        int m18629C = this.f16392A.m18629C();
        int i = m18629C + 10;
        if (i > this.f16392A.m18613b()) {
            byte[] m18611d = this.f16392A.m18611d();
            this.f16392A.m18620L(i);
            System.arraycopy(m18611d, 0, this.f16392A.m18611d(), 0, 10);
        }
        abstractC1952k.mo19896o(this.f16392A.m18611d(), 10, m18629C);
        C2134a m19599d = this.f16418z.m19599d(this.f16392A.m18611d(), m18629C);
        if (m19599d == null) {
            return -9223372036854775807L;
        }
        int m19645E = m19599d.m19645E();
        for (int i2 = 0; i2 < m19645E; i2++) {
            C2134a.AbstractC2136b m19646D = m19599d.m19646D(i2);
            if (m19646D instanceof C2182l) {
                C2182l c2182l = (C2182l) m19646D;
                if ("com.apple.streaming.transportStreamTimestamp".equals(c2182l.f9322b)) {
                    System.arraycopy(c2182l.f9323c, 0, this.f16392A.m18611d(), 0, 8);
                    this.f16392A.m18616P(0);
                    this.f16392A.m18617O(8);
                    return this.f16392A.m18592w() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    @EnsuresNonNull({"extractor"})
    @RequiresNonNull({"output"})
    /* renamed from: u */
    private C1911g m12871u(AbstractC4649o abstractC4649o, C4653r c4653r) {
        C4401q c4401q;
        long j;
        C1911g c1911g = new C1911g(abstractC4649o, c4653r.f17720g, abstractC4649o.mo7986a(c4653r));
        if (this.f16395D == null) {
            long m12872t = m12872t(c1911g);
            c1911g.mo19899k();
            AbstractC4398n abstractC4398n = this.f16411s;
            AbstractC4398n mo12864f = abstractC4398n != null ? abstractC4398n.mo12864f() : this.f16415w.mo12885a(c4653r.f17714a, this.f9721d, this.f16416x, this.f16414v, abstractC4649o.mo7985j(), c1911g);
            this.f16395D = mo12864f;
            if (mo12864f.mo12866d()) {
                c4401q = this.f16396E;
                j = m12872t != -9223372036854775807L ? this.f16414v.m18494b(m12872t) : this.f9724g;
            } else {
                c4401q = this.f16396E;
                j = 0;
            }
            c4401q.m12806m0(j);
            this.f16396E.m12824Y();
            this.f16395D.mo12868b(this.f16396E);
        }
        this.f16396E.m12810j0(this.f16417y);
        return c1911g;
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: a */
    public void mo12109a() {
        AbstractC4398n abstractC4398n;
        C2469f.m18567e(this.f16396E);
        if (this.f16395D == null && (abstractC4398n = this.f16411s) != null && abstractC4398n.mo12865e()) {
            this.f16395D = this.f16411s;
            this.f16398G = false;
        }
        m12873s();
        if (!this.f16399H) {
            if (!this.f16413u) {
                m12874r();
            }
            this.f16400I = !this.f16399H;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: c */
    public void mo12107c() {
        this.f16399H = true;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m
    /* renamed from: h */
    public boolean mo12884h() {
        return this.f16400I;
    }

    /* renamed from: m */
    public int m12879m(int i) {
        C2469f.m18566f(!this.f16407o);
        if (i >= this.f16401J.size()) {
            return 0;
        }
        return this.f16401J.get(i).intValue();
    }

    /* renamed from: n */
    public void m12878n(C4401q c4401q, AbstractC2758q<Integer> abstractC2758q) {
        this.f16396E = c4401q;
        this.f16401J = abstractC2758q;
    }

    /* renamed from: o */
    public void m12877o() {
        this.f16402K = true;
    }

    /* renamed from: q */
    public boolean m12875q() {
        return this.f16403L;
    }

    /* renamed from: v */
    public void m12870v() {
        this.f16403L = true;
    }
}
