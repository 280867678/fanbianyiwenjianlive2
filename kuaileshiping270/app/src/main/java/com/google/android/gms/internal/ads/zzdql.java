package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;

/* loaded from: classes6.dex */
public final class zzdql {
    public zzbpj zza;
    public zzbpg zzb;
    public zzbpw zzc;
    public zzbpt zzd;
    public zzbui zze;
    public final SimpleArrayMap<String, zzbpp> zzf = new SimpleArrayMap<>();
    public final SimpleArrayMap<String, zzbpm> zzg = new SimpleArrayMap<>();

    public final zzdql zza(zzbpg zzbpgVar) {
        this.zzb = zzbpgVar;
        return this;
    }

    public final zzdql zzb(zzbpj zzbpjVar) {
        this.zza = zzbpjVar;
        return this;
    }

    public final zzdql zzc(String str, zzbpp zzbppVar, @Nullable zzbpm zzbpmVar) {
        this.zzf.put(str, zzbppVar);
        if (zzbpmVar != null) {
            this.zzg.put(str, zzbpmVar);
        }
        return this;
    }

    public final zzdql zzd(zzbui zzbuiVar) {
        this.zze = zzbuiVar;
        return this;
    }

    public final zzdql zze(zzbpt zzbptVar) {
        this.zzd = zzbptVar;
        return this;
    }

    public final zzdql zzf(zzbpw zzbpwVar) {
        this.zzc = zzbpwVar;
        return this;
    }

    public final zzdqn zzg() {
        return new zzdqn(this);
    }
}
