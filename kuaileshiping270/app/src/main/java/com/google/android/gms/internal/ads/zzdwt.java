package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzdwt {
    @GuardedBy("this")
    public final Map<String, zzdws> zza = new HashMap();

    @Nullable
    public final synchronized zzdws zza(String str) {
        return this.zza.get(str);
    }

    @Nullable
    public final zzdws zzb(List<String> list) {
        for (String str : list) {
            zzdws zza = zza(str);
            if (zza != null) {
                return zza;
            }
        }
        return null;
    }

    public final synchronized void zzc(String str, zzfev zzfevVar) {
        if (!this.zza.containsKey(str)) {
            try {
                this.zza.put(str, new zzdws(str, zzfevVar.zze(), zzfevVar.zzf()));
            } catch (zzfek unused) {
            }
        }
    }

    public final synchronized void zzd(String str, zzbzo zzbzoVar) {
        if (!this.zza.containsKey(str)) {
            try {
                this.zza.put(str, new zzdws(str, zzbzoVar.zzf(), zzbzoVar.zzg()));
            } catch (Throwable unused) {
            }
        }
    }
}
