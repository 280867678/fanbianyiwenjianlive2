package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public class zzwj implements zzxp {
    public final long zza;
    public final long zzb;
    public final int zzc;
    public final long zzd;
    public final int zze;
    public final long zzf;

    public zzwj(long j, long j2, int i, int i2, boolean z) {
        long zzb;
        this.zza = j;
        this.zzb = j2;
        this.zzc = i2 == -1 ? 1 : i2;
        this.zze = i;
        if (j == -1) {
            this.zzd = -1L;
            zzb = C1080C.TIME_UNSET;
        } else {
            this.zzd = j - j2;
            zzb = zzb(j, j2, i);
        }
        this.zzf = zzb;
    }

    public static long zzb(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / i;
    }

    public final long zza(long j) {
        return zzb(j, this.zzb, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final long zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final zzxn zzg(long j) {
        long j2 = this.zzd;
        int i = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
        if (i != 0) {
            int i2 = this.zze;
            long j3 = this.zzc;
            long j4 = (((i2 * j) / 8000000) / j3) * j3;
            if (i != 0) {
                j4 = Math.min(j4, j2 - j3);
            }
            long max = this.zzb + Math.max(j4, 0L);
            long zza = zza(max);
            zzxq zzxqVar = new zzxq(zza, max);
            if (this.zzd != -1 && zza < j) {
                long j5 = max + this.zzc;
                if (j5 < this.zza) {
                    return new zzxn(zzxqVar, new zzxq(zza(j5), j5));
                }
            }
            return new zzxn(zzxqVar, zzxqVar);
        }
        zzxq zzxqVar2 = new zzxq(0L, this.zzb);
        return new zzxn(zzxqVar2, zzxqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final boolean zzh() {
        return this.zzd != -1;
    }
}
