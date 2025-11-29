package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* loaded from: classes6.dex */
public final class zzss {
    public final String[] zza;
    public final int[] zzb;
    public final zzch[] zzc;
    public final int[] zzd;
    public final int[][][] zze;
    public final zzch zzf;

    @VisibleForTesting
    public zzss(String[] strArr, int[] iArr, zzch[] zzchVarArr, int[] iArr2, int[][][] iArr3, zzch zzchVar) {
        this.zza = strArr;
        this.zzb = iArr;
        this.zzc = zzchVarArr;
        this.zze = iArr3;
        this.zzd = iArr2;
        this.zzf = zzchVar;
    }

    public final int zza(int i) {
        return this.zzb[i];
    }

    public final int zzb(int i, int i2, int i3) {
        return this.zze[i][i2][0] & 7;
    }

    public final zzch zzc(int i) {
        return this.zzc[i];
    }

    public final zzch zzd() {
        return this.zzf;
    }
}
