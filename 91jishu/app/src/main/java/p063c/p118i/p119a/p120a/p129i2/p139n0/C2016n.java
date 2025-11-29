package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.n0.n */
/* loaded from: classes.dex */
public final class C2016n implements AbstractC2017o {

    /* renamed from: a */
    private final List<AbstractC2005i0.C2006a> f8765a;

    /* renamed from: b */
    private final AbstractC1867b0[] f8766b;

    /* renamed from: c */
    private boolean f8767c;

    /* renamed from: d */
    private int f8768d;

    /* renamed from: e */
    private int f8769e;

    /* renamed from: f */
    private long f8770f;

    public C2016n(List<AbstractC2005i0.C2006a> list) {
        this.f8765a = list;
        this.f8766b = new AbstractC1867b0[list.size()];
    }

    /* renamed from: a */
    private boolean m19031a(C2437b0 c2437b0, int i) {
        if (c2437b0.m17607a() == 0) {
            return false;
        }
        if (c2437b0.m17621D() != i) {
            this.f8767c = false;
        }
        this.f8768d--;
        return this.f8767c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        AbstractC1867b0[] abstractC1867b0Arr;
        if (this.f8767c) {
            if (this.f8768d == 2 && !m19031a(c2437b0, 32)) {
                return;
            }
            if (this.f8768d == 1 && !m19031a(c2437b0, 0)) {
                return;
            }
            int m17603e = c2437b0.m17603e();
            int m17607a = c2437b0.m17607a();
            for (AbstractC1867b0 abstractC1867b0 : this.f8766b) {
                c2437b0.m17609P(m17603e);
                abstractC1867b0.mo11881c(c2437b0, m17607a);
            }
            this.f8769e += m17607a;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8767c = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
        if (this.f8767c) {
            for (AbstractC1867b0 abstractC1867b0 : this.f8766b) {
                abstractC1867b0.mo11875d(this.f8770f, 1, this.f8769e, 0, null);
            }
            this.f8767c = false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        for (int i = 0; i < this.f8766b.length; i++) {
            AbstractC2005i0.C2006a c2006a = this.f8765a.get(i);
            c2009d.m19073a();
            AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 3);
            mo11906f.mo11880e(new C2521v0.C2523b().m17024S(c2009d.m19072b()).m17007e0("application/dvbsubs").m17023T(Collections.singletonList(c2006a.f8705c)).m17021V(c2006a.f8703a).m17038E());
            this.f8766b[i] = mo11906f;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f8767c = true;
        this.f8770f = j;
        this.f8769e = 0;
        this.f8768d = 2;
    }
}
