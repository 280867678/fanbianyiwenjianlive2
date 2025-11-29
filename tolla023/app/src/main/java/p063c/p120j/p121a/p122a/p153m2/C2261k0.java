package p063c.p120j.p121a.p122a.p153m2;

import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4667y;
import com.p385uc.crashsdk.export.LogType;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1873z;
import p063c.p120j.p121a.p122a.p128g2.C1859s;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.C1919h;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2254j0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.k0 */
/* loaded from: classes.dex */
public final class C2261k0 extends AbstractC2260k implements C2254j0.AbstractC2256b {

    /* renamed from: g */
    private final C1627a1 f9546g;

    /* renamed from: h */
    private final C1627a1.C1634g f9547h;

    /* renamed from: i */
    private final AbstractC4649o.AbstractC4650a f9548i;

    /* renamed from: j */
    private final AbstractC2062o f9549j;

    /* renamed from: k */
    private final AbstractC1871y f9550k;

    /* renamed from: l */
    private final AbstractC4582e0 f9551l;

    /* renamed from: m */
    private final int f9552m;

    /* renamed from: n */
    private boolean f9553n = true;

    /* renamed from: o */
    private long f9554o = -9223372036854775807L;

    /* renamed from: p */
    private boolean f9555p;

    /* renamed from: q */
    private boolean f9556q;

    /* renamed from: r */
    private AbstractC4612l0 f9557r;

    /* renamed from: c.j.a.a.m2.k0$a */
    /* loaded from: classes.dex */
    public class C2262a extends AbstractC2293u {
        C2262a(C2261k0 c2261k0, AbstractC2563y1 abstractC2563y1) {
            super(abstractC2563y1);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2293u, p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: o */
        public AbstractC2563y1.C2566c mo13132o(int i, AbstractC2563y1.C2566c c2566c, long j) {
            super.mo13132o(i, c2566c, j);
            c2566c.f10851n = true;
            return c2566c;
        }
    }

    /* renamed from: c.j.a.a.m2.k0$b */
    /* loaded from: classes.dex */
    public static final class C2263b implements AbstractC2250h0 {

        /* renamed from: a */
        private final AbstractC4649o.AbstractC4650a f9558a;

        /* renamed from: b */
        private AbstractC2062o f9559b;

        /* renamed from: c */
        private AbstractC1873z f9560c;

        /* renamed from: d */
        private AbstractC4582e0 f9561d;

        /* renamed from: e */
        private int f9562e;

        /* renamed from: f */
        private String f9563f;

        /* renamed from: g */
        private Object f9564g;

        public C2263b(AbstractC4649o.AbstractC4650a abstractC4650a) {
            this(abstractC4650a, new C1919h());
        }

        public C2263b(AbstractC4649o.AbstractC4650a abstractC4650a, AbstractC2062o abstractC2062o) {
            this.f9558a = abstractC4650a;
            this.f9559b = abstractC2062o;
            this.f9560c = new C1859s();
            this.f9561d = new C4667y();
            this.f9562e = LogType.ANR;
        }

        /* renamed from: a */
        public C2261k0 m19377a(C1627a1 c1627a1) {
            C1627a1.C1630c m21358a;
            C1627a1.C1630c m21351f;
            C2469f.m18567e(c1627a1.f7166b);
            C1627a1.C1634g c1634g = c1627a1.f7166b;
            boolean z = true;
            boolean z2 = c1634g.f7226h == null && this.f9564g != null;
            if (c1634g.f7224f != null || this.f9563f == null) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    m21351f = c1627a1.m21358a().m21351f(this.f9564g);
                    c1627a1 = m21351f.m21356a();
                    C1627a1 c1627a12 = c1627a1;
                    return new C2261k0(c1627a12, this.f9558a, this.f9559b, this.f9560c.mo20619a(c1627a12), this.f9561d, this.f9562e);
                }
                if (z) {
                    m21358a = c1627a1.m21358a();
                }
                C1627a1 c1627a122 = c1627a1;
                return new C2261k0(c1627a122, this.f9558a, this.f9559b, this.f9560c.mo20619a(c1627a122), this.f9561d, this.f9562e);
            }
            m21358a = c1627a1.m21358a().m21351f(this.f9564g);
            m21351f = m21358a.m21355b(this.f9563f);
            c1627a1 = m21351f.m21356a();
            C1627a1 c1627a1222 = c1627a1;
            return new C2261k0(c1627a1222, this.f9558a, this.f9559b, this.f9560c.mo20619a(c1627a1222), this.f9561d, this.f9562e);
        }
    }

    C2261k0(C1627a1 c1627a1, AbstractC4649o.AbstractC4650a abstractC4650a, AbstractC2062o abstractC2062o, AbstractC1871y abstractC1871y, AbstractC4582e0 abstractC4582e0, int i) {
        this.f9547h = (C1627a1.C1634g) C2469f.m18567e(c1627a1.f7166b);
        this.f9546g = c1627a1;
        this.f9548i = abstractC4650a;
        this.f9549j = abstractC2062o;
        this.f9550k = abstractC1871y;
        this.f9551l = abstractC4582e0;
        this.f9552m = i;
    }

    /* renamed from: D */
    private void m19379D() {
        AbstractC2563y1 c2284q0 = new C2284q0(this.f9554o, this.f9555p, false, this.f9556q, null, this.f9546g);
        if (this.f9553n) {
            c2284q0 = new C2262a(this, c2284q0);
        }
        m19393B(c2284q0);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: A */
    protected void mo12661A(AbstractC4612l0 abstractC4612l0) {
        this.f9557r = abstractC4612l0;
        this.f9550k.mo20620e();
        m19379D();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: C */
    protected void mo12660C() {
        this.f9550k.release();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: a */
    public AbstractC2233b0 mo12652a(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        AbstractC4649o mo27661createDataSource = this.f9548i.mo27661createDataSource();
        AbstractC4612l0 abstractC4612l0 = this.f9557r;
        if (abstractC4612l0 != null) {
            mo27661createDataSource.mo11857d(abstractC4612l0);
        }
        return new C2254j0(this.f9547h.f7219a, mo27661createDataSource, this.f9549j, this.f9550k, m19384s(c2241a), this.f9551l, m19382v(c2241a), this, abstractC4584f, this.f9547h.f7224f, this.f9552m);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.C2254j0.AbstractC2256b
    /* renamed from: g */
    public void mo19378g(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.f9554o;
        }
        if (!this.f9553n && this.f9554o == j && this.f9555p == z && this.f9556q == z2) {
            return;
        }
        this.f9554o = j;
        this.f9555p = z;
        this.f9556q = z2;
        this.f9553n = false;
        m19379D();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: h */
    public C1627a1 mo12651h() {
        return this.f9546g;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: j */
    public void mo12650j() {
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: n */
    public void mo12649n(AbstractC2233b0 abstractC2233b0) {
        ((C2254j0) abstractC2233b0).m19413c0();
    }
}
