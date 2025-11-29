package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzir extends zziq {
    public zzir() {
        super();
    }

    /* renamed from: c */
    public static <E> zzid<E> m23507c(Object obj, long j) {
        return (zzid) zzkt.m23193f(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    /* renamed from: a */
    public final <L> List<L> mo23506a(Object obj, long j) {
        zzid c = m23507c(obj, j);
        if (c.mo23527b()) {
            return c;
        }
        int size = c.size();
        zzid a = c.mo23404a(size == 0 ? 10 : size << 1);
        zzkt.m23216a(obj, j, a);
        return a;
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    /* renamed from: b */
    public final void mo23503b(Object obj, long j) {
        m23507c(obj, j).mo23526c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    @Override // com.google.android.gms.internal.measurement.zziq
    /* renamed from: a */
    public final <E> void mo23504a(Object obj, Object obj2, long j) {
        zzid<E> c = m23507c(obj, j);
        zzid<E> c2 = m23507c(obj2, j);
        int size = c.size();
        int size2 = c2.size();
        zzid<E> zzidVar = c;
        zzidVar = c;
        if (size > 0 && size2 > 0) {
            boolean b = c.mo23527b();
            zzid<E> zzidVar2 = c;
            if (!b) {
                zzidVar2 = c.mo23404a(size2 + size);
            }
            zzidVar2.addAll(c2);
            zzidVar = zzidVar2;
        }
        if (size > 0) {
            c2 = zzidVar;
        }
        zzkt.m23216a(obj, j, c2);
    }
}
