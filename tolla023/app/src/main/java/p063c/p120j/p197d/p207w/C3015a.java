package p063c.p120j.p197d.p207w;

import java.util.Map;
import p063c.p120j.p197d.AbstractC2967m;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p207w.p208b.C3018c;

/* renamed from: c.j.d.w.a */
/* loaded from: classes.dex */
public final class C3015a implements AbstractC2967m {

    /* renamed from: a */
    private static final C2971q[] f12630a = new C2971q[0];

    /* renamed from: b */
    private final C3018c f12631b = new C3018c();

    /* renamed from: b */
    private static C2982b m16546b(C2982b c2982b) {
        int[] m16680f = c2982b.m16680f();
        if (m16680f != null) {
            int i = m16680f[0];
            int i2 = m16680f[1];
            int i3 = m16680f[2];
            int i4 = m16680f[3];
            C2982b c2982b2 = new C2982b(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (c2982b.m16682d(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        c2982b2.m16674l(i7, i5);
                    }
                }
            }
            return c2982b2;
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    public C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        if (map == null || !map.containsKey(EnumC2959e.PURE_BARCODE)) {
            throw C2964j.m16756a();
        }
        C2985e m16534b = this.f12631b.m16534b(m16546b(c2957c.m16772a()), map);
        C2969o c2969o = new C2969o(m16534b.m16659h(), m16534b.m16662e(), f12630a, EnumC2955a.MAXICODE);
        String m16665b = m16534b.m16665b();
        if (m16665b != null) {
            c2969o.m16745h(EnumC2970p.ERROR_CORRECTION_LEVEL, m16665b);
        }
        return c2969o;
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    public void reset() {
    }
}
