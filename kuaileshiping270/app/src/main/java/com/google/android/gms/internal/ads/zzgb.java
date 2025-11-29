package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzgb {
    public final long zza;
    public final long zzb;
    public long zzc = C1080C.TIME_UNSET;
    public long zzd = C1080C.TIME_UNSET;
    public long zzf = C1080C.TIME_UNSET;
    public long zzg = C1080C.TIME_UNSET;
    public float zzj = 0.97f;
    public float zzi = 1.03f;
    public float zzk = 1.0f;
    public long zzl = C1080C.TIME_UNSET;
    public long zze = C1080C.TIME_UNSET;
    public long zzh = C1080C.TIME_UNSET;
    public long zzm = C1080C.TIME_UNSET;
    public long zzn = C1080C.TIME_UNSET;

    public /* synthetic */ zzgb(float f, float f2, long j, float f3, long j2, long j3, float f4, zzga zzgaVar) {
        this.zza = j2;
        this.zzb = j3;
    }

    public static long zzf(long j, long j2, float f) {
        return (((float) j) * 0.999f) + (((float) j2) * 9.999871E-4f);
    }

    private final void zzg() {
        long j = this.zzc;
        if (j != C1080C.TIME_UNSET) {
            long j2 = this.zzd;
            if (j2 != C1080C.TIME_UNSET) {
                j = j2;
            }
            long j3 = this.zzf;
            if (j3 != C1080C.TIME_UNSET && j < j3) {
                j = j3;
            }
            long j4 = this.zzg;
            if (j4 != C1080C.TIME_UNSET && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.zze != j) {
            this.zze = j;
            this.zzh = j;
            this.zzm = C1080C.TIME_UNSET;
            this.zzn = C1080C.TIME_UNSET;
            this.zzl = C1080C.TIME_UNSET;
        }
    }

    public final float zza(long j, long j2) {
        long j3;
        if (this.zzc == C1080C.TIME_UNSET) {
            return 1.0f;
        }
        long j4 = j - j2;
        long j5 = this.zzm;
        if (j5 == C1080C.TIME_UNSET) {
            this.zzm = j4;
            this.zzn = 0L;
        } else {
            long max = Math.max(j4, zzf(j5, j4, 0.999f));
            this.zzm = max;
            this.zzn = zzf(this.zzn, Math.abs(j4 - max), 0.999f);
        }
        if (this.zzl != C1080C.TIME_UNSET && SystemClock.elapsedRealtime() - this.zzl < 1000) {
            return this.zzk;
        }
        this.zzl = SystemClock.elapsedRealtime();
        long j6 = this.zzm + (this.zzn * 3);
        if (this.zzh > j6) {
            float zzc = (float) zzk.zzc(1000L);
            long[] jArr = {j6, this.zze, this.zzh - (((this.zzk - 1.0f) * zzc) + ((this.zzi - 1.0f) * zzc))};
            j3 = jArr[0];
            for (int i = 1; i < 3; i++) {
                long j7 = jArr[i];
                if (j7 > j3) {
                    j3 = j7;
                }
            }
            this.zzh = j3;
        } else {
            j3 = zzfn.zzo(j - (Math.max(0.0f, this.zzk - 1.0f) / 1.0E-7f), this.zzh, j6);
            this.zzh = j3;
            long j8 = this.zzg;
            if (j8 != C1080C.TIME_UNSET && j3 > j8) {
                this.zzh = j8;
                j3 = j8;
            }
        }
        long j9 = j - j3;
        if (Math.abs(j9) < this.zza) {
            this.zzk = 1.0f;
            return 1.0f;
        }
        float zza = zzfn.zza((((float) j9) * 1.0E-7f) + 1.0f, this.zzj, this.zzi);
        this.zzk = zza;
        return zza;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final void zzc() {
        long j = this.zzh;
        if (j != C1080C.TIME_UNSET) {
            long j2 = j + this.zzb;
            this.zzh = j2;
            long j3 = this.zzg;
            if (j3 != C1080C.TIME_UNSET && j2 > j3) {
                this.zzh = j3;
            }
            this.zzl = C1080C.TIME_UNSET;
        }
    }

    public final void zzd(zzas zzasVar) {
        long j = zzasVar.zzc;
        this.zzc = zzk.zzc(C1080C.TIME_UNSET);
        long j2 = zzasVar.zzd;
        this.zzf = zzk.zzc(C1080C.TIME_UNSET);
        long j3 = zzasVar.zze;
        this.zzg = zzk.zzc(C1080C.TIME_UNSET);
        float f = zzasVar.zzf;
        this.zzj = 0.97f;
        float f2 = zzasVar.zzg;
        this.zzi = 1.03f;
        zzg();
    }

    public final void zze(long j) {
        this.zzd = j;
        zzg();
    }
}
