package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class h5 implements f5 {
    @Override // com.google.android.gms.internal.measurement.f5
    public final Map<?, ?> a(Object obj) {
        return (zzgi) obj;
    }

    @Override // com.google.android.gms.internal.measurement.f5
    public final Object b(Object obj) {
        ((zzgi) obj).zzc();
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.f5
    public final boolean c(Object obj) {
        return !((zzgi) obj).zzd();
    }

    @Override // com.google.android.gms.internal.measurement.f5
    public final Map<?, ?> d(Object obj) {
        return (zzgi) obj;
    }

    @Override // com.google.android.gms.internal.measurement.f5
    public final d5<?, ?> e(Object obj) {
        e5 e5Var = (e5) obj;
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.f5
    public final Object f(Object obj) {
        return zzgi.zza().zzb();
    }

    @Override // com.google.android.gms.internal.measurement.f5
    public final Object a(Object obj, Object obj2) {
        zzgi zzgiVar = (zzgi) obj;
        zzgi zzgiVar2 = (zzgi) obj2;
        if (!zzgiVar2.isEmpty()) {
            if (!zzgiVar.zzd()) {
                zzgiVar = zzgiVar.zzb();
            }
            zzgiVar.zza(zzgiVar2);
        }
        return zzgiVar;
    }

    @Override // com.google.android.gms.internal.measurement.f5
    public final int a(int i, Object obj, Object obj2) {
        zzgi zzgiVar = (zzgi) obj;
        e5 e5Var = (e5) obj2;
        if (zzgiVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzgiVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
