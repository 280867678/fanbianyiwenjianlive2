package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.MediaPeriodHolder;

/* loaded from: classes6.dex */
public final class zzhu {
    public final zzpy zza;
    public final Object zzb;
    public boolean zzd;
    public boolean zze;
    public zzhv zzf;
    public boolean zzg;
    public final zzim[] zzi;
    public final zzsv zzj;
    public final zzie zzk;
    @Nullable
    public zzhu zzl;
    public zzsw zzn;
    public long zzo;
    public zzch zzm = zzch.zza;
    public final zzrn[] zzc = new zzrn[2];
    public final boolean[] zzh = new boolean[2];

    public zzhu(zzim[] zzimVarArr, long j, zzsv zzsvVar, zztk zztkVar, zzie zzieVar, zzhv zzhvVar, zzsw zzswVar, byte[] bArr) {
        this.zzi = zzimVarArr;
        this.zzo = j;
        this.zzj = zzsvVar;
        this.zzk = zzieVar;
        zzpz zzpzVar = zzhvVar.zza;
        this.zzb = zzpzVar.zza;
        this.zzf = zzhvVar;
        this.zzn = zzswVar;
        long j2 = zzhvVar.zzb;
        long j3 = zzhvVar.zzd;
        zzpy zzo = zzieVar.zzo(zzpzVar, zztkVar, j2);
        this.zza = j3 != C1080C.TIME_UNSET ? new zzpg(zzo, true, 0L, j3) : zzo;
    }

    private final void zzs() {
        if (zzu()) {
            int i = 0;
            while (true) {
                zzsw zzswVar = this.zzn;
                if (i < zzswVar.zza) {
                    zzswVar.zzb(i);
                    zzsb zzsbVar = this.zzn.zze[i];
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    private final void zzt() {
        if (zzu()) {
            int i = 0;
            while (true) {
                zzsw zzswVar = this.zzn;
                if (i < zzswVar.zza) {
                    zzswVar.zzb(i);
                    zzsb zzsbVar = this.zzn.zze[i];
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    private final boolean zzu() {
        return this.zzl == null;
    }

    public final long zza(zzsw zzswVar, long j, boolean z) {
        return zzb(zzswVar, j, false, new boolean[2]);
    }

    public final long zzb(zzsw zzswVar, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= zzswVar.zza) {
                break;
            }
            boolean[] zArr2 = this.zzh;
            if (z || !zzswVar.zza(this.zzn, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            zzim[] zzimVarArr = this.zzi;
            if (i2 >= 2) {
                break;
            }
            zzimVarArr[i2].zzb();
            i2++;
        }
        zzs();
        this.zzn = zzswVar;
        zzt();
        long zzq = this.zza.zzq(zzswVar.zze, this.zzh, this.zzc, zArr, j);
        int i3 = 0;
        while (true) {
            zzim[] zzimVarArr2 = this.zzi;
            if (i3 >= 2) {
                break;
            }
            zzimVarArr2[i3].zzb();
            i3++;
        }
        this.zze = false;
        int i4 = 0;
        while (true) {
            zzrn[] zzrnVarArr = this.zzc;
            if (i4 >= 2) {
                return zzq;
            }
            if (zzrnVarArr[i4] != null) {
                zzdy.zzf(zzswVar.zzb(i4));
                this.zzi[i4].zzb();
                this.zze = true;
            } else {
                zzdy.zzf(zzswVar.zze[i4] == null);
            }
            i4++;
        }
    }

    public final long zzc() {
        if (!this.zzd) {
            return this.zzf.zzb;
        }
        long zzb = this.zze ? this.zza.zzb() : Long.MIN_VALUE;
        return zzb == Long.MIN_VALUE ? this.zzf.zze : zzb;
    }

    public final long zzd() {
        if (!this.zzd) {
            return 0L;
        }
        return this.zza.zzc();
    }

    public final long zze() {
        return this.zzo;
    }

    public final long zzf() {
        return this.zzf.zzb + this.zzo;
    }

    public final zzch zzg() {
        return this.zzm;
    }

    @Nullable
    public final zzhu zzh() {
        return this.zzl;
    }

    public final zzsw zzi() {
        return this.zzn;
    }

    public final zzsw zzj(float f, zzcd zzcdVar) throws zzgg {
        zzsb[] zzsbVarArr;
        zzsw zzi = this.zzj.zzi(this.zzi, this.zzm, this.zzf.zza, zzcdVar);
        for (zzsb zzsbVar : zzi.zze) {
        }
        return zzi;
    }

    public final void zzk(long j) {
        zzdy.zzf(zzu());
        this.zza.zzn(j - this.zzo);
    }

    public final void zzl(float f, zzcd zzcdVar) throws zzgg {
        this.zzd = true;
        this.zzm = this.zza.zzf();
        zzsw zzj = zzj(f, zzcdVar);
        zzhv zzhvVar = this.zzf;
        long j = zzhvVar.zzb;
        long j2 = zzhvVar.zze;
        if (j2 != C1080C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        long zza = zza(zzj, j, false);
        long j3 = this.zzo;
        zzhv zzhvVar2 = this.zzf;
        this.zzo = j3 + (zzhvVar2.zzb - zza);
        this.zzf = zzhvVar2.zzb(zza);
    }

    public final void zzm(long j) {
        zzdy.zzf(zzu());
        if (this.zzd) {
            this.zza.zzl(j - this.zzo);
        }
    }

    public final void zzn() {
        zzs();
        zzie zzieVar = this.zzk;
        zzpy zzpyVar = this.zza;
        try {
            if (zzpyVar instanceof zzpg) {
                zzieVar.zzh(((zzpg) zzpyVar).zza);
            } else {
                zzieVar.zzh(zzpyVar);
            }
        } catch (RuntimeException e) {
            zzep.zza(MediaPeriodHolder.TAG, "Period release failed.", e);
        }
    }

    public final void zzo(@Nullable zzhu zzhuVar) {
        if (zzhuVar != this.zzl) {
            zzs();
            this.zzl = zzhuVar;
            zzt();
        }
    }

    public final void zzp(long j) {
        this.zzo = 0L;
    }

    public final void zzq() {
        zzpy zzpyVar = this.zza;
        if (zzpyVar instanceof zzpg) {
            long j = this.zzf.zzd;
            if (j == C1080C.TIME_UNSET) {
                j = Long.MIN_VALUE;
            }
            ((zzpg) zzpyVar).zzm(0L, j);
        }
    }

    public final boolean zzr() {
        return this.zzd && (!this.zze || this.zza.zzb() == Long.MIN_VALUE);
    }
}
