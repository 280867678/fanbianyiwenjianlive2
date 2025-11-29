package p063c.p118i.p195d;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p118i.p195d.p196t.C2933b;
import p063c.p118i.p195d.p202v.C2958a;
import p063c.p118i.p195d.p205w.C2973a;
import p063c.p118i.p195d.p207x.C2985i;
import p063c.p118i.p195d.p211y.C3025b;
import p063c.p118i.p195d.p215z.C3044a;

/* renamed from: c.i.d.i */
/* loaded from: classes.dex */
public final class C2921i implements AbstractC2925m {

    /* renamed from: a */
    private Map<EnumC2917e, ?> f12458a;

    /* renamed from: b */
    private AbstractC2925m[] f12459b;

    /* renamed from: b */
    private C2927o m13959b(C2915c c2915c) {
        AbstractC2925m[] abstractC2925mArr = this.f12459b;
        if (abstractC2925mArr != null) {
            for (AbstractC2925m abstractC2925m : abstractC2925mArr) {
                try {
                    return abstractC2925m.mo10136a(c2915c, this.f12458a);
                } catch (AbstractC2926n unused) {
                }
            }
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    public C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        mo10138d(map);
        return m13959b(c2915c);
    }

    /* renamed from: c */
    public C2927o mo10137c(C2915c c2915c) {
        if (this.f12459b == null) {
            mo10138d(null);
        }
        return m13959b(c2915c);
    }

    /* renamed from: d */
    public void mo10138d(Map<EnumC2917e, ?> map) {
        this.f12458a = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EnumC2917e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(EnumC2917e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(EnumC2913a.UPC_A) && !collection.contains(EnumC2913a.UPC_E) && !collection.contains(EnumC2913a.EAN_13) && !collection.contains(EnumC2913a.EAN_8) && !collection.contains(EnumC2913a.CODABAR) && !collection.contains(EnumC2913a.CODE_39) && !collection.contains(EnumC2913a.CODE_93) && !collection.contains(EnumC2913a.CODE_128) && !collection.contains(EnumC2913a.ITF) && !collection.contains(EnumC2913a.RSS_14) && !collection.contains(EnumC2913a.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new C2985i(map));
            }
            if (collection.contains(EnumC2913a.QR_CODE)) {
                arrayList.add(new C3044a());
            }
            if (collection.contains(EnumC2913a.DATA_MATRIX)) {
                arrayList.add(new C2958a());
            }
            if (collection.contains(EnumC2913a.AZTEC)) {
                arrayList.add(new C2933b());
            }
            if (collection.contains(EnumC2913a.PDF_417)) {
                arrayList.add(new C3025b());
            }
            if (collection.contains(EnumC2913a.MAXICODE)) {
                arrayList.add(new C2973a());
            }
            if (z && z2) {
                arrayList.add(new C2985i(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new C2985i(map));
            }
            arrayList.add(new C3044a());
            arrayList.add(new C2958a());
            arrayList.add(new C2933b());
            arrayList.add(new C3025b());
            arrayList.add(new C2973a());
            if (z2) {
                arrayList.add(new C2985i(map));
            }
        }
        this.f12459b = (AbstractC2925m[]) arrayList.toArray(new AbstractC2925m[arrayList.size()]);
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    public void reset() {
        AbstractC2925m[] abstractC2925mArr = this.f12459b;
        if (abstractC2925mArr != null) {
            for (AbstractC2925m abstractC2925m : abstractC2925mArr) {
                abstractC2925m.reset();
            }
        }
    }
}
