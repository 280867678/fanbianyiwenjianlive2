package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.n0.n */
/* loaded from: classes.dex */
public final class C1998n implements AbstractC1999o {

    /* renamed from: a */
    private final List<AbstractC1987i0.C1988a> f8759a;

    /* renamed from: b */
    private final AbstractC1849b0[] f8760b;

    /* renamed from: c */
    private boolean f8761c;

    /* renamed from: d */
    private int f8762d;

    /* renamed from: e */
    private int f8763e;

    /* renamed from: f */
    private long f8764f;

    public C1998n(List<AbstractC1987i0.C1988a> list) {
        this.f8759a = list;
        this.f8760b = new AbstractC1849b0[list.size()];
    }

    /* renamed from: a */
    private boolean m9650a(C2419b0 c2419b0, int i) {
        if (c2419b0.mo8867a() == 0) {
            return false;
        }
        if (c2419b0.mo8853D() != i) {
            this.f8761c = false;
        }
        this.f8762d--;
        return this.f8761c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        AbstractC1849b0[] abstractC1849b0Arr;
        if (this.f8761c) {
            if (this.f8762d == 2 && !m9650a(c2419b0, 32)) {
                return;
            }
            if (this.f8762d == 1 && !m9650a(c2419b0, 0)) {
                return;
            }
            int mo8871e = c2419b0.mo8871e();
            int mo8867a = c2419b0.mo8867a();
            for (AbstractC1849b0 abstractC1849b0 : this.f8760b) {
                c2419b0.mo8865P(mo8871e);
                abstractC1849b0.mo7624c(c2419b0, mo8867a);
            }
            this.f8763e += mo8867a;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8761c = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
        if (this.f8761c) {
            for (AbstractC1849b0 abstractC1849b0 : this.f8760b) {
                abstractC1849b0.mo7625d(this.f8764f, 1, this.f8763e, 0, null);
            }
            this.f8761c = false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        for (int i = 0; i < this.f8760b.length; i++) {
            AbstractC1987i0.C1988a c1988a = this.f8759a.get(i);
            c1991d.mo7789a();
            AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 3);
            mo7663f.mo7626e(new C2503v0.C2505b().mo9064S(c1991d.mo7790b()).mo9076e0("application/dvbsubs").mo9065T(Collections.singletonList(c1988a.f8699c)).mo9067V(c1988a.f8697a).mo9050E());
            this.f8760b[i] = mo7663f;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f8761c = true;
        this.f8764f = j;
        this.f8763e = 0;
        this.f8762d = 2;
    }
}
