package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ey */
/* loaded from: classes.dex */
final class C3214ey extends AbstractC3211ev {

    /* renamed from: a */
    private static final Class<?> f20145a = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private C3214ey() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3211ev
    /* renamed from: a */
    final <L> List<L> mo17931a(Object obj, long j) {
        return m17930a(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3211ev
    /* renamed from: b */
    final void mo17928b(Object obj, long j) {
        Object obj2;
        List list = (List) C3269gz.m17622f(obj, j);
        if (list instanceof AbstractC3208es) {
            obj2 = ((AbstractC3208es) list).mo17656c();
        } else if (!f20145a.isAssignableFrom(list.getClass())) {
            if (!(list instanceof AbstractC3241fy) || !(list instanceof AbstractC3201el)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                AbstractC3201el elVar = (AbstractC3201el) list;
                if (elVar.mo17937a()) {
                    elVar.mo17944b();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        C3269gz.m17645a(obj, j, obj2);
    }

    /* renamed from: a */
    private static <L> List<L> m17930a(Object obj, long j, int i) {
        List<L> list;
        List<L> c = m17927c(obj, j);
        if (c.isEmpty()) {
            if (c instanceof AbstractC3208es) {
                list = new C3209et(i);
            } else if (!(c instanceof AbstractC3241fy) || !(c instanceof AbstractC3201el)) {
                list = new ArrayList<>(i);
            } else {
                list = ((AbstractC3201el) c).mo17831a(i);
            }
            C3269gz.m17645a(obj, j, list);
            return list;
        } else if (f20145a.isAssignableFrom(c.getClass())) {
            ArrayList arrayList = new ArrayList(c.size() + i);
            arrayList.addAll(c);
            C3269gz.m17645a(obj, j, arrayList);
            return arrayList;
        } else if (c instanceof C3268gy) {
            C3209et etVar = new C3209et(c.size() + i);
            etVar.addAll((C3268gy) c);
            C3269gz.m17645a(obj, j, etVar);
            return etVar;
        } else if (!(c instanceof AbstractC3241fy) || !(c instanceof AbstractC3201el)) {
            return c;
        } else {
            AbstractC3201el elVar = (AbstractC3201el) c;
            if (elVar.mo17937a()) {
                return c;
            }
            AbstractC3201el a = elVar.mo17831a(c.size() + i);
            C3269gz.m17645a(obj, j, a);
            return a;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3211ev
    /* renamed from: a */
    final <E> void mo17929a(Object obj, Object obj2, long j) {
        List c = m17927c(obj2, j);
        List a = m17930a(obj, j, c.size());
        int size = a.size();
        int size2 = c.size();
        if (size > 0 && size2 > 0) {
            a.addAll(c);
        }
        if (size > 0) {
            c = a;
        }
        C3269gz.m17645a(obj, j, c);
    }

    /* renamed from: c */
    private static <E> List<E> m17927c(Object obj, long j) {
        return (List) C3269gz.m17622f(obj, j);
    }
}
