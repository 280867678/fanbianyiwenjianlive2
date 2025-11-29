package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzis extends zziq {

    /* renamed from: c */
    public static final Class<?> f20700c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public zzis() {
        super();
    }

    /* renamed from: c */
    public static <E> List<E> m23502c(Object obj, long j) {
        return (List) zzkt.m23193f(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    /* renamed from: a */
    public final <L> List<L> mo23506a(Object obj, long j) {
        return m23505a(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    /* renamed from: b */
    public final void mo23503b(Object obj, long j) {
        Object obj2;
        List list = (List) zzkt.m23193f(obj, j);
        if (list instanceof zzin) {
            obj2 = ((zzin) list).mo23227d();
        } else if (!f20700c.isAssignableFrom(list.getClass())) {
            if (!(list instanceof zzjs) || !(list instanceof zzid)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                zzid zzidVar = (zzid) list;
                if (zzidVar.mo23527b()) {
                    zzidVar.mo23526c();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        zzkt.m23216a(obj, j, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <L> List<L> m23505a(Object obj, long j, int i) {
        zzio zzioVar;
        List<L> list;
        List<L> c = m23502c(obj, j);
        if (c.isEmpty()) {
            if (c instanceof zzin) {
                list = new zzio(i);
            } else if (!(c instanceof zzjs) || !(c instanceof zzid)) {
                list = new ArrayList<>(i);
            } else {
                list = ((zzid) c).mo23404a(i);
            }
            zzkt.m23216a(obj, j, list);
            return list;
        }
        if (f20700c.isAssignableFrom(c.getClass())) {
            ArrayList arrayList = new ArrayList(c.size() + i);
            arrayList.addAll(c);
            zzkt.m23216a(obj, j, arrayList);
            zzioVar = arrayList;
        } else if (c instanceof zzks) {
            zzio zzioVar2 = new zzio(c.size() + i);
            zzioVar2.addAll((zzks) c);
            zzkt.m23216a(obj, j, zzioVar2);
            zzioVar = zzioVar2;
        } else if (!(c instanceof zzjs) || !(c instanceof zzid)) {
            return c;
        } else {
            zzid zzidVar = (zzid) c;
            if (zzidVar.mo23527b()) {
                return c;
            }
            zzid a = zzidVar.mo23404a(c.size() + i);
            zzkt.m23216a(obj, j, a);
            return a;
        }
        return zzioVar;
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    /* renamed from: a */
    public final <E> void mo23504a(Object obj, Object obj2, long j) {
        List c = m23502c(obj2, j);
        List a = m23505a(obj, j, c.size());
        int size = a.size();
        int size2 = c.size();
        if (size > 0 && size2 > 0) {
            a.addAll(c);
        }
        if (size > 0) {
            c = a;
        }
        zzkt.m23216a(obj, j, c);
    }
}
