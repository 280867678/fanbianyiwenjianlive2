package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public abstract class zzi implements zzbw {
    public final zzcc zza = new zzcc();

    public final boolean zza() {
        zzcd zzm = zzm();
        if (!zzm.zzo()) {
            int zzg = zzg();
            zzi();
            zzo();
            if (zzm.zzj(zzg, 0, false) != -1) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzb() {
        zzcd zzm = zzm();
        if (!zzm.zzo()) {
            int zzg = zzg();
            zzi();
            zzo();
            if (zzm.zzk(zzg, 0, false) != -1) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzc() {
        zzcd zzm = zzm();
        return !zzm.zzo() && zzm.zze(zzg(), this.zza, 0L).zzb();
    }

    public final boolean zzd() {
        zzcd zzm = zzm();
        return !zzm.zzo() && zzm.zze(zzg(), this.zza, 0L).zzh;
    }
}
