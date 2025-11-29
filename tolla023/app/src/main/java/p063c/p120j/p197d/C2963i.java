package p063c.p120j.p197d;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p120j.p197d.p198t.C2975b;
import p063c.p120j.p197d.p204v.C3000a;
import p063c.p120j.p197d.p207w.C3015a;
import p063c.p120j.p197d.p209x.C3027i;
import p063c.p120j.p197d.p213y.C3067b;
import p063c.p120j.p197d.p217z.C3086a;

/* renamed from: c.j.d.i */
/* loaded from: classes.dex */
public final class C2963i implements AbstractC2967m {

    /* renamed from: a */
    private Map<EnumC2959e, ?> f12492a;

    /* renamed from: b */
    private AbstractC2967m[] f12493b;

    /* renamed from: b */
    private C2969o m16759b(C2957c c2957c) {
        AbstractC2967m[] abstractC2967mArr = this.f12493b;
        if (abstractC2967mArr != null) {
            for (AbstractC2967m abstractC2967m : abstractC2967mArr) {
                try {
                    return abstractC2967m.mo16225a(c2957c, this.f12492a);
                } catch (AbstractC2968n unused) {
                }
            }
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    public C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        m16757d(map);
        return m16759b(c2957c);
    }

    /* renamed from: c */
    public C2969o m16758c(C2957c c2957c) {
        if (this.f12493b == null) {
            m16757d(null);
        }
        return m16759b(c2957c);
    }

    /* renamed from: d */
    public void m16757d(Map<EnumC2959e, ?> map) {
        this.f12492a = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EnumC2959e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(EnumC2959e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(EnumC2955a.UPC_A) && !collection.contains(EnumC2955a.UPC_E) && !collection.contains(EnumC2955a.EAN_13) && !collection.contains(EnumC2955a.EAN_8) && !collection.contains(EnumC2955a.CODABAR) && !collection.contains(EnumC2955a.CODE_39) && !collection.contains(EnumC2955a.CODE_93) && !collection.contains(EnumC2955a.CODE_128) && !collection.contains(EnumC2955a.ITF) && !collection.contains(EnumC2955a.RSS_14) && !collection.contains(EnumC2955a.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new C3027i(map));
            }
            if (collection.contains(EnumC2955a.QR_CODE)) {
                arrayList.add(new C3086a());
            }
            if (collection.contains(EnumC2955a.DATA_MATRIX)) {
                arrayList.add(new C3000a());
            }
            if (collection.contains(EnumC2955a.AZTEC)) {
                arrayList.add(new C2975b());
            }
            if (collection.contains(EnumC2955a.PDF_417)) {
                arrayList.add(new C3067b());
            }
            if (collection.contains(EnumC2955a.MAXICODE)) {
                arrayList.add(new C3015a());
            }
            if (z && z2) {
                arrayList.add(new C3027i(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new C3027i(map));
            }
            arrayList.add(new C3086a());
            arrayList.add(new C3000a());
            arrayList.add(new C2975b());
            arrayList.add(new C3067b());
            arrayList.add(new C3015a());
            if (z2) {
                arrayList.add(new C3027i(map));
            }
        }
        this.f12493b = (AbstractC2967m[]) arrayList.toArray(new AbstractC2967m[arrayList.size()]);
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    public void reset() {
        AbstractC2967m[] abstractC2967mArr = this.f12493b;
        if (abstractC2967mArr != null) {
            for (AbstractC2967m abstractC2967m : abstractC2967mArr) {
                abstractC2967m.reset();
            }
        }
    }
}
