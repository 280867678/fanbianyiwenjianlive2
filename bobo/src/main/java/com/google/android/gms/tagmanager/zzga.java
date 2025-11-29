package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbs;
import java.util.Map;

abstract class zzga extends zzeg {
    public zzga(String str) {
        super(str);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.tagmanager.zzeg
    public final boolean zza(zzbs zzbs, zzbs zzbs2, Map<String, zzbs> map) {
        String zzb = zzgk.zzb(zzbs);
        String zzb2 = zzgk.zzb(zzbs2);
        if (zzb == zzgk.zzbgr() || zzb2 == zzgk.zzbgr()) {
            return false;
        }
        return zza(zzb, zzb2, map);
    }

    /* access modifiers changed from: protected */
    public abstract boolean zza(String str, String str2, Map<String, zzbs> map);
}
