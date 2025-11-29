package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjc implements zziz {
    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: a */
    public final Map<?, ?> mo23480a(Object obj) {
        return (zzja) obj;
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: b */
    public final Object mo23478b(Object obj) {
        ((zzja) obj).m23487d();
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: c */
    public final boolean mo23477c(Object obj) {
        return !((zzja) obj).m23486e();
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: d */
    public final Map<?, ?> mo23476d(Object obj) {
        return (zzja) obj;
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: e */
    public final zzix<?, ?> mo23475e(Object obj) {
        zziy zziyVar = (zziy) obj;
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: f */
    public final Object mo23474f(Object obj) {
        return zzja.m23489b().m23488c();
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: a */
    public final Object mo23479a(Object obj, Object obj2) {
        zzja zzjaVar = (zzja) obj;
        zzja zzjaVar2 = (zzja) obj2;
        if (!zzjaVar2.isEmpty()) {
            if (!zzjaVar.m23486e()) {
                zzjaVar = zzjaVar.m23488c();
            }
            zzjaVar.m23491a(zzjaVar2);
        }
        return zzjaVar;
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    /* renamed from: a */
    public final int mo23481a(int i, Object obj, Object obj2) {
        zzja zzjaVar = (zzja) obj;
        zziy zziyVar = (zziy) obj2;
        if (zzjaVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzjaVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
