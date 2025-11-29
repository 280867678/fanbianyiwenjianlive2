package p063c.p118i.p119a.p120a.p151m2;

import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4572y;
import com.p381uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1831z;
import p063c.p118i.p119a.p120a.p126g2.C1817s;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.C1877h;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.C2212j0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.k0 */
/* loaded from: classes.dex */
public final class C2219k0 extends AbstractC2218k implements C2212j0.AbstractC2214b {

    /* renamed from: g */
    private final C1585a1 f9512g;

    /* renamed from: h */
    private final C1585a1.C1592g f9513h;

    /* renamed from: i */
    private final AbstractC4554o.AbstractC4555a f9514i;

    /* renamed from: j */
    private final AbstractC2020o f9515j;

    /* renamed from: k */
    private final AbstractC1829y f9516k;

    /* renamed from: l */
    private final AbstractC4487e0 f9517l;

    /* renamed from: m */
    private final int f9518m;

    /* renamed from: n */
    private boolean f9519n = true;

    /* renamed from: o */
    private long f9520o = -9223372036854775807L;

    /* renamed from: p */
    private boolean f9521p;

    /* renamed from: q */
    private boolean f9522q;

    /* renamed from: r */
    private AbstractC4517l0 f9523r;

    /* renamed from: c.i.a.a.m2.k0$a */
    /* loaded from: classes.dex */
    public class C2220a extends AbstractC2251u {
        C2220a(C2219k0 c2219k0, AbstractC2521y1 abstractC2521y1) {
            super(abstractC2521y1);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2251u, p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: o */
        public AbstractC2521y1.C2524c mo7342o(int i, AbstractC2521y1.C2524c c2524c, long j) {
            super.mo7342o(i, c2524c, j);
            c2524c.f10817n = true;
            return c2524c;
        }
    }

    /* renamed from: c.i.a.a.m2.k0$b */
    /* loaded from: classes.dex */
    public static final class C2221b implements AbstractC2208h0 {

        /* renamed from: a */
        private final AbstractC4554o.AbstractC4555a f9524a;

        /* renamed from: b */
        private AbstractC2020o f9525b;

        /* renamed from: c */
        private AbstractC1831z f9526c;

        /* renamed from: d */
        private AbstractC4487e0 f9527d;

        /* renamed from: e */
        private int f9528e;

        /* renamed from: f */
        private String f9529f;

        /* renamed from: g */
        private Object f9530g;

        public C2221b(AbstractC4554o.AbstractC4555a abstractC4555a) {
            this(abstractC4555a, new C1877h());
        }

        public C2221b(AbstractC4554o.AbstractC4555a abstractC4555a, AbstractC2020o abstractC2020o) {
            this.f9524a = abstractC4555a;
            this.f9525b = abstractC2020o;
            this.f9526c = new C1817s();
            this.f9527d = new C4572y();
            this.f9528e = LogType.ANR;
        }

        /* renamed from: a */
        public C2219k0 mo8388a(C1585a1 c1585a1) {
            C1585a1.C1588c mo6962a;
            C1585a1.C1588c mo6972f;
            C2427f.m11766e(c1585a1.f7132b);
            C1585a1.C1592g c1592g = c1585a1.f7132b;
            boolean z = true;
            boolean z2 = c1592g.f7192h == null && this.f9530g != null;
            if (c1592g.f7190f != null || this.f9529f == null) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    mo6972f = c1585a1.mo6962a().mo6972f(this.f9530g);
                    c1585a1 = mo6972f.mo6967a();
                    C1585a1 c1585a12 = c1585a1;
                    return new C2219k0(c1585a12, this.f9524a, this.f9525b, this.f9526c.mo7519a(c1585a12), this.f9527d, this.f9528e);
                }
                if (z) {
                    mo6962a = c1585a1.mo6962a();
                }
                C1585a1 c1585a122 = c1585a1;
                return new C2219k0(c1585a122, this.f9524a, this.f9525b, this.f9526c.mo7519a(c1585a122), this.f9527d, this.f9528e);
            }
            mo6962a = c1585a1.mo6962a().mo6972f(this.f9530g);
            mo6972f = mo6962a.mo6968b(this.f9529f);
            c1585a1 = mo6972f.mo6967a();
            C1585a1 c1585a1222 = c1585a1;
            return new C2219k0(c1585a1222, this.f9524a, this.f9525b, this.f9526c.mo7519a(c1585a1222), this.f9527d, this.f9528e);
        }
    }

    C2219k0(C1585a1 c1585a1, AbstractC4554o.AbstractC4555a abstractC4555a, AbstractC2020o abstractC2020o, AbstractC1829y abstractC1829y, AbstractC4487e0 abstractC4487e0, int i) {
        this.f9513h = (C1585a1.C1592g) C2427f.m11766e(c1585a1.f7132b);
        this.f9512g = c1585a1;
        this.f9514i = abstractC4555a;
        this.f9515j = abstractC2020o;
        this.f9516k = abstractC1829y;
        this.f9517l = abstractC4487e0;
        this.f9518m = i;
    }

    /* renamed from: D */
    private void m10638D() {
        AbstractC2521y1 c2242q0 = new C2242q0(this.f9520o, this.f9521p, false, this.f9522q, null, this.f9512g);
        if (this.f9519n) {
            c2242q0 = new C2220a(this, c2242q0);
        }
        mo8378B(c2242q0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: A */
    protected void mo8377A(AbstractC4517l0 abstractC4517l0) {
        this.f9523r = abstractC4517l0;
        this.f9516k.mo7510e();
        m10638D();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: C */
    protected void mo8379C() {
        this.f9516k.release();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: a */
    public AbstractC2191b0 mo8300a(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        AbstractC4554o mo33091createDataSource = this.f9514i.mo33091createDataSource();
        AbstractC4517l0 abstractC4517l0 = this.f9523r;
        if (abstractC4517l0 != null) {
            mo33091createDataSource.mo8484d(abstractC4517l0);
        }
        return new C2212j0(this.f9513h.f7185a, mo33091createDataSource, this.f9515j, this.f9516k, mo8381s(c2199a), this.f9517l, mo8383v(c2199a), this, abstractC4489f, this.f9513h.f7190f, this.f9518m);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.C2212j0.AbstractC2214b
    /* renamed from: g */
    public void mo8370g(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.f9520o;
        }
        if (!this.f9519n && this.f9520o == j && this.f9521p == z && this.f9522q == z2) {
            return;
        }
        this.f9520o = j;
        this.f9521p = z;
        this.f9522q = z2;
        this.f9519n = false;
        m10638D();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: h */
    public C1585a1 mo8305h() {
        return this.f9512g;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: j */
    public void mo8307j() {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: n */
    public void mo8309n(AbstractC2191b0 abstractC2191b0) {
        ((C2212j0) abstractC2191b0).mo8361c0();
    }
}
