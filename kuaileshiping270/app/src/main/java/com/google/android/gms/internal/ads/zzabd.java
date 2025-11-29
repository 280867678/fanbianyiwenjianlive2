package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzabd implements zzabi {
    public final long[] zza;
    public final long[] zzb;
    public final long zzc;

    public zzabd(long[] jArr, long[] jArr2, long j) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j == C1080C.TIME_UNSET ? zzk.zzc(jArr2[jArr2.length - 1]) : j;
    }

    public static zzabd zza(long j, zzzy zzzyVar, long j2) {
        int length = zzzyVar.zzd.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += zzzyVar.zzb + zzzyVar.zzd[i3];
            j3 += zzzyVar.zzc + zzzyVar.zze[i3];
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new zzabd(jArr, jArr2, j2);
    }

    public static Pair<Long, Long> zzd(long j, long[] jArr, long[] jArr2) {
        int zzd = zzfn.zzd(jArr, j, true, true);
        long j2 = jArr[zzd];
        long j3 = jArr2[zzd];
        int i = zzd + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // com.google.android.gms.internal.ads.zzabi
    public final long zzb() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzabi
    public final long zzc(long j) {
        return zzk.zzc(((Long) zzd(j, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final long zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final zzxn zzg(long j) {
        Pair<Long, Long> zzd = zzd(zzk.zzd(zzfn.zzo(j, 0L, this.zzc)), this.zzb, this.zza);
        zzxq zzxqVar = new zzxq(zzk.zzc(((Long) zzd.first).longValue()), ((Long) zzd.second).longValue());
        return new zzxn(zzxqVar, zzxqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final boolean zzh() {
        return true;
    }
}
