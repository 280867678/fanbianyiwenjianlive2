package p063c.p118i.p195d.p207x;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2944n;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.j */
/* loaded from: classes.dex */
public final class C3004j extends AbstractC3005k {

    /* renamed from: a */
    private final AbstractC3010p[] f12636a;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3004j(Map<EnumC2935e, ?> map) {
        AbstractC3010p c3006l;
        Collection collection = map == null ? null : (Collection) map.get(EnumC2935e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC2931a.EAN_13)) {
                new C2999e();
            } else {
                c3006l = collection.contains(EnumC2931a.UPC_A) ? new C3006l() : c3006l;
                if (collection.contains(EnumC2931a.EAN_8)) {
                    arrayList.add(new C3000f());
                }
                if (collection.contains(EnumC2931a.UPC_E)) {
                    arrayList.add(new C3011q());
                }
            }
            arrayList.add(c3006l);
            if (collection.contains(EnumC2931a.EAN_8)) {
            }
            if (collection.contains(EnumC2931a.UPC_E)) {
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C2999e());
            arrayList.add(new C3000f());
            arrayList.add(new C3011q());
        }
        this.f12636a = (AbstractC3010p[]) arrayList.toArray(new AbstractC3010p[arrayList.size()]);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        boolean z;
        int[] m15477o = AbstractC3010p.m15477o(c2957a);
        for (AbstractC3010p abstractC3010p : this.f12636a) {
            try {
                C2945o mo15480l = abstractC3010p.mo15480l(i, c2957a, m15477o, map);
                boolean z2 = mo15480l.m15744b() == EnumC2931a.EAN_13 && mo15480l.m15740f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(EnumC2935e.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(EnumC2931a.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return mo15480l;
                    }
                    C2945o c2945o = new C2945o(mo15480l.m15740f().substring(1), mo15480l.m15743c(), mo15480l.m15741e(), EnumC2931a.UPC_A);
                    c2945o.m15739g(mo15480l.m15742d());
                    return c2945o;
                }
                z = true;
                if (z2) {
                }
                return mo15480l;
            } catch (AbstractC2944n unused) {
            }
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k, p063c.p118i.p195d.AbstractC2943m
    public void reset() {
        for (AbstractC3010p abstractC3010p : this.f12636a) {
            abstractC3010p.reset();
        }
    }
}
