package p063c.p120j.p121a.p122a.p131i2.p141n0;

import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.C1895d;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.n0.k0 */
/* loaded from: classes.dex */
final class C2037k0 {

    /* renamed from: a */
    private final List<C2545v0> f8778a;

    /* renamed from: b */
    private final AbstractC1891b0[] f8779b;

    public C2037k0(List<C2545v0> list) {
        this.f8778a = list;
        this.f8779b = new AbstractC1891b0[list.size()];
    }

    /* renamed from: a */
    public void m20049a(long j, C2461b0 c2461b0) {
        if (c2461b0.m18614a() < 9) {
            return;
        }
        int m18601n = c2461b0.m18601n();
        int m18601n2 = c2461b0.m18601n();
        int m18628D = c2461b0.m18628D();
        if (m18601n != 434 || m18601n2 != 1195456820 || m18628D != 3) {
            return;
        }
        C1895d.m20546b(j, c2461b0, this.f8779b);
    }

    /* renamed from: b */
    public void m20048b(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        for (int i = 0; i < this.f8779b.length; i++) {
            c2033d.m20080a();
            AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 3);
            C2545v0 c2545v0 = this.f8778a.get(i);
            String str = c2545v0.f10696l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String valueOf = String.valueOf(str);
            C2469f.m18570b(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            mo12816f.mo12790e(new C2545v0.C2547b().m18031S(c2033d.m20079b()).m18014e0(str).m18010g0(c2545v0.f10688d).m18028V(c2545v0.f10687c).m18044F(c2545v0.f10682D).m18030T(c2545v0.f10698n).m18045E());
            this.f8779b[i] = mo12816f;
        }
    }
}
