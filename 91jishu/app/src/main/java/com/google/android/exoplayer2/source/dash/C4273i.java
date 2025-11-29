package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.AbstractC4265c;
import com.google.android.exoplayer2.source.dash.C4278k;
import com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i;
import com.google.android.exoplayer2.source.dash.p319l.C4282a;
import com.google.android.exoplayer2.source.dash.p319l.C4283b;
import com.google.android.exoplayer2.source.dash.p319l.C4290h;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4523g0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.C1877e;
import p063c.p118i.p119a.p120a.p129i2.p134i0.C1910e;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1947i;
import p063c.p118i.p119a.p120a.p129i2.p138m0.C1982a;
import p063c.p118i.p119a.p120a.p151m2.C2240l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2278b;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2282e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2294n;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2280d;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2285g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2290j;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2292l;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2296o;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;

/* renamed from: com.google.android.exoplayer2.source.dash.i */
/* loaded from: classes.dex */
public class C4273i implements AbstractC4265c {

    /* renamed from: a */
    private final AbstractC4523g0 f16000a;

    /* renamed from: b */
    private final int[] f16001b;

    /* renamed from: c */
    private final int f16002c;

    /* renamed from: d */
    private final AbstractC4576o f16003d;

    /* renamed from: e */
    private final long f16004e;

    /* renamed from: f */
    private final int f16005f;

    /* renamed from: g */
    private final C4278k.C4281c f16006g;

    /* renamed from: h */
    protected final C4275b[] f16007h;

    /* renamed from: i */
    private AbstractC2417h f16008i;

    /* renamed from: j */
    private C4283b f16009j;

    /* renamed from: k */
    private int f16010k;

    /* renamed from: l */
    private IOException f16011l;

    /* renamed from: m */
    private boolean f16012m;

    /* renamed from: com.google.android.exoplayer2.source.dash.i$a */
    /* loaded from: classes.dex */
    public static final class C4274a implements AbstractC4265c.AbstractC4266a {

        /* renamed from: a */
        private final AbstractC4576o.AbstractC4577a f16013a;

        /* renamed from: b */
        private final int f16014b;

        public C4274a(AbstractC4576o.AbstractC4577a abstractC4577a) {
            this(abstractC4577a, 1);
        }

        public C4274a(AbstractC4576o.AbstractC4577a abstractC4577a, int i) {
            this.f16013a = abstractC4577a;
            this.f16014b = i;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC4265c.AbstractC4266a
        /* renamed from: a */
        public AbstractC4265c mo12174a(AbstractC4523g0 abstractC4523g0, C4283b c4283b, int i, int[] iArr, AbstractC2417h abstractC2417h, int i2, long j, boolean z, List<C2521v0> list, C4278k.C4281c c4281c, AbstractC4539l0 abstractC4539l0) {
            AbstractC4576o mo26626createDataSource = this.f16013a.mo26626createDataSource();
            if (abstractC4539l0 != null) {
                mo26626createDataSource.mo10947d(abstractC4539l0);
            }
            return new C4273i(abstractC4523g0, c4283b, i, iArr, abstractC2417h, i2, mo26626createDataSource, j, this.f16014b, z, list, c4281c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.i$b */
    /* loaded from: classes.dex */
    public static final class C4275b {

        /* renamed from: a */
        final AbstractC2283f f16015a;

        /* renamed from: b */
        public final AbstractC4291i f16016b;

        /* renamed from: c */
        public final AbstractC4270f f16017c;

        /* renamed from: d */
        private final long f16018d;

        /* renamed from: e */
        private final long f16019e;

        C4275b(long j, int i, AbstractC4291i abstractC4291i, boolean z, List<C2521v0> list, AbstractC1867b0 abstractC1867b0) {
            this(j, abstractC4291i, m12170d(i, abstractC4291i, z, list, abstractC1867b0), 0L, abstractC4291i.mo12048l());
        }

        private C4275b(long j, AbstractC4291i abstractC4291i, AbstractC2283f abstractC2283f, long j2, AbstractC4270f abstractC4270f) {
            this.f16018d = j;
            this.f16016b = abstractC4291i;
            this.f16019e = j2;
            this.f16015a = abstractC2283f;
            this.f16017c = abstractC4270f;
        }

        /* renamed from: d */
        private static AbstractC2283f m12170d(int i, AbstractC4291i abstractC4291i, boolean z, List<C2521v0> list, AbstractC1867b0 abstractC1867b0) {
            AbstractC1917j c1947i;
            String str = abstractC4291i.f16101b.f10667k;
            if (C2488x.m17270r(str)) {
                if (!"application/x-rawcc".equals(str)) {
                    return null;
                }
                c1947i = new C1982a(abstractC4291i.f16101b);
            } else if (C2488x.m17271q(str)) {
                c1947i = new C1910e(1);
            } else {
                c1947i = new C1947i(z ? 4 : 0, null, null, list, abstractC1867b0);
            }
            return new C2280d(c1947i, i, abstractC4291i.f16101b);
        }

        /* renamed from: b */
        C4275b m12172b(long j, AbstractC4291i abstractC4291i) {
            int mo12025i;
            long mo12028f;
            AbstractC4270f mo12048l = this.f16016b.mo12048l();
            AbstractC4270f mo12048l2 = abstractC4291i.mo12048l();
            if (mo12048l == null) {
                return new C4275b(j, abstractC4291i, this.f16015a, this.f16019e, mo12048l);
            }
            if (mo12048l.mo12027g() && (mo12025i = mo12048l.mo12025i(j)) != 0) {
                long mo12026h = mo12048l.mo12026h();
                long mo12033a = mo12048l.mo12033a(mo12026h);
                long j2 = (mo12025i + mo12026h) - 1;
                long mo12026h2 = mo12048l2.mo12026h();
                long mo12033a2 = mo12048l2.mo12033a(mo12026h2);
                long j3 = this.f16019e;
                int i = ((mo12048l.mo12033a(j2) + mo12048l.mo12032b(j2, j)) > mo12033a2 ? 1 : ((mo12048l.mo12033a(j2) + mo12048l.mo12032b(j2, j)) == mo12033a2 ? 0 : -1));
                if (i == 0) {
                    mo12028f = j3 + ((j2 + 1) - mo12026h2);
                } else if (i < 0) {
                    throw new C2240l();
                } else {
                    mo12028f = mo12033a2 < mo12033a ? j3 - (mo12048l2.mo12028f(mo12033a, j) - mo12026h) : (mo12048l.mo12028f(mo12033a2, j) - mo12026h2) + j3;
                }
                return new C4275b(j, abstractC4291i, this.f16015a, mo12028f, mo12048l2);
            }
            return new C4275b(j, abstractC4291i, this.f16015a, this.f16019e, mo12048l2);
        }

        /* renamed from: c */
        C4275b m12171c(AbstractC4270f abstractC4270f) {
            return new C4275b(this.f16018d, this.f16016b, this.f16015a, this.f16019e, abstractC4270f);
        }

        /* renamed from: e */
        public long m12169e(long j) {
            return this.f16017c.mo12031c(this.f16018d, j) + this.f16019e;
        }

        /* renamed from: f */
        public long m12168f() {
            return this.f16017c.mo12026h() + this.f16019e;
        }

        /* renamed from: g */
        public long m12167g(long j) {
            return (m12169e(j) + this.f16017c.mo12024j(this.f16018d, j)) - 1;
        }

        /* renamed from: h */
        public int m12166h() {
            return this.f16017c.mo12025i(this.f16018d);
        }

        /* renamed from: i */
        public long m12165i(long j) {
            return m12163k(j) + this.f16017c.mo12032b(j - this.f16019e, this.f16018d);
        }

        /* renamed from: j */
        public long m12164j(long j) {
            return this.f16017c.mo12028f(j, this.f16018d) + this.f16019e;
        }

        /* renamed from: k */
        public long m12163k(long j) {
            return this.f16017c.mo12033a(j - this.f16019e);
        }

        /* renamed from: l */
        public C4290h m12162l(long j) {
            return this.f16017c.mo12029e(j - this.f16019e);
        }

        /* renamed from: m */
        public boolean m12161m(long j, long j2) {
            return j2 == -9223372036854775807L || m12165i(j) <= j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.i$c */
    /* loaded from: classes.dex */
    protected static final class C4276c extends AbstractC2278b {

        /* renamed from: e */
        private final C4275b f16020e;

        /* renamed from: f */
        private final long f16021f;

        public C4276c(C4275b c4275b, long j, long j2, long j3) {
            super(j, j2);
            this.f16020e = c4275b;
            this.f16021f = j3;
        }
    }

    public C4273i(AbstractC4523g0 abstractC4523g0, C4283b c4283b, int i, int[] iArr, AbstractC2417h abstractC2417h, int i2, AbstractC4576o abstractC4576o, long j, int i3, boolean z, List<C2521v0> list, C4278k.C4281c c4281c) {
        this.f16000a = abstractC4523g0;
        this.f16009j = c4283b;
        this.f16001b = iArr;
        this.f16008i = abstractC2417h;
        this.f16002c = i2;
        this.f16003d = abstractC4576o;
        this.f16010k = i;
        this.f16004e = j;
        this.f16005f = i3;
        this.f16006g = c4281c;
        long m12125g = c4283b.m12125g(i);
        ArrayList<AbstractC4291i> m12178m = m12178m();
        this.f16007h = new C4275b[abstractC2417h.length()];
        for (int i4 = 0; i4 < this.f16007h.length; i4++) {
            this.f16007h[i4] = new C4275b(m12125g, i2, m12178m.get(abstractC2417h.mo17667i(i4)), z, list, c4281c);
        }
    }

    /* renamed from: k */
    private long m12180k(long j, long j2) {
        if (!this.f16009j.f16056d) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(m12179l(j), this.f16007h[0].m12165i(this.f16007h[0].m12167g(j))) - j2);
    }

    /* renamed from: l */
    private long m12179l(long j) {
        C4283b c4283b = this.f16009j;
        long j2 = c4283b.f16053a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - C1856i0.m19599c(j2 + c4283b.m12128d(this.f16010k).f16087b);
    }

    /* renamed from: m */
    private ArrayList<AbstractC4291i> m12178m() {
        List<C4282a> list = this.f16009j.m12128d(this.f16010k).f16088c;
        ArrayList<AbstractC4291i> arrayList = new ArrayList<>();
        for (int i : this.f16001b) {
            arrayList.addAll(list.get(i).f16049c);
        }
        return arrayList;
    }

    /* renamed from: n */
    private long m12177n(C4275b c4275b, AbstractC2293m abstractC2293m, long j, long j2, long j3) {
        return abstractC2293m != null ? abstractC2293m.mo18196g() : C2476p0.m17369r(c4275b.m12164j(j), j2, j3);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: a */
    public void mo11737a() {
        IOException iOException = this.f16011l;
        if (iOException == null) {
            this.f16000a.mo11208a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4265c
    /* renamed from: b */
    public void mo12182b(AbstractC2417h abstractC2417h) {
        this.f16008i = abstractC2417h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: c */
    public boolean mo11736c(long j, AbstractC2282e abstractC2282e, List<? extends AbstractC2293m> list) {
        if (this.f16011l != null) {
            return false;
        }
        return this.f16008i.mo17692d(j, abstractC2282e, list);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: e */
    public long mo11735e(long j, C2524v1 c2524v1) {
        C4275b[] c4275bArr;
        for (C4275b c4275b : this.f16007h) {
            if (c4275b.f16017c != null) {
                long m12164j = c4275b.m12164j(j);
                long m12163k = c4275b.m12163k(m12164j);
                int m12166h = c4275b.m12166h();
                return c2524v1.m16980a(j, m12163k, (m12163k >= j || (m12166h != -1 && m12164j >= (c4275b.m12168f() + ((long) m12166h)) - 1)) ? m12163k : c4275b.m12163k(m12164j + 1));
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: f */
    public boolean mo11734f(AbstractC2282e abstractC2282e, boolean z, Exception exc, long j) {
        C4275b c4275b;
        int m12166h;
        if (!z) {
            return false;
        }
        C4278k.C4281c c4281c = this.f16006g;
        if (c4281c != null && c4281c.m12135j(abstractC2282e)) {
            return true;
        }
        if (!this.f16009j.f16056d && (abstractC2282e instanceof AbstractC2293m) && (exc instanceof AbstractC4498c0.C4504f) && ((AbstractC4498c0.C4504f) exc).f17347c == 404 && (m12166h = (c4275b = this.f16007h[this.f16008i.mo17666k(abstractC2282e.f9693d)]).m12166h()) != -1 && m12166h != 0) {
            if (((AbstractC2293m) abstractC2282e).mo18196g() > (c4275b.m12168f() + m12166h) - 1) {
                this.f16012m = true;
                return true;
            }
        }
        if (j == -9223372036854775807L) {
            return false;
        }
        AbstractC2417h abstractC2417h = this.f16008i;
        return abstractC2417h.mo17693c(abstractC2417h.mo17666k(abstractC2282e.f9693d), j);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4265c
    /* renamed from: g */
    public void mo12181g(C4283b c4283b, int i) {
        try {
            this.f16009j = c4283b;
            this.f16010k = i;
            long m12125g = c4283b.m12125g(i);
            ArrayList<AbstractC4291i> m12178m = m12178m();
            for (int i2 = 0; i2 < this.f16007h.length; i2++) {
                C4275b[] c4275bArr = this.f16007h;
                c4275bArr[i2] = c4275bArr[i2].m12172b(m12125g, m12178m.get(this.f16008i.mo17667i(i2)));
            }
        } catch (C2240l e) {
            this.f16011l = e;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: h */
    public int mo11733h(long j, List<? extends AbstractC2293m> list) {
        return (this.f16011l != null || this.f16008i.length() < 2) ? list.size() : this.f16008i.mo17688j(j, list);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: i */
    public void mo11732i(AbstractC2282e abstractC2282e) {
        C1877e mo18232d;
        if (abstractC2282e instanceof C2292l) {
            int mo17666k = this.f16008i.mo17666k(((C2292l) abstractC2282e).f9693d);
            C4275b c4275b = this.f16007h[mo17666k];
            if (c4275b.f16017c == null && (mo18232d = c4275b.f16015a.mo18232d()) != null) {
                this.f16007h[mo17666k] = c4275b.m12171c(new C4272h(mo18232d, c4275b.f16016b.f16103d));
            }
        }
        C4278k.C4281c c4281c = this.f16006g;
        if (c4281c != null) {
            c4281c.m12136i(abstractC2282e);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    /* renamed from: j */
    public void mo11731j(long j, long j2, List<? extends AbstractC2293m> list, C2285g c2285g) {
        int i;
        int i2;
        AbstractC2294n[] abstractC2294nArr;
        long j3;
        C4273i c4273i = this;
        if (c4273i.f16011l != null) {
            return;
        }
        long j4 = j2 - j;
        long m19599c = C1856i0.m19599c(c4273i.f16009j.f16053a) + C1856i0.m19599c(c4273i.f16009j.m12128d(c4273i.f16010k).f16087b) + j2;
        C4278k.C4281c c4281c = c4273i.f16006g;
        if (c4281c != null && c4281c.m12137h(m19599c)) {
            return;
        }
        long m19599c2 = C1856i0.m19599c(C2476p0.m17409X(c4273i.f16004e));
        long m12179l = c4273i.m12179l(m19599c2);
        AbstractC2293m abstractC2293m = list.isEmpty() ? null : list.get(list.size() - 1);
        int length = c4273i.f16008i.length();
        AbstractC2294n[] abstractC2294nArr2 = new AbstractC2294n[length];
        int i3 = 0;
        while (i3 < length) {
            C4275b c4275b = c4273i.f16007h[i3];
            if (c4275b.f16017c == null) {
                abstractC2294nArr2[i3] = AbstractC2294n.f9742a;
                i = i3;
                i2 = length;
                abstractC2294nArr = abstractC2294nArr2;
                j3 = m19599c2;
            } else {
                long m12169e = c4275b.m12169e(m19599c2);
                long m12167g = c4275b.m12167g(m19599c2);
                i = i3;
                i2 = length;
                abstractC2294nArr = abstractC2294nArr2;
                j3 = m19599c2;
                long m12177n = m12177n(c4275b, abstractC2293m, j2, m12169e, m12167g);
                if (m12177n < m12169e) {
                    abstractC2294nArr[i] = AbstractC2294n.f9742a;
                } else {
                    abstractC2294nArr[i] = new C4276c(c4275b, m12177n, m12167g, m12179l);
                }
            }
            i3 = i + 1;
            m19599c2 = j3;
            abstractC2294nArr2 = abstractC2294nArr;
            length = i2;
            c4273i = this;
        }
        long j5 = m19599c2;
        c4273i.f16008i.mo11979l(j, j4, c4273i.m12180k(m19599c2, j), list, abstractC2294nArr2);
        C4275b c4275b2 = c4273i.f16007h[c4273i.f16008i.mo11980b()];
        AbstractC2283f abstractC2283f = c4275b2.f16015a;
        if (abstractC2283f != null) {
            AbstractC4291i abstractC4291i = c4275b2.f16016b;
            C4290h m12052n = abstractC2283f.mo18234b() == null ? abstractC4291i.m12052n() : null;
            C4290h mo12047m = c4275b2.f16017c == null ? abstractC4291i.mo12047m() : null;
            if (m12052n != null || mo12047m != null) {
                c2285g.f9699a = m12176o(c4275b2, c4273i.f16003d, c4273i.f16008i.mo17686n(), c4273i.f16008i.mo11978o(), c4273i.f16008i.mo11977q(), m12052n, mo12047m);
                return;
            }
        }
        long j6 = c4275b2.f16018d;
        long j7 = -9223372036854775807L;
        int i4 = (j6 > (-9223372036854775807L) ? 1 : (j6 == (-9223372036854775807L) ? 0 : -1));
        boolean z = i4 != 0;
        if (c4275b2.m12166h() == 0) {
            c2285g.f9700b = z;
            return;
        }
        long m12169e2 = c4275b2.m12169e(j5);
        long m12167g2 = c4275b2.m12167g(j5);
        boolean z2 = z;
        long m12177n2 = m12177n(c4275b2, abstractC2293m, j2, m12169e2, m12167g2);
        if (m12177n2 < m12169e2) {
            c4273i.f16011l = new C2240l();
            return;
        }
        int i5 = (m12177n2 > m12167g2 ? 1 : (m12177n2 == m12167g2 ? 0 : -1));
        if (i5 > 0 || (c4273i.f16012m && i5 >= 0)) {
            c2285g.f9700b = z2;
        } else if (z2 && c4275b2.m12163k(m12177n2) >= j6) {
            c2285g.f9700b = true;
        } else {
            int min = (int) Math.min(c4273i.f16005f, (m12167g2 - m12177n2) + 1);
            if (i4 != 0) {
                while (min > 1 && c4275b2.m12163k((min + m12177n2) - 1) >= j6) {
                    min--;
                }
            }
            int i6 = min;
            if (list.isEmpty()) {
                j7 = j2;
            }
            c2285g.f9699a = m12175p(c4275b2, c4273i.f16003d, c4273i.f16002c, c4273i.f16008i.mo17686n(), c4273i.f16008i.mo11978o(), c4273i.f16008i.mo11977q(), m12177n2, i6, j7, m12179l);
        }
    }

    /* renamed from: o */
    protected AbstractC2282e m12176o(C4275b c4275b, AbstractC4576o abstractC4576o, C2521v0 c2521v0, int i, Object obj, C4290h c4290h, C4290h c4290h2) {
        AbstractC4291i abstractC4291i = c4275b.f16016b;
        if (c4290h == null || (c4290h2 = c4290h.m12055a(c4290h2, abstractC4291i.f16102c)) != null) {
            c4290h = c4290h2;
        }
        return new C2292l(abstractC4576o, C4271g.m12183a(abstractC4291i, c4290h, 0), c2521v0, i, obj, c4275b.f16015a);
    }

    /* renamed from: p */
    protected AbstractC2282e m12175p(C4275b c4275b, AbstractC4576o abstractC4576o, int i, C2521v0 c2521v0, int i2, Object obj, long j, int i3, long j2, long j3) {
        AbstractC4291i abstractC4291i = c4275b.f16016b;
        long m12163k = c4275b.m12163k(j);
        C4290h m12162l = c4275b.m12162l(j);
        String str = abstractC4291i.f16102c;
        if (c4275b.f16015a == null) {
            return new C2296o(abstractC4576o, C4271g.m12183a(abstractC4291i, m12162l, c4275b.m12161m(j, j3) ? 0 : 8), c2521v0, i2, obj, m12163k, c4275b.m12165i(j), j, i, c2521v0);
        }
        int i4 = 1;
        int i5 = 1;
        while (i4 < i3) {
            C4290h m12055a = m12162l.m12055a(c4275b.m12162l(i4 + j), str);
            if (m12055a == null) {
                break;
            }
            i5++;
            i4++;
            m12162l = m12055a;
        }
        long j4 = (i5 + j) - 1;
        long m12165i = c4275b.m12165i(j4);
        long j5 = c4275b.f16018d;
        return new C2290j(abstractC4576o, C4271g.m12183a(abstractC4291i, m12162l, c4275b.m12161m(j4, j3) ? 0 : 8), c2521v0, i2, obj, m12163k, m12165i, j2, (j5 == -9223372036854775807L || j5 > m12165i) ? -9223372036854775807L : j5, j, i5, -abstractC4291i.f16103d, c4275b.f16015a);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i
    public void release() {
        for (C4275b c4275b : this.f16007h) {
            AbstractC2283f abstractC2283f = c4275b.f16015a;
            if (abstractC2283f != null) {
                abstractC2283f.release();
            }
        }
    }
}
