package p063c.p118i.p119a.p120a.p151m2;

import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4594y;
import com.p380uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1849z;
import p063c.p118i.p119a.p120a.p126g2.C1835s;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.C1895h;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2230j0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.k0 */
/* loaded from: classes.dex */
public final class C2237k0 extends AbstractC2236k implements C2230j0.AbstractC2232b {

    /* renamed from: g */
    private final C1603a1 f9518g;

    /* renamed from: h */
    private final C1603a1.C1610g f9519h;

    /* renamed from: i */
    private final AbstractC4576o.AbstractC4577a f9520i;

    /* renamed from: j */
    private final AbstractC2038o f9521j;

    /* renamed from: k */
    private final AbstractC1847y f9522k;

    /* renamed from: l */
    private final AbstractC4509e0 f9523l;

    /* renamed from: m */
    private final int f9524m;

    /* renamed from: n */
    private boolean f9525n = true;

    /* renamed from: o */
    private long f9526o = -9223372036854775807L;

    /* renamed from: p */
    private boolean f9527p;

    /* renamed from: q */
    private boolean f9528q;

    /* renamed from: r */
    private AbstractC4539l0 f9529r;

    /* renamed from: c.i.a.a.m2.k0$a */
    /* loaded from: classes.dex */
    public class C2238a extends AbstractC2269u {
        C2238a(C2237k0 c2237k0, AbstractC2539y1 abstractC2539y1) {
            super(abstractC2539y1);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2269u, p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: o */
        public AbstractC2539y1.C2542c mo12222o(int i, AbstractC2539y1.C2542c c2542c, long j) {
            super.mo12222o(i, c2542c, j);
            c2542c.f10823n = true;
            return c2542c;
        }
    }

    /* renamed from: c.i.a.a.m2.k0$b */
    /* loaded from: classes.dex */
    public static final class C2239b implements AbstractC2226h0 {

        /* renamed from: a */
        private final AbstractC4576o.AbstractC4577a f9530a;

        /* renamed from: b */
        private AbstractC2038o f9531b;

        /* renamed from: c */
        private AbstractC1849z f9532c;

        /* renamed from: d */
        private AbstractC4509e0 f9533d;

        /* renamed from: e */
        private int f9534e;

        /* renamed from: f */
        private String f9535f;

        /* renamed from: g */
        private Object f9536g;

        public C2239b(AbstractC4576o.AbstractC4577a abstractC4577a) {
            this(abstractC4577a, new C1895h());
        }

        public C2239b(AbstractC4576o.AbstractC4577a abstractC4577a, AbstractC2038o abstractC2038o) {
            this.f9530a = abstractC4577a;
            this.f9531b = abstractC2038o;
            this.f9532c = new C1835s();
            this.f9533d = new C4594y();
            this.f9534e = LogType.ANR;
        }

        /* renamed from: a */
        public C2237k0 m18370a(C1603a1 c1603a1) {
            C1603a1.C1606c m20351a;
            C1603a1.C1606c m20344f;
            C2445f.m17560e(c1603a1.f7138b);
            C1603a1.C1610g c1610g = c1603a1.f7138b;
            boolean z = true;
            boolean z2 = c1610g.f7198h == null && this.f9536g != null;
            if (c1610g.f7196f != null || this.f9535f == null) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    m20344f = c1603a1.m20351a().m20344f(this.f9536g);
                    c1603a1 = m20344f.m20349a();
                    C1603a1 c1603a12 = c1603a1;
                    return new C2237k0(c1603a12, this.f9530a, this.f9531b, this.f9532c.mo19612a(c1603a12), this.f9533d, this.f9534e);
                }
                if (z) {
                    m20351a = c1603a1.m20351a();
                }
                C1603a1 c1603a122 = c1603a1;
                return new C2237k0(c1603a122, this.f9530a, this.f9531b, this.f9532c.mo19612a(c1603a122), this.f9533d, this.f9534e);
            }
            m20351a = c1603a1.m20351a().m20344f(this.f9536g);
            m20344f = m20351a.m20348b(this.f9535f);
            c1603a1 = m20344f.m20349a();
            C1603a1 c1603a1222 = c1603a1;
            return new C2237k0(c1603a1222, this.f9530a, this.f9531b, this.f9532c.mo19612a(c1603a1222), this.f9533d, this.f9534e);
        }
    }

    C2237k0(C1603a1 c1603a1, AbstractC4576o.AbstractC4577a abstractC4577a, AbstractC2038o abstractC2038o, AbstractC1847y abstractC1847y, AbstractC4509e0 abstractC4509e0, int i) {
        this.f9519h = (C1603a1.C1610g) C2445f.m17560e(c1603a1.f7138b);
        this.f9518g = c1603a1;
        this.f9520i = abstractC4577a;
        this.f9521j = abstractC2038o;
        this.f9522k = abstractC1847y;
        this.f9523l = abstractC4509e0;
        this.f9524m = i;
    }

    /* renamed from: D */
    private void m18372D() {
        AbstractC2539y1 c2260q0 = new C2260q0(this.f9526o, this.f9527p, false, this.f9528q, null, this.f9518g);
        if (this.f9525n) {
            c2260q0 = new C2238a(this, c2260q0);
        }
        m18386B(c2260q0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: A */
    protected void mo11751A(AbstractC4539l0 abstractC4539l0) {
        this.f9529r = abstractC4539l0;
        this.f9522k.mo19613e();
        m18372D();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: C */
    protected void mo11750C() {
        this.f9522k.release();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: a */
    public AbstractC2209b0 mo11742a(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        AbstractC4576o mo26626createDataSource = this.f9520i.mo26626createDataSource();
        AbstractC4539l0 abstractC4539l0 = this.f9529r;
        if (abstractC4539l0 != null) {
            mo26626createDataSource.mo10947d(abstractC4539l0);
        }
        return new C2230j0(this.f9519h.f7191a, mo26626createDataSource, this.f9521j, this.f9522k, m18377s(c2217a), this.f9523l, m18375v(c2217a), this, abstractC4511f, this.f9519h.f7196f, this.f9524m);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.C2230j0.AbstractC2232b
    /* renamed from: g */
    public void mo18371g(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.f9526o;
        }
        if (!this.f9525n && this.f9526o == j && this.f9527p == z && this.f9528q == z2) {
            return;
        }
        this.f9526o = j;
        this.f9527p = z;
        this.f9528q = z2;
        this.f9525n = false;
        m18372D();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: h */
    public C1603a1 mo11741h() {
        return this.f9518g;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: j */
    public void mo11740j() {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: n */
    public void mo11739n(AbstractC2209b0 abstractC2209b0) {
        ((C2230j0) abstractC2209b0).m18406c0();
    }
}
