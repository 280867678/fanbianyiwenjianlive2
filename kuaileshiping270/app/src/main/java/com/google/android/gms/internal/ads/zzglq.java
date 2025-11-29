package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzglq {
    public static final int zza(int i, Object obj, Object obj2) {
        zzglp zzglpVar = (zzglp) obj;
        zzglo zzgloVar = (zzglo) obj2;
        if (zzglpVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzglpVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean zzb(Object obj) {
        return !((zzglp) obj).zze();
    }

    public static final Object zzc(Object obj, Object obj2) {
        zzglp zzglpVar = (zzglp) obj;
        zzglp zzglpVar2 = (zzglp) obj2;
        if (!zzglpVar2.isEmpty()) {
            if (!zzglpVar.zze()) {
                zzglpVar = zzglpVar.zzb();
            }
            zzglpVar.zzd(zzglpVar2);
        }
        return zzglpVar;
    }
}
