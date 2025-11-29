package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.AbstractC4338c;
import com.google.android.exoplayer2.source.dash.C4351k;
import com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i;
import com.google.android.exoplayer2.source.dash.p324l.C4355a;
import com.google.android.exoplayer2.source.dash.p324l.C4356b;
import com.google.android.exoplayer2.source.dash.p324l.C4363h;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4596g0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.C1901e;
import p063c.p120j.p121a.p122a.p131i2.p136i0.C1934e;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1971i;
import p063c.p120j.p121a.p122a.p131i2.p140m0.C2006a;
import p063c.p120j.p121a.p122a.p153m2.C2264l;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2302b;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2306e;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2318n;
import p063c.p120j.p121a.p122a.p153m2.p155v0.C2304d;
import p063c.p120j.p121a.p122a.p153m2.p155v0.C2309g;
import p063c.p120j.p121a.p122a.p153m2.p155v0.C2314j;
import p063c.p120j.p121a.p122a.p153m2.p155v0.C2316l;
import p063c.p120j.p121a.p122a.p153m2.p155v0.C2320o;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2512x;

/* renamed from: com.google.android.exoplayer2.source.dash.i */
/* loaded from: classes.dex */
public class C4346i implements AbstractC4338c {

    /* renamed from: a */
    private final AbstractC4596g0 f16173a;

    /* renamed from: b */
    private final int[] f16174b;

    /* renamed from: c */
    private final int f16175c;

    /* renamed from: d */
    private final AbstractC4649o f16176d;

    /* renamed from: e */
    private final long f16177e;

    /* renamed from: f */
    private final int f16178f;

    /* renamed from: g */
    private final C4351k.C4354c f16179g;

    /* renamed from: h */
    protected final C4348b[] f16180h;

    /* renamed from: i */
    private AbstractC2441h f16181i;

    /* renamed from: j */
    private C4356b f16182j;

    /* renamed from: k */
    private int f16183k;

    /* renamed from: l */
    private IOException f16184l;

    /* renamed from: m */
    private boolean f16185m;

    /* renamed from: com.google.android.exoplayer2.source.dash.i$a */
    /* loaded from: classes.dex */
    public static final class C4347a implements AbstractC4338c.AbstractC4339a {

        /* renamed from: a */
        private final AbstractC4649o.AbstractC4650a f16186a;

        /* renamed from: b */
        private final int f16187b;

        public C4347a(AbstractC4649o.AbstractC4650a abstractC4650a) {
            this(abstractC4650a, 1);
        }

        public C4347a(AbstractC4649o.AbstractC4650a abstractC4650a, int i) {
            this.f16186a = abstractC4650a;
            this.f16187b = i;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4338c.AbstractC4339a
        /* renamed from: a */
        public AbstractC4338c mo13084a(AbstractC4596g0 abstractC4596g0, C4356b c4356b, int i, int[] iArr, AbstractC2441h abstractC2441h, int i2, long j, boolean z, List<C2545v0> list, C4351k.C4354c c4354c, AbstractC4612l0 abstractC4612l0) {
            AbstractC4649o mo27661createDataSource = this.f16186a.mo27661createDataSource();
            if (abstractC4612l0 != null) {
                mo27661createDataSource.mo11857d(abstractC4612l0);
            }
            return new C4346i(abstractC4596g0, c4356b, i, iArr, abstractC2441h, i2, mo27661createDataSource, j, this.f16187b, z, list, c4354c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$b */
    /* loaded from: classes.dex */
    public static final class C4348b {

        /* renamed from: a */
        final AbstractC2307f f16188a;

        /* renamed from: b */
        public final AbstractC4364i f16189b;

        /* renamed from: c */
        public final AbstractC4343f f16190c;

        /* renamed from: d */
        private final long f16191d;

        /* renamed from: e */
        private final long f16192e;

        C4348b(long j, int i, AbstractC4364i abstractC4364i, boolean z, List<C2545v0> list, AbstractC1891b0 abstractC1891b0) {
            this(j, abstractC4364i, m13080d(i, abstractC4364i, z, list, abstractC1891b0), 0L, abstractC4364i.mo12958l());
        }

        private C4348b(long j, AbstractC4364i abstractC4364i, AbstractC2307f abstractC2307f, long j2, AbstractC4343f abstractC4343f) {
            this.f16191d = j;
            this.f16189b = abstractC4364i;
            this.f16192e = j2;
            this.f16188a = abstractC2307f;
            this.f16190c = abstractC4343f;
        }

        /* renamed from: d */
        private static AbstractC2307f m13080d(int i, AbstractC4364i abstractC4364i, boolean z, List<C2545v0> list, AbstractC1891b0 abstractC1891b0) {
            AbstractC1941j c1971i;
            String str = abstractC4364i.f16274b.f10695k;
            if (C2512x.m18277r(str)) {
                if (!"application/x-rawcc".equals(str)) {
                    return null;
                }
                c1971i = new C2006a(abstractC4364i.f16274b);
            } else if (C2512x.m18278q(str)) {
                c1971i = new C1934e(1);
            } else {
                c1971i = new C1971i(z ? 4 : 0, null, null, list, abstractC1891b0);
            }
            return new C2304d(c1971i, i, abstractC4364i.f16274b);
        }

        /* renamed from: b */
        C4348b m13082b(long j, AbstractC4364i abstractC4364i) {
            int mo12935i;
            long mo12938f;
            AbstractC4343f mo12958l = this.f16189b.mo12958l();
            AbstractC4343f mo12958l2 = abstractC4364i.mo12958l();
            if (mo12958l == null) {
                return new C4348b(j, abstractC4364i, this.f16188a, this.f16192e, mo12958l);
            }
            if (mo12958l.mo12937g() && (mo12935i = mo12958l.mo12935i(j)) != 0) {
                long mo12936h = mo12958l.mo12936h();
                long mo12943a = mo12958l.mo12943a(mo12936h);
                long j2 = (mo12935i + mo12936h) - 1;
                long mo12936h2 = mo12958l2.mo12936h();
                long mo12943a2 = mo12958l2.mo12943a(mo12936h2);
                long j3 = this.f16192e;
                int i = ((mo12958l.mo12943a(j2) + mo12958l.mo12942b(j2, j)) > mo12943a2 ? 1 : ((mo12958l.mo12943a(j2) + mo12958l.mo12942b(j2, j)) == mo12943a2 ? 0 : -1));
                if (i == 0) {
                    mo12938f = j3 + ((j2 + 1) - mo12936h2);
                } else if (i < 0) {
                    throw new C2264l();
                } else {
                    mo12938f = mo12943a2 < mo12943a ? j3 - (mo12958l2.mo12938f(mo12943a, j) - mo12936h) : (mo12958l.mo12938f(mo12943a2, j) - mo12936h2) + j3;
                }
                return new C4348b(j, abstractC4364i, this.f16188a, mo12938f, mo12958l2);
            }
            return new C4348b(j, abstractC4364i, this.f16188a, this.f16192e, mo12958l2);
        }

        /* renamed from: c */
        C4348b m13081c(AbstractC4343f abstractC4343f) {
            return new C4348b(this.f16191d, this.f16189b, this.f16188a, this.f16192e, abstractC4343f);
        }

        /* renamed from: e */
        public long m13079e(long j) {
            return this.f16190c.mo12941c(this.f16191d, j) + this.f16192e;
        }

        /* renamed from: f */
        public long m13078f() {
            return this.f16190c.mo12936h() + this.f16192e;
        }

        /* renamed from: g */
        public long m13077g(long j) {
            return (m13079e(j) + this.f16190c.mo12934j(this.f16191d, j)) - 1;
        }

        /* renamed from: h */
        public int m13076h() {
            return this.f16190c.mo12935i(this.f16191d);
        }

        /* renamed from: i */
        public long m13075i(long j) {
            return m13073k(j) + this.f16190c.mo12942b(j - this.f16192e, this.f16191d);
        }

        /* renamed from: j */
        public long m13074j(long j) {
            return this.f16190c.mo12938f(j, this.f16191d) + this.f16192e;
        }

        /* renamed from: k */
        public long m13073k(long j) {
            return this.f16190c.mo12943a(j - this.f16192e);
        }

        /* renamed from: l */
        public C4363h m13072l(long j) {
            return this.f16190c.mo12939e(j - this.f16192e);
        }

        /* renamed from: m */
        public boolean m13071m(long j, long j2) {
            return j2 == -9223372036854775807L || m13075i(j) <= j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.i$c */
    /* loaded from: classes.dex */
    protected static final class C4349c extends AbstractC2302b {

        /* renamed from: e */
        private final C4348b f16193e;

        /* renamed from: f */
        private final long f16194f;

        public C4349c(C4348b c4348b, long j, long j2, long j3) {
            super(j, j2);
            this.f16193e = c4348b;
            this.f16194f = j3;
        }
    }

    public C4346i(AbstractC4596g0 abstractC4596g0, C4356b c4356b, int i, int[] iArr, AbstractC2441h abstractC2441h, int i2, AbstractC4649o abstractC4649o, long j, int i3, boolean z, List<C2545v0> list, C4351k.C4354c c4354c) {
        this.f16173a = abstractC4596g0;
        this.f16182j = c4356b;
        this.f16174b = iArr;
        this.f16181i = abstractC2441h;
        this.f16175c = i2;
        this.f16176d = abstractC4649o;
        this.f16183k = i;
        this.f16177e = j;
        this.f16178f = i3;
        this.f16179g = c4354c;
        long m13035g = c4356b.m13035g(i);
        ArrayList<AbstractC4364i> m13088m = m13088m();
        this.f16180h = new C4348b[abstractC2441h.length()];
        for (int i4 = 0; i4 < this.f16180h.length; i4++) {
            this.f16180h[i4] = new C4348b(m13035g, i2, m13088m.get(abstractC2441h.mo18674i(i4)), z, list, c4354c);
        }
    }

    /* renamed from: k */
    private long m13090k(long j, long j2) {
        if (!this.f16182j.f16229d) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(m13089l(j), this.f16180h[0].m13075i(this.f16180h[0].m13077g(j))) - j2);
    }

    /* renamed from: l */
    private long m13089l(long j) {
        C4356b c4356b = this.f16182j;
        long j2 = c4356b.f16226a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - C1880i0.m20606c(j2 + c4356b.m13038d(this.f16183k).f16260b);
    }

    /* renamed from: m */
    private ArrayList<AbstractC4364i> m13088m() {
        List<C4355a> list = this.f16182j.m13038d(this.f16183k).f16261c;
        ArrayList<AbstractC4364i> arrayList = new ArrayList<>();
        for (int i : this.f16174b) {
            arrayList.addAll(list.get(i).f16222c);
        }
        return arrayList;
    }

    /* renamed from: n */
    private long m13087n(C4348b c4348b, AbstractC2317m abstractC2317m, long j, long j2, long j3) {
        return abstractC2317m != null ? abstractC2317m.mo19203g() : C2500p0.m18376r(c4348b.m13074j(j), j2, j3);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    /* renamed from: a */
    public void mo12647a() {
        IOException iOException = this.f16184l;
        if (iOException == null) {
            this.f16173a.mo12118a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4338c
    /* renamed from: b */
    public void mo13092b(AbstractC2441h abstractC2441h) {
        this.f16181i = abstractC2441h;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    /* renamed from: c */
    public boolean mo12646c(long j, AbstractC2306e abstractC2306e, List<? extends AbstractC2317m> list) {
        if (this.f16184l != null) {
            return false;
        }
        return this.f16181i.mo18699d(j, abstractC2306e, list);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    /* renamed from: e */
    public long mo12645e(long j, C2548v1 c2548v1) {
        C4348b[] c4348bArr;
        for (C4348b c4348b : this.f16180h) {
            if (c4348b.f16190c != null) {
                long m13074j = c4348b.m13074j(j);
                long m13073k = c4348b.m13073k(m13074j);
                int m13076h = c4348b.m13076h();
                return c2548v1.m17987a(j, m13073k, (m13073k >= j || (m13076h != -1 && m13074j >= (c4348b.m13078f() + ((long) m13076h)) - 1)) ? m13073k : c4348b.m13073k(m13074j + 1));
            }
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    /* renamed from: f */
    public boolean mo12644f(AbstractC2306e abstractC2306e, boolean z, Exception exc, long j) {
        C4348b c4348b;
        int m13076h;
        if (!z) {
            return false;
        }
        C4351k.C4354c c4354c = this.f16179g;
        if (c4354c != null && c4354c.m13045j(abstractC2306e)) {
            return true;
        }
        if (!this.f16182j.f16229d && (abstractC2306e instanceof AbstractC2317m) && (exc instanceof AbstractC4571c0.C4577f) && ((AbstractC4571c0.C4577f) exc).f17520c == 404 && (m13076h = (c4348b = this.f16180h[this.f16181i.mo18673k(abstractC2306e.f9721d)]).m13076h()) != -1 && m13076h != 0) {
            if (((AbstractC2317m) abstractC2306e).mo19203g() > (c4348b.m13078f() + m13076h) - 1) {
                this.f16185m = true;
                return true;
            }
        }
        if (j == -9223372036854775807L) {
            return false;
        }
        AbstractC2441h abstractC2441h = this.f16181i;
        return abstractC2441h.mo18700c(abstractC2441h.mo18673k(abstractC2306e.f9721d), j);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4338c
    /* renamed from: g */
    public void mo13091g(C4356b c4356b, int i) {
        try {
            this.f16182j = c4356b;
            this.f16183k = i;
            long m13035g = c4356b.m13035g(i);
            ArrayList<AbstractC4364i> m13088m = m13088m();
            for (int i2 = 0; i2 < this.f16180h.length; i2++) {
                C4348b[] c4348bArr = this.f16180h;
                c4348bArr[i2] = c4348bArr[i2].m13082b(m13035g, m13088m.get(this.f16181i.mo18674i(i2)));
            }
        } catch (C2264l e) {
            this.f16184l = e;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    /* renamed from: h */
    public int mo12643h(long j, List<? extends AbstractC2317m> list) {
        return (this.f16184l != null || this.f16181i.length() < 2) ? list.size() : this.f16181i.mo18695j(j, list);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    /* renamed from: i */
    public void mo12642i(AbstractC2306e abstractC2306e) {
        C1901e mo19239d;
        if (abstractC2306e instanceof C2316l) {
            int mo18673k = this.f16181i.mo18673k(((C2316l) abstractC2306e).f9721d);
            C4348b c4348b = this.f16180h[mo18673k];
            if (c4348b.f16190c == null && (mo19239d = c4348b.f16188a.mo19239d()) != null) {
                this.f16180h[mo18673k] = c4348b.m13081c(new C4345h(mo19239d, c4348b.f16189b.f16276d));
            }
        }
        C4351k.C4354c c4354c = this.f16179g;
        if (c4354c != null) {
            c4354c.m13046i(abstractC2306e);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    /* renamed from: j */
    public void mo12641j(long j, long j2, List<? extends AbstractC2317m> list, C2309g c2309g) {
        int i;
        int i2;
        AbstractC2318n[] abstractC2318nArr;
        long j3;
        C4346i c4346i = this;
        if (c4346i.f16184l != null) {
            return;
        }
        long j4 = j2 - j;
        long m20606c = C1880i0.m20606c(c4346i.f16182j.f16226a) + C1880i0.m20606c(c4346i.f16182j.m13038d(c4346i.f16183k).f16260b) + j2;
        C4351k.C4354c c4354c = c4346i.f16179g;
        if (c4354c != null && c4354c.m13047h(m20606c)) {
            return;
        }
        long m20606c2 = C1880i0.m20606c(C2500p0.m18416X(c4346i.f16177e));
        long m13089l = c4346i.m13089l(m20606c2);
        AbstractC2317m abstractC2317m = list.isEmpty() ? null : list.get(list.size() - 1);
        int length = c4346i.f16181i.length();
        AbstractC2318n[] abstractC2318nArr2 = new AbstractC2318n[length];
        int i3 = 0;
        while (i3 < length) {
            C4348b c4348b = c4346i.f16180h[i3];
            if (c4348b.f16190c == null) {
                abstractC2318nArr2[i3] = AbstractC2318n.f9770a;
                i = i3;
                i2 = length;
                abstractC2318nArr = abstractC2318nArr2;
                j3 = m20606c2;
            } else {
                long m13079e = c4348b.m13079e(m20606c2);
                long m13077g = c4348b.m13077g(m20606c2);
                i = i3;
                i2 = length;
                abstractC2318nArr = abstractC2318nArr2;
                j3 = m20606c2;
                long m13087n = m13087n(c4348b, abstractC2317m, j2, m13079e, m13077g);
                if (m13087n < m13079e) {
                    abstractC2318nArr[i] = AbstractC2318n.f9770a;
                } else {
                    abstractC2318nArr[i] = new C4349c(c4348b, m13087n, m13077g, m13089l);
                }
            }
            i3 = i + 1;
            m20606c2 = j3;
            abstractC2318nArr2 = abstractC2318nArr;
            length = i2;
            c4346i = this;
        }
        long j5 = m20606c2;
        c4346i.f16181i.mo12889l(j, j4, c4346i.m13090k(m20606c2, j), list, abstractC2318nArr2);
        C4348b c4348b2 = c4346i.f16180h[c4346i.f16181i.mo12890b()];
        AbstractC2307f abstractC2307f = c4348b2.f16188a;
        if (abstractC2307f != null) {
            AbstractC4364i abstractC4364i = c4348b2.f16189b;
            C4363h m12962n = abstractC2307f.mo19241b() == null ? abstractC4364i.m12962n() : null;
            C4363h mo12957m = c4348b2.f16190c == null ? abstractC4364i.mo12957m() : null;
            if (m12962n != null || mo12957m != null) {
                c2309g.f9727a = m13086o(c4348b2, c4346i.f16176d, c4346i.f16181i.mo18693n(), c4346i.f16181i.mo12888o(), c4346i.f16181i.mo12887q(), m12962n, mo12957m);
                return;
            }
        }
        long j6 = c4348b2.f16191d;
        long j7 = -9223372036854775807L;
        int i4 = (j6 > (-9223372036854775807L) ? 1 : (j6 == (-9223372036854775807L) ? 0 : -1));
        boolean z = i4 != 0;
        if (c4348b2.m13076h() == 0) {
            c2309g.f9728b = z;
            return;
        }
        long m13079e2 = c4348b2.m13079e(j5);
        long m13077g2 = c4348b2.m13077g(j5);
        boolean z2 = z;
        long m13087n2 = m13087n(c4348b2, abstractC2317m, j2, m13079e2, m13077g2);
        if (m13087n2 < m13079e2) {
            c4346i.f16184l = new C2264l();
            return;
        }
        int i5 = (m13087n2 > m13077g2 ? 1 : (m13087n2 == m13077g2 ? 0 : -1));
        if (i5 > 0 || (c4346i.f16185m && i5 >= 0)) {
            c2309g.f9728b = z2;
        } else if (z2 && c4348b2.m13073k(m13087n2) >= j6) {
            c2309g.f9728b = true;
        } else {
            int min = (int) Math.min(c4346i.f16178f, (m13077g2 - m13087n2) + 1);
            if (i4 != 0) {
                while (min > 1 && c4348b2.m13073k((min + m13087n2) - 1) >= j6) {
                    min--;
                }
            }
            int i6 = min;
            if (list.isEmpty()) {
                j7 = j2;
            }
            c2309g.f9727a = m13085p(c4348b2, c4346i.f16176d, c4346i.f16175c, c4346i.f16181i.mo18693n(), c4346i.f16181i.mo12888o(), c4346i.f16181i.mo12887q(), m13087n2, i6, j7, m13089l);
        }
    }

    /* renamed from: o */
    protected AbstractC2306e m13086o(C4348b c4348b, AbstractC4649o abstractC4649o, C2545v0 c2545v0, int i, Object obj, C4363h c4363h, C4363h c4363h2) {
        AbstractC4364i abstractC4364i = c4348b.f16189b;
        if (c4363h == null || (c4363h2 = c4363h.m12965a(c4363h2, abstractC4364i.f16275c)) != null) {
            c4363h = c4363h2;
        }
        return new C2316l(abstractC4649o, C4344g.m13093a(abstractC4364i, c4363h, 0), c2545v0, i, obj, c4348b.f16188a);
    }

    /* renamed from: p */
    protected AbstractC2306e m13085p(C4348b c4348b, AbstractC4649o abstractC4649o, int i, C2545v0 c2545v0, int i2, Object obj, long j, int i3, long j2, long j3) {
        AbstractC4364i abstractC4364i = c4348b.f16189b;
        long m13073k = c4348b.m13073k(j);
        C4363h m13072l = c4348b.m13072l(j);
        String str = abstractC4364i.f16275c;
        if (c4348b.f16188a == null) {
            return new C2320o(abstractC4649o, C4344g.m13093a(abstractC4364i, m13072l, c4348b.m13071m(j, j3) ? 0 : 8), c2545v0, i2, obj, m13073k, c4348b.m13075i(j), j, i, c2545v0);
        }
        int i4 = 1;
        int i5 = 1;
        while (i4 < i3) {
            C4363h m12965a = m13072l.m12965a(c4348b.m13072l(i4 + j), str);
            if (m12965a == null) {
                break;
            }
            i5++;
            i4++;
            m13072l = m12965a;
        }
        long j4 = (i5 + j) - 1;
        long m13075i = c4348b.m13075i(j4);
        long j5 = c4348b.f16191d;
        return new C2314j(abstractC4649o, C4344g.m13093a(abstractC4364i, m13072l, c4348b.m13071m(j4, j3) ? 0 : 8), c2545v0, i2, obj, m13073k, m13075i, j2, (j5 == -9223372036854775807L || j5 > m13075i) ? -9223372036854775807L : j5, j, i5, -abstractC4364i.f16276d, c4348b.f16188a);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i
    public void release() {
        for (C4348b c4348b : this.f16180h) {
            AbstractC2307f abstractC2307f = c4348b.f16188a;
            if (abstractC2307f != null) {
                abstractC2307f.release();
            }
        }
    }
}
