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
import p063c.p120j.p197d.p209x.p210r.C3040e;
import p063c.p120j.p197d.p209x.p210r.p211g.C3045d;

/* renamed from: c.j.d.x.i */
/* loaded from: classes.dex */
public final class C3027i extends AbstractC3029k {

    /* renamed from: a */
    private final AbstractC3029k[] f12663a;

    public C3027i(Map<EnumC2959e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC2959e.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(EnumC2959e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC2955a.EAN_13) || collection.contains(EnumC2955a.UPC_A) || collection.contains(EnumC2955a.EAN_8) || collection.contains(EnumC2955a.UPC_E)) {
                arrayList.add(new C3028j(map));
            }
            if (collection.contains(EnumC2955a.CODE_39)) {
                arrayList.add(new C3021c(z));
            }
            if (collection.contains(EnumC2955a.CODE_93)) {
                arrayList.add(new C3022d());
            }
            if (collection.contains(EnumC2955a.CODE_128)) {
                arrayList.add(new C3020b());
            }
            if (collection.contains(EnumC2955a.ITF)) {
                arrayList.add(new C3026h());
            }
            if (collection.contains(EnumC2955a.CODABAR)) {
                arrayList.add(new C3019a());
            }
            if (collection.contains(EnumC2955a.RSS_14)) {
                arrayList.add(new C3040e());
            }
            if (collection.contains(EnumC2955a.RSS_EXPANDED)) {
                arrayList.add(new C3045d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C3028j(map));
            arrayList.add(new C3021c());
            arrayList.add(new C3019a());
            arrayList.add(new C3022d());
            arrayList.add(new C3020b());
            arrayList.add(new C3026h());
            arrayList.add(new C3040e());
            arrayList.add(new C3045d());
        }
        this.f12663a = (AbstractC3029k[]) arrayList.toArray(new AbstractC3029k[arrayList.size()]);
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        for (AbstractC3029k abstractC3029k : this.f12663a) {
            try {
                return abstractC3029k.mo16431b(i, c2981a, map);
            } catch (AbstractC2968n unused) {
            }
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k, p063c.p120j.p197d.AbstractC2967m
    public void reset() {
        for (AbstractC3029k abstractC3029k : this.f12663a) {
            abstractC3029k.reset();
        }
    }
}
