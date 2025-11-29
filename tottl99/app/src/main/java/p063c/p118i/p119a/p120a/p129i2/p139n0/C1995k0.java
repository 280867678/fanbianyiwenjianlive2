package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.C1853d;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.n0.k0 */
/* loaded from: classes.dex */
final class C1995k0 {

    /* renamed from: a */
    private final List<C2503v0> f8744a;

    /* renamed from: b */
    private final AbstractC1849b0[] f8745b;

    public C1995k0(List<C2503v0> list) {
        this.f8744a = list;
        this.f8745b = new AbstractC1849b0[list.size()];
    }

    /* renamed from: a */
    public void mo7793a(long j, C2419b0 c2419b0) {
        if (c2419b0.mo8867a() < 9) {
            return;
        }
        int mo8880n = c2419b0.mo8880n();
        int mo8880n2 = c2419b0.mo8880n();
        int mo8853D = c2419b0.mo8853D();
        if (mo8880n != 434 || mo8880n2 != 1195456820 || mo8853D != 3) {
            return;
        }
        C1853d.m8892b(j, c2419b0, this.f8745b);
    }

    /* renamed from: b */
    public void mo7794b(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        for (int i = 0; i < this.f8745b.length; i++) {
            c1991d.mo7789a();
            AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 3);
            C2503v0 c2503v0 = this.f8744a.get(i);
            String str = c2503v0.f10662l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String valueOf = String.valueOf(str);
            C2427f.m11763b(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            mo7663f.mo7626e(new C2503v0.C2505b().mo9064S(c1991d.mo7790b()).mo9076e0(str).mo9078g0(c2503v0.f10654d).mo9067V(c2503v0.f10653c).mo9051F(c2503v0.f10648D).mo9065T(c2503v0.f10664n).mo9050E());
            this.f8745b[i] = mo7663f;
        }
    }
}
