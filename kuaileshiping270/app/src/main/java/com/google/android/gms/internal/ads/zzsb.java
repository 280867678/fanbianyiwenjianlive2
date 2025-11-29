package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes6.dex */
public class zzsb {
    public final zzcf zza;
    public final int zzb;
    public final int[] zzc;
    public final zzab[] zzd;
    public int zze;

    public zzsb(zzcf zzcfVar, int[] iArr, int i) {
        int length = iArr.length;
        zzdy.zzf(length > 0);
        if (zzcfVar != null) {
            this.zza = zzcfVar;
            this.zzb = length;
            this.zzd = new zzab[length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                this.zzd[i2] = zzcfVar.zzb(iArr[i2]);
            }
            Arrays.sort(this.zzd, zzsa.zza);
            this.zzc = new int[this.zzb];
            for (int i3 = 0; i3 < this.zzb; i3++) {
                this.zzc[i3] = zzcfVar.zza(this.zzd[i3]);
            }
            return;
        }
        throw null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzsb zzsbVar = (zzsb) obj;
            if (this.zza == zzsbVar.zza && Arrays.equals(this.zzc, zzsbVar.zzc)) {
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
        int identityHashCode = (System.identityHashCode(this.zza) * 31) + Arrays.hashCode(this.zzc);
        this.zze = identityHashCode;
        return identityHashCode;
    }

    public final int zzb(int i) {
        return this.zzc[0];
    }

    public final int zzc() {
        return this.zzc.length;
    }

    public final zzab zzd(int i) {
        return this.zzd[i];
    }

    public final zzcf zze() {
        return this.zza;
    }
}
