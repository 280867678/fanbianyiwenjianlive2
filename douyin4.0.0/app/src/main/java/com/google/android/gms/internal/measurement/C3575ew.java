package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ew */
/* loaded from: classes.dex */
final class C3575ew extends AbstractC3574ev {
    private C3575ew() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3574ev
    /* renamed from: a */
    final <L> List<L> mo20516a(Object obj, long j) {
        AbstractC3564el c = m20518c(obj, j);
        if (c.mo20522a()) {
            return c;
        }
        int size = c.size();
        AbstractC3564el a = c.mo20416a(size == 0 ? 10 : size << 1);
        C3632gz.m20230a(obj, j, a);
        return a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3574ev
    /* renamed from: b */
    final void mo20513b(Object obj, long j) {
        m20518c(obj, j).mo20529b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.measurement.el] */
    @Override // com.google.android.gms.internal.measurement.AbstractC3574ev
    /* renamed from: a */
    final <E> void mo20514a(Object obj, Object obj2, long j) {
        AbstractC3564el<E> c = m20518c(obj, j);
        AbstractC3564el<E> c2 = m20518c(obj2, j);
        int size = c.size();
        int size2 = c2.size();
        c2 = c;
        c2 = c;
        if (size > 0 && size2 > 0) {
            boolean a = c.mo20522a();
            AbstractC3564el<E> elVar = c;
            if (!a) {
                elVar = c.mo20416a(size2 + size);
            }
            elVar.addAll(c2);
            c2 = elVar;
        }
        if (size > 0) {
        }
        C3632gz.m20230a(obj, j, c2);
    }

    /* renamed from: c */
    private static <E> AbstractC3564el<E> m20518c(Object obj, long j) {
        return (AbstractC3564el) C3632gz.m20207f(obj, j);
    }
}
