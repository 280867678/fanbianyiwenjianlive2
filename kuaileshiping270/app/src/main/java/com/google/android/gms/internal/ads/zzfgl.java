package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;

/* loaded from: classes6.dex */
public final class zzfgl {
    public final long zza;
    public long zzc;
    public final zzfgk zzb = new zzfgk();
    public int zzd = 0;
    public int zze = 0;
    public int zzf = 0;

    public zzfgl() {
        long currentTimeMillis = zzt.zzA().currentTimeMillis();
        this.zza = currentTimeMillis;
        this.zzc = currentTimeMillis;
    }

    public final int zza() {
        return this.zzd;
    }

    public final long zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final zzfgk zzd() {
        zzfgk zza = this.zzb.clone();
        zzfgk zzfgkVar = this.zzb;
        zzfgkVar.zza = false;
        zzfgkVar.zzb = 0;
        return zza;
    }

    public final String zze() {
        return "Created: " + this.zza + " Last accessed: " + this.zzc + " Accesses: " + this.zzd + "\nEntries retrieved: Valid: " + this.zze + " Stale: " + this.zzf;
    }

    public final void zzf() {
        this.zzc = zzt.zzA().currentTimeMillis();
        this.zzd++;
    }

    public final void zzg() {
        this.zzf++;
        this.zzb.zzb++;
    }

    public final void zzh() {
        this.zze++;
        this.zzb.zza = true;
    }
}
