package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzcf {
    public static final zzj<zzcf> zza = zzce.zza;
    public final int zzb = 1;
    public final zzab[] zzc;
    public int zzd;

    public zzcf(zzab... zzabVarArr) {
        this.zzc = zzabVarArr;
        zzc(zzabVarArr[0].zzd);
        int i = this.zzc[0].zzf;
    }

    public static String zzc(@Nullable String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzcf.class == obj.getClass() && Arrays.equals(this.zzc, ((zzcf) obj).zzc);
    }

    public final int hashCode() {
        int i = this.zzd;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.zzc) + 527;
        this.zzd = hashCode;
        return hashCode;
    }

    public final int zza(zzab zzabVar) {
        for (int i = 0; i <= 0; i++) {
            if (zzabVar == this.zzc[i]) {
                return i;
            }
        }
        return -1;
    }

    public final zzab zzb(int i) {
        return this.zzc[i];
    }
}
