package p063c.p120j.p197d.p209x;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2968n;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.j */
/* loaded from: classes.dex */
public final class C3028j extends AbstractC3029k {

    /* renamed from: a */
    private final AbstractC3034p[] f12664a;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3028j(Map<EnumC2959e, ?> map) {
        AbstractC3029k c3030l;
        Collection collection = map == null ? null : (Collection) map.get(EnumC2959e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC2955a.EAN_13)) {
                new C3023e();
            } else {
                c3030l = collection.contains(EnumC2955a.UPC_A) ? new C3030l() : c3030l;
                if (collection.contains(EnumC2955a.EAN_8)) {
                    arrayList.add(new C3024f());
                }
                if (collection.contains(EnumC2955a.UPC_E)) {
                    arrayList.add(new C3035q());
                }
            }
            arrayList.add(c3030l);
            if (collection.contains(EnumC2955a.EAN_8)) {
            }
            if (collection.contains(EnumC2955a.UPC_E)) {
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C3023e());
            arrayList.add(new C3024f());
            arrayList.add(new C3035q());
        }
        this.f12664a = (AbstractC3034p[]) arrayList.toArray(new AbstractC3034p[arrayList.size()]);
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        boolean z;
        int[] m16484o = AbstractC3034p.m16484o(c2981a);
        for (AbstractC3034p abstractC3034p : this.f12664a) {
            try {
                C2969o mo16487l = abstractC3034p.mo16487l(i, c2981a, m16484o, map);
                boolean z2 = mo16487l.m16751b() == EnumC2955a.EAN_13 && mo16487l.m16747f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(EnumC2959e.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(EnumC2955a.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return mo16487l;
                    }
                    C2969o c2969o = new C2969o(mo16487l.m16747f().substring(1), mo16487l.m16750c(), mo16487l.m16748e(), EnumC2955a.UPC_A);
                    c2969o.m16746g(mo16487l.m16749d());
                    return c2969o;
                }
                z = true;
                if (z2) {
                }
                return mo16487l;
            } catch (AbstractC2968n unused) {
            }
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k, p063c.p120j.p197d.AbstractC2967m
    public void reset() {
        for (AbstractC3034p abstractC3034p : this.f12664a) {
            abstractC3034p.reset();
        }
    }
}
