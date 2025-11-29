package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class y4 extends v4 {

    /* renamed from: c  reason: collision with root package name */
    private static final Class<?> f6378c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private y4() {
        super();
    }

    private static <E> List<E> c(Object obj, long j) {
        return (List) z6.f(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.v4
    final <L> List<L> a(Object obj, long j) {
        return a(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.v4
    final void b(Object obj, long j) {
        Object obj2;
        List list = (List) z6.f(obj, j);
        if (list instanceof s4) {
            obj2 = ((s4) list).R();
        } else if (!f6378c.isAssignableFrom(list.getClass())) {
            if (!(list instanceof y5) || !(list instanceof l4)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                l4 l4Var = (l4) list;
                if (l4Var.zza()) {
                    l4Var.Q();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        z6.a(obj, j, obj2);
    }

    private static <L> List<L> a(Object obj, long j, int i) {
        ArrayList arrayList;
        List<L> list;
        List<L> c2 = c(obj, j);
        if (c2.isEmpty()) {
            if (c2 instanceof s4) {
                list = new t4(i);
            } else if (!(c2 instanceof y5) || !(c2 instanceof l4)) {
                list = new ArrayList<>(i);
            } else {
                list = ((l4) c2).zza(i);
            }
            z6.a(obj, j, list);
            return list;
        }
        if (f6378c.isAssignableFrom(c2.getClass())) {
            ArrayList arrayList2 = new ArrayList(c2.size() + i);
            arrayList2.addAll(c2);
            z6.a(obj, j, arrayList2);
            arrayList = arrayList2;
        } else if (c2 instanceof y6) {
            t4 t4Var = new t4(c2.size() + i);
            t4Var.addAll((y6) c2);
            z6.a(obj, j, t4Var);
            arrayList = t4Var;
        } else if (!(c2 instanceof y5) || !(c2 instanceof l4)) {
            return c2;
        } else {
            l4 l4Var = (l4) c2;
            if (l4Var.zza()) {
                return c2;
            }
            l4 zza = l4Var.zza(c2.size() + i);
            z6.a(obj, j, zza);
            return zza;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.v4
    final <E> void a(Object obj, Object obj2, long j) {
        List c2 = c(obj2, j);
        List a2 = a(obj, j, c2.size());
        int size = a2.size();
        int size2 = c2.size();
        if (size > 0 && size2 > 0) {
            a2.addAll(c2);
        }
        if (size > 0) {
            c2 = a2;
        }
        z6.a(obj, j, c2);
    }
}
