package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class w4 extends v4 {
    private w4() {
        super();
    }

    private static <E> l4<E> c(Object obj, long j) {
        return (l4) z6.f(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.v4
    final <L> List<L> a(Object obj, long j) {
        l4 c2 = c(obj, j);
        if (c2.zza()) {
            return c2;
        }
        int size = c2.size();
        l4 zza = c2.zza(size == 0 ? 10 : size << 1);
        z6.a(obj, j, zza);
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.v4
    final void b(Object obj, long j) {
        c(obj, j).Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    @Override // com.google.android.gms.internal.measurement.v4
    final <E> void a(Object obj, Object obj2, long j) {
        l4<E> c2 = c(obj, j);
        l4<E> c3 = c(obj2, j);
        int size = c2.size();
        int size2 = c3.size();
        c3 = c2;
        c3 = c2;
        if (size > 0 && size2 > 0) {
            boolean zza = c2.zza();
            l4<E> l4Var = c2;
            if (!zza) {
                l4Var = c2.zza(size2 + size);
            }
            l4Var.addAll(c3);
            c3 = l4Var;
        }
        if (size > 0) {
        }
        z6.a(obj, j, c3);
    }
}
