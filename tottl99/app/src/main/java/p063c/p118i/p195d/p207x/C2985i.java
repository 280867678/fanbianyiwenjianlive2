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
import p063c.p118i.p195d.p207x.p208r.C2998e;
import p063c.p118i.p195d.p207x.p208r.p209g.C3003d;

/* renamed from: c.i.d.x.i */
/* loaded from: classes.dex */
public final class C2985i extends AbstractC2987k {

    /* renamed from: a */
    private final AbstractC2987k[] f12629a;

    public C2985i(Map<EnumC2917e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC2917e.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(EnumC2917e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC2913a.EAN_13) || collection.contains(EnumC2913a.UPC_A) || collection.contains(EnumC2913a.EAN_8) || collection.contains(EnumC2913a.UPC_E)) {
                arrayList.add(new C2986j(map));
            }
            if (collection.contains(EnumC2913a.CODE_39)) {
                arrayList.add(new C2979c(z));
            }
            if (collection.contains(EnumC2913a.CODE_93)) {
                arrayList.add(new C2980d());
            }
            if (collection.contains(EnumC2913a.CODE_128)) {
                arrayList.add(new C2978b());
            }
            if (collection.contains(EnumC2913a.ITF)) {
                arrayList.add(new C2984h());
            }
            if (collection.contains(EnumC2913a.CODABAR)) {
                arrayList.add(new C2977a());
            }
            if (collection.contains(EnumC2913a.RSS_14)) {
                arrayList.add(new C2998e());
            }
            if (collection.contains(EnumC2913a.RSS_EXPANDED)) {
                arrayList.add(new C3003d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C2986j(map));
            arrayList.add(new C2979c());
            arrayList.add(new C2977a());
            arrayList.add(new C2980d());
            arrayList.add(new C2978b());
            arrayList.add(new C2984h());
            arrayList.add(new C2998e());
            arrayList.add(new C3003d());
        }
        this.f12629a = (AbstractC2987k[]) arrayList.toArray(new AbstractC2987k[arrayList.size()]);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        for (AbstractC2987k abstractC2987k : this.f12629a) {
            try {
                return abstractC2987k.mo10279b(i, c2939a, map);
            } catch (AbstractC2926n unused) {
            }
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k, p063c.p118i.p195d.AbstractC2925m
    public void reset() {
        for (AbstractC2987k abstractC2987k : this.f12629a) {
            abstractC2987k.reset();
        }
    }
}
