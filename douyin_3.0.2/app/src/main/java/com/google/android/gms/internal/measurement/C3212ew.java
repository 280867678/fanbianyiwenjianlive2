package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ew */
/* loaded from: classes.dex */
final class C3212ew extends AbstractC3211ev {
    private C3212ew() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3211ev
    /* renamed from: a */
    final <L> List<L> mo17931a(Object obj, long j) {
        AbstractC3201el c = m17933c(obj, j);
        if (c.mo17937a()) {
            return c;
        }
        int size = c.size();
        AbstractC3201el a = c.mo17831a(size == 0 ? 10 : size << 1);
        C3269gz.m17645a(obj, j, a);
        return a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3211ev
    /* renamed from: b */
    final void mo17928b(Object obj, long j) {
        m17933c(obj, j).mo17944b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.measurement.el] */
    @Override // com.google.android.gms.internal.measurement.AbstractC3211ev
    /* renamed from: a */
    final <E> void mo17929a(Object obj, Object obj2, long j) {
        AbstractC3201el<E> c = m17933c(obj, j);
        AbstractC3201el<E> c2 = m17933c(obj2, j);
        int size = c.size();
        int size2 = c2.size();
        c2 = c;
        c2 = c;
        if (size > 0 && size2 > 0) {
            boolean a = c.mo17937a();
            AbstractC3201el<E> elVar = c;
            if (!a) {
                elVar = c.mo17831a(size2 + size);
            }
            elVar.addAll(c2);
            c2 = elVar;
        }
        if (size > 0) {
        }
        C3269gz.m17645a(obj, j, c2);
    }

    /* renamed from: c */
    private static <E> AbstractC3201el<E> m17933c(Object obj, long j) {
        return (AbstractC3201el) C3269gz.m17622f(obj, j);
    }
}
