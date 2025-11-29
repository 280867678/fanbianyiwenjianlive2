package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzch {
    public static final zzch zza = new zzch(new zzcf[0]);
    public static final zzj<zzch> zzb = zzcg.zza;
    public final int zzc;
    public final zzcf[] zzd;
    public int zze;

    public zzch(zzcf... zzcfVarArr) {
        this.zzd = zzcfVarArr;
        this.zzc = zzcfVarArr.length;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzch.class == obj.getClass()) {
            zzch zzchVar = (zzch) obj;
            if (this.zzc == zzchVar.zzc && Arrays.equals(this.zzd, zzchVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zze;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.zzd);
        this.zze = hashCode;
        return hashCode;
    }

    public final int zza(zzcf zzcfVar) {
        for (int i = 0; i < this.zzc; i++) {
            if (this.zzd[i] == zzcfVar) {
                return i;
            }
        }
        return -1;
    }

    public final zzcf zzb(int i) {
        return this.zzd[i];
    }
}
