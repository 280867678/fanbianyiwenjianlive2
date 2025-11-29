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
import p063c.p118i.p195d.p207x.p208r.C3016e;
import p063c.p118i.p195d.p207x.p208r.p209g.C3021d;

/* renamed from: c.i.d.x.i */
/* loaded from: classes.dex */
public final class C3003i extends AbstractC3005k {

    /* renamed from: a */
    private final AbstractC3005k[] f12635a;

    public C3003i(Map<EnumC2935e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC2935e.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(EnumC2935e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC2931a.EAN_13) || collection.contains(EnumC2931a.UPC_A) || collection.contains(EnumC2931a.EAN_8) || collection.contains(EnumC2931a.UPC_E)) {
                arrayList.add(new C3004j(map));
            }
            if (collection.contains(EnumC2931a.CODE_39)) {
                arrayList.add(new C2997c(z));
            }
            if (collection.contains(EnumC2931a.CODE_93)) {
                arrayList.add(new C2998d());
            }
            if (collection.contains(EnumC2931a.CODE_128)) {
                arrayList.add(new C2996b());
            }
            if (collection.contains(EnumC2931a.ITF)) {
                arrayList.add(new C3002h());
            }
            if (collection.contains(EnumC2931a.CODABAR)) {
                arrayList.add(new C2995a());
            }
            if (collection.contains(EnumC2931a.RSS_14)) {
                arrayList.add(new C3016e());
            }
            if (collection.contains(EnumC2931a.RSS_EXPANDED)) {
                arrayList.add(new C3021d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C3004j(map));
            arrayList.add(new C2997c());
            arrayList.add(new C2995a());
            arrayList.add(new C2998d());
            arrayList.add(new C2996b());
            arrayList.add(new C3002h());
            arrayList.add(new C3016e());
            arrayList.add(new C3021d());
        }
        this.f12635a = (AbstractC3005k[]) arrayList.toArray(new AbstractC3005k[arrayList.size()]);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        for (AbstractC3005k abstractC3005k : this.f12635a) {
            try {
                return abstractC3005k.mo15424b(i, c2957a, map);
            } catch (AbstractC2944n unused) {
            }
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k, p063c.p118i.p195d.AbstractC2943m
    public void reset() {
        for (AbstractC3005k abstractC3005k : this.f12635a) {
            abstractC3005k.reset();
        }
    }
}
