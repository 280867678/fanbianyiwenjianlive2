package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fh */
/* loaded from: classes.dex */
final class C3224fh implements AbstractC3222ff {
    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: a */
    public final Map<?, ?> mo17912a(Object obj) {
        return (zzgi) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: f */
    public final C3220fd<?, ?> mo17906f(Object obj) {
        C3221fe feVar = (C3221fe) obj;
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: b */
    public final Map<?, ?> mo17910b(Object obj) {
        return (zzgi) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: c */
    public final boolean mo17909c(Object obj) {
        return !((zzgi) obj).zzd();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: d */
    public final Object mo17908d(Object obj) {
        ((zzgi) obj).zzc();
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: e */
    public final Object mo17907e(Object obj) {
        return zzgi.zza().zzb();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: a */
    public final Object mo17911a(Object obj, Object obj2) {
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

    @Override // com.google.android.gms.internal.measurement.AbstractC3222ff
    /* renamed from: a */
    public final int mo17913a(int i, Object obj, Object obj2) {
        zzgi zzgiVar = (zzgi) obj;
        C3221fe feVar = (C3221fe) obj2;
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
