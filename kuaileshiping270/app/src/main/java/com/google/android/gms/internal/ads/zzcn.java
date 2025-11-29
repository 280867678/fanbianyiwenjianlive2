package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class zzcn {
    public static final zzcn zza;
    @Deprecated
    public static final zzcn zzb;
    public static final zzj<zzcn> zzc = zzcj.zza;
    public final zzftc<Integer> zzA;
    public final int zzl;
    public final int zzm;
    public final boolean zzn;
    public final zzfss<String> zzo;
    public final zzfss<String> zzp;
    public final zzfss<String> zzt;
    public final zzfss<String> zzu;
    public final int zzv;
    public final zzfsw<zzcf, zzcm> zzz;
    public final int zzd = Integer.MAX_VALUE;
    public final int zze = Integer.MAX_VALUE;
    public final int zzf = Integer.MAX_VALUE;
    public final int zzg = Integer.MAX_VALUE;
    public final int zzh = 0;
    public final int zzi = 0;
    public final int zzj = 0;
    public final int zzk = 0;
    public final int zzq = 0;
    public final int zzr = Integer.MAX_VALUE;
    public final int zzs = Integer.MAX_VALUE;
    public final boolean zzw = false;
    public final boolean zzx = false;
    public final boolean zzy = false;

    static {
        zzcn zzcnVar = new zzcn(new zzck());
        zza = zzcnVar;
        zzb = zzcnVar;
    }

    public zzcn(zzck zzckVar) {
        this.zzl = zzck.zzc(zzckVar);
        this.zzm = zzck.zzb(zzckVar);
        this.zzn = zzck.zzl(zzckVar);
        this.zzo = zzck.zzi(zzckVar);
        this.zzp = zzck.zzf(zzckVar);
        this.zzt = zzck.zzg(zzckVar);
        this.zzu = zzck.zzh(zzckVar);
        this.zzv = zzck.zza(zzckVar);
        this.zzz = zzck.zzj(zzckVar);
        this.zzA = zzck.zzk(zzckVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzcn zzcnVar = (zzcn) obj;
            if (this.zzn == zzcnVar.zzn && this.zzl == zzcnVar.zzl && this.zzm == zzcnVar.zzm && this.zzo.equals(zzcnVar.zzo) && this.zzp.equals(zzcnVar.zzp) && this.zzt.equals(zzcnVar.zzt) && this.zzu.equals(zzcnVar.zzu) && this.zzv == zzcnVar.zzv && this.zzz.equals(zzcnVar.zzz) && this.zzA.equals(zzcnVar.zzA)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.zzn ? 1 : 0) - 1048002209) * 31) + this.zzl) * 31) + this.zzm) * 31) + this.zzo.hashCode()) * 31) + this.zzp.hashCode()) * 961) + Integer.MAX_VALUE) * 31) + Integer.MAX_VALUE) * 31) + this.zzt.hashCode()) * 31) + this.zzu.hashCode()) * 31) + this.zzv) * 923521) + this.zzz.hashCode()) * 31) + this.zzA.hashCode();
    }
}
