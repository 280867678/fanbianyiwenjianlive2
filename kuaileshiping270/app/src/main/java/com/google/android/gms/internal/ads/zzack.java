package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzack {
    public final int zza;
    public final int zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final zzab zzf;
    public final int zzg;
    @Nullable
    public final long[] zzh;
    @Nullable
    public final long[] zzi;
    public final int zzj;
    @Nullable
    public final zzacl[] zzk;

    public zzack(int i, int i2, long j, long j2, long j3, zzab zzabVar, int i3, @Nullable zzacl[] zzaclVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = j3;
        this.zzf = zzabVar;
        this.zzg = i3;
        this.zzk = zzaclVarArr;
        this.zzj = i4;
        this.zzh = jArr;
        this.zzi = jArr2;
    }

    @Nullable
    public final zzacl zza(int i) {
        zzacl[] zzaclVarArr = this.zzk;
        if (zzaclVarArr == null) {
            return null;
        }
        return zzaclVarArr[i];
    }
}
