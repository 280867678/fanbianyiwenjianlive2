package p063c.p118i.p195d;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p118i.p195d.p196t.C2951b;
import p063c.p118i.p195d.p202v.C2976a;
import p063c.p118i.p195d.p205w.C2991a;
import p063c.p118i.p195d.p207x.C3003i;
import p063c.p118i.p195d.p211y.C3043b;
import p063c.p118i.p195d.p215z.C3062a;

/* renamed from: c.i.d.i */
/* loaded from: classes.dex */
public final class C2939i implements AbstractC2943m {

    /* renamed from: a */
    private Map<EnumC2935e, ?> f12464a;

    /* renamed from: b */
    private AbstractC2943m[] f12465b;

    /* renamed from: b */
    private C2945o m15752b(C2933c c2933c) {
        AbstractC2943m[] abstractC2943mArr = this.f12465b;
        if (abstractC2943mArr != null) {
            for (AbstractC2943m abstractC2943m : abstractC2943mArr) {
                try {
                    return abstractC2943m.mo15218a(c2933c, this.f12464a);
                } catch (AbstractC2944n unused) {
                }
            }
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    public C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        m15750d(map);
        return m15752b(c2933c);
    }

    /* renamed from: c */
    public C2945o m15751c(C2933c c2933c) {
        if (this.f12465b == null) {
            m15750d(null);
        }
        return m15752b(c2933c);
    }

    /* renamed from: d */
    public void m15750d(Map<EnumC2935e, ?> map) {
        this.f12464a = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EnumC2935e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(EnumC2935e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(EnumC2931a.UPC_A) && !collection.contains(EnumC2931a.UPC_E) && !collection.contains(EnumC2931a.EAN_13) && !collection.contains(EnumC2931a.EAN_8) && !collection.contains(EnumC2931a.CODABAR) && !collection.contains(EnumC2931a.CODE_39) && !collection.contains(EnumC2931a.CODE_93) && !collection.contains(EnumC2931a.CODE_128) && !collection.contains(EnumC2931a.ITF) && !collection.contains(EnumC2931a.RSS_14) && !collection.contains(EnumC2931a.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new C3003i(map));
            }
            if (collection.contains(EnumC2931a.QR_CODE)) {
                arrayList.add(new C3062a());
            }
            if (collection.contains(EnumC2931a.DATA_MATRIX)) {
                arrayList.add(new C2976a());
            }
            if (collection.contains(EnumC2931a.AZTEC)) {
                arrayList.add(new C2951b());
            }
            if (collection.contains(EnumC2931a.PDF_417)) {
                arrayList.add(new C3043b());
            }
            if (collection.contains(EnumC2931a.MAXICODE)) {
                arrayList.add(new C2991a());
            }
            if (z && z2) {
                arrayList.add(new C3003i(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new C3003i(map));
            }
            arrayList.add(new C3062a());
            arrayList.add(new C2976a());
            arrayList.add(new C2951b());
            arrayList.add(new C3043b());
            arrayList.add(new C2991a());
            if (z2) {
                arrayList.add(new C3003i(map));
            }
        }
        this.f12465b = (AbstractC2943m[]) arrayList.toArray(new AbstractC2943m[arrayList.size()]);
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    public void reset() {
        AbstractC2943m[] abstractC2943mArr = this.f12465b;
        if (abstractC2943mArr != null) {
            for (AbstractC2943m abstractC2943m : abstractC2943mArr) {
                abstractC2943m.reset();
            }
        }
    }
}
