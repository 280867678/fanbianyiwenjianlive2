package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fh */
/* loaded from: classes.dex */
final class C3587fh implements AbstractC3585ff {
    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: a */
    public final Map<?, ?> mo20497a(Object obj) {
        return (zzgi) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: f */
    public final C3583fd<?, ?> mo20491f(Object obj) {
        C3584fe feVar = (C3584fe) obj;
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: b */
    public final Map<?, ?> mo20495b(Object obj) {
        return (zzgi) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: c */
    public final boolean mo20494c(Object obj) {
        return !((zzgi) obj).zzd();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: d */
    public final Object mo20493d(Object obj) {
        ((zzgi) obj).zzc();
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: e */
    public final Object mo20492e(Object obj) {
        return zzgi.zza().zzb();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: a */
    public final Object mo20496a(Object obj, Object obj2) {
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

    @Override // com.google.android.gms.internal.measurement.AbstractC3585ff
    /* renamed from: a */
    public final int mo20498a(int i, Object obj, Object obj2) {
        zzgi zzgiVar = (zzgi) obj;
        C3584fe feVar = (C3584fe) obj2;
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
