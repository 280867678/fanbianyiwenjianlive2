package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ey */
/* loaded from: classes.dex */
final class C3577ey extends AbstractC3574ev {

    /* renamed from: a */
    private static final Class<?> f22171a = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private C3577ey() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3574ev
    /* renamed from: a */
    final <L> List<L> mo20516a(Object obj, long j) {
        return m20515a(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3574ev
    /* renamed from: b */
    final void mo20513b(Object obj, long j) {
        Object obj2;
        List list = (List) C3632gz.m20207f(obj, j);
        if (list instanceof AbstractC3571es) {
            obj2 = ((AbstractC3571es) list).mo20241c();
        } else if (!f22171a.isAssignableFrom(list.getClass())) {
            if (!(list instanceof AbstractC3604fy) || !(list instanceof AbstractC3564el)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                AbstractC3564el elVar = (AbstractC3564el) list;
                if (elVar.mo20522a()) {
                    elVar.mo20529b();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        C3632gz.m20230a(obj, j, obj2);
    }

    /* renamed from: a */
    private static <L> List<L> m20515a(Object obj, long j, int i) {
        List<L> list;
        List<L> c = m20512c(obj, j);
        if (c.isEmpty()) {
            if (c instanceof AbstractC3571es) {
                list = new C3572et(i);
            } else if (!(c instanceof AbstractC3604fy) || !(c instanceof AbstractC3564el)) {
                list = new ArrayList<>(i);
            } else {
                list = ((AbstractC3564el) c).mo20416a(i);
            }
            C3632gz.m20230a(obj, j, list);
            return list;
        } else if (f22171a.isAssignableFrom(c.getClass())) {
            ArrayList arrayList = new ArrayList(c.size() + i);
            arrayList.addAll(c);
            C3632gz.m20230a(obj, j, arrayList);
            return arrayList;
        } else if (c instanceof C3631gy) {
            C3572et etVar = new C3572et(c.size() + i);
            etVar.addAll((C3631gy) c);
            C3632gz.m20230a(obj, j, etVar);
            return etVar;
        } else if (!(c instanceof AbstractC3604fy) || !(c instanceof AbstractC3564el)) {
            return c;
        } else {
            AbstractC3564el elVar = (AbstractC3564el) c;
            if (elVar.mo20522a()) {
                return c;
            }
            AbstractC3564el a = elVar.mo20416a(c.size() + i);
            C3632gz.m20230a(obj, j, a);
            return a;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3574ev
    /* renamed from: a */
    final <E> void mo20514a(Object obj, Object obj2, long j) {
        List c = m20512c(obj2, j);
        List a = m20515a(obj, j, c.size());
        int size = a.size();
        int size2 = c.size();
        if (size > 0 && size2 > 0) {
            a.addAll(c);
        }
        if (size > 0) {
            c = a;
        }
        C3632gz.m20230a(obj, j, c);
    }

    /* renamed from: c */
    private static <E> List<E> m20512c(Object obj, long j) {
        return (List) C3632gz.m20207f(obj, j);
    }
}
