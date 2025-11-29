package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbs;
import java.util.Map;

abstract class zzdz extends zzeg {
    public zzdz(String str) {
        super(str);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.tagmanager.zzeg
    public final boolean zza(zzbs zzbs, zzbs zzbs2, Map<String, zzbs> map) {
        zzgj zzc = zzgk.zzc(zzbs);
        zzgj zzc2 = zzgk.zzc(zzbs2);
        if (zzc == zzgk.zzbgq() || zzc2 == zzgk.zzbgq()) {
            return false;
        }
        return zza(zzc, zzc2, map);
    }

    /* access modifiers changed from: protected */
    public abstract boolean zza(zzgj zzgj, zzgj zzgj2, Map<String, zzbs> map);
}
