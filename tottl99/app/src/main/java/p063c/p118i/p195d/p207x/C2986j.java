package p063c.p118i.p195d.p207x;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2926n;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.j */
/* loaded from: classes.dex */
public final class C2986j extends AbstractC2987k {

    /* renamed from: a */
    private final AbstractC2992p[] f12630a;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2986j(Map<EnumC2917e, ?> map) {
        AbstractC2992p c2988l;
        Collection collection = map == null ? null : (Collection) map.get(EnumC2917e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC2913a.EAN_13)) {
                new C2981e();
            } else {
                c2988l = collection.contains(EnumC2913a.UPC_A) ? new C2988l() : c2988l;
                if (collection.contains(EnumC2913a.EAN_8)) {
                    arrayList.add(new C2982f());
                }
                if (collection.contains(EnumC2913a.UPC_E)) {
                    arrayList.add(new C2993q());
                }
            }
            arrayList.add(c2988l);
            if (collection.contains(EnumC2913a.EAN_8)) {
            }
            if (collection.contains(EnumC2913a.UPC_E)) {
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C2981e());
            arrayList.add(new C2982f());
            arrayList.add(new C2993q());
        }
        this.f12630a = (AbstractC2992p[]) arrayList.toArray(new AbstractC2992p[arrayList.size()]);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        boolean z;
        int[] m14262o = AbstractC2992p.m14262o(c2939a);
        for (AbstractC2992p abstractC2992p : this.f12630a) {
            try {
                C2927o mo10283l = abstractC2992p.mo10283l(i, c2939a, m14262o, map);
                boolean z2 = mo10283l.mo10142b() == EnumC2913a.EAN_13 && mo10283l.mo10146f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(EnumC2917e.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(EnumC2913a.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return mo10283l;
                    }
                    C2927o c2927o = new C2927o(mo10283l.mo10146f().substring(1), mo10283l.mo10143c(), mo10283l.mo10145e(), EnumC2913a.UPC_A);
                    c2927o.mo10147g(mo10283l.mo10144d());
                    return c2927o;
                }
                z = true;
                if (z2) {
                }
                return mo10283l;
            } catch (AbstractC2926n unused) {
            }
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k, p063c.p118i.p195d.AbstractC2925m
    public void reset() {
        for (AbstractC2992p abstractC2992p : this.f12630a) {
            abstractC2992p.reset();
        }
    }
}
