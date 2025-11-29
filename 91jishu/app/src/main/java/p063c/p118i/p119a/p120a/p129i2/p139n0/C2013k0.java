package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.C1871d;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.n0.k0 */
/* loaded from: classes.dex */
final class C2013k0 {

    /* renamed from: a */
    private final List<C2521v0> f8750a;

    /* renamed from: b */
    private final AbstractC1867b0[] f8751b;

    public C2013k0(List<C2521v0> list) {
        this.f8750a = list;
        this.f8751b = new AbstractC1867b0[list.size()];
    }

    /* renamed from: a */
    public void m19042a(long j, C2437b0 c2437b0) {
        if (c2437b0.m17607a() < 9) {
            return;
        }
        int m17594n = c2437b0.m17594n();
        int m17594n2 = c2437b0.m17594n();
        int m17621D = c2437b0.m17621D();
        if (m17594n != 434 || m17594n2 != 1195456820 || m17621D != 3) {
            return;
        }
        C1871d.m19539b(j, c2437b0, this.f8751b);
    }

    /* renamed from: b */
    public void m19041b(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        for (int i = 0; i < this.f8751b.length; i++) {
            c2009d.m19073a();
            AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 3);
            C2521v0 c2521v0 = this.f8750a.get(i);
            String str = c2521v0.f10668l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String valueOf = String.valueOf(str);
            C2445f.m17563b(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            mo11906f.mo11880e(new C2521v0.C2523b().m17024S(c2009d.m19072b()).m17007e0(str).m17003g0(c2521v0.f10660d).m17021V(c2521v0.f10659c).m17037F(c2521v0.f10654D).m17023T(c2521v0.f10670n).m17038E());
            this.f8751b[i] = mo11906f;
        }
    }
}
