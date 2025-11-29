package p063c.p120j.p197d.p209x;

import java.util.Map;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.l */
/* loaded from: classes.dex */
public final class C3030l extends AbstractC3034p {

    /* renamed from: i */
    private final AbstractC3034p f12665i = new C3023e();

    /* renamed from: r */
    private static C2969o m16500r(C2969o c2969o) {
        String m16747f = c2969o.m16747f();
        if (m16747f.charAt(0) == '0') {
            C2969o c2969o2 = new C2969o(m16747f.substring(1), null, c2969o.m16748e(), EnumC2955a.UPC_A);
            if (c2969o.m16749d() != null) {
                c2969o2.m16746g(c2969o.m16749d());
            }
            return c2969o2;
        }
        throw C2961g.m16765a();
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k, p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    public C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        return m16500r(this.f12665i.mo16225a(c2957c, map));
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3034p, p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        return m16500r(this.f12665i.mo16431b(i, c2981a, map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: k */
    public int mo16480k(C2981a c2981a, int[] iArr, StringBuilder sb) {
        return this.f12665i.mo16480k(c2981a, iArr, sb);
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: l */
    public C2969o mo16487l(int i, C2981a c2981a, int[] iArr, Map<EnumC2959e, ?> map) {
        return m16500r(this.f12665i.mo16487l(i, c2981a, iArr, map));
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: p */
    EnumC2955a mo16479p() {
        return EnumC2955a.UPC_A;
    }
}
