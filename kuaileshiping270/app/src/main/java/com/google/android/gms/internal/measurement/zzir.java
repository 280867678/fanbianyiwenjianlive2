package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzir {
    public static final int zza(int i, Object obj, Object obj2) {
        zziq zziqVar = (zziq) obj;
        zzip zzipVar = (zzip) obj2;
        if (zziqVar.isEmpty()) {
            return 0;
        }
        Iterator it = zziqVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object zzb(Object obj, Object obj2) {
        zziq zziqVar = (zziq) obj;
        zziq zziqVar2 = (zziq) obj2;
        if (!zziqVar2.isEmpty()) {
            if (!zziqVar.zze()) {
                zziqVar = zziqVar.zzc();
            }
            zziqVar.zzb(zziqVar2);
        }
        return zziqVar;
    }
}
