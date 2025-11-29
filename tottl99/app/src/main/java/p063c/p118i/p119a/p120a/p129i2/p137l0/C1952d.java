package p063c.p118i.p119a.p120a.p129i2.p137l0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.l0.d */
/* loaded from: classes.dex */
public class C1952d implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8528a = C1946a.f8508b;

    /* renamed from: b */
    private AbstractC1944l f8529b;

    /* renamed from: c */
    private AbstractC1957i f8530c;

    /* renamed from: d */
    private boolean f8531d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1899j[] m9420a() {
        return new AbstractC1899j[]{new C1952d()};
    }

    /* renamed from: d */
    private static C2419b0 m9421d(C2419b0 c2419b0) {
        c2419b0.mo8865P(0);
        return c2419b0;
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    /* renamed from: f */
    private boolean m9422f(AbstractC1910k abstractC1910k) {
        AbstractC1957i c1956h;
        C1954f c1954f = new C1954f();
        if (c1954f.mo7754b(abstractC1910k, true) && (c1954f.f8538b & 2) == 2) {
            int min = Math.min(c1954f.f8545i, 8);
            C2419b0 c2419b0 = new C2419b0(min);
            abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, min);
            if (C1950c.m9412p(m9421d(c2419b0))) {
                c1956h = new C1950c();
            } else if (C1961j.m9465r(m9421d(c2419b0))) {
                c1956h = new C1961j();
            } else if (C1956h.m9442o(m9421d(c2419b0))) {
                c1956h = new C1956h();
            }
            this.f8530c = c1956h;
            return true;
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8529b = abstractC1944l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        AbstractC1957i abstractC1957i = this.f8530c;
        if (abstractC1957i != null) {
            abstractC1957i.mo7763m(j, j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        try {
            return m9422f(abstractC1910k);
        } catch (C1834h1 unused) {
            return false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        C2427f.m11769h(this.f8529b);
        if (this.f8530c == null) {
            if (!m9422f(abstractC1910k)) {
                throw new C1834h1("Failed to determine bitstream type");
            }
            abstractC1910k.mo7650k();
        }
        if (!this.f8531d) {
            AbstractC1849b0 mo7663f = this.f8529b.mo7663f(0, 1);
            this.f8529b.mo7665o();
            this.f8530c.mo7760d(this.f8529b, mo7663f);
            this.f8531d = true;
        }
        return this.f8530c.mo7762g(abstractC1910k, c2041x);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
