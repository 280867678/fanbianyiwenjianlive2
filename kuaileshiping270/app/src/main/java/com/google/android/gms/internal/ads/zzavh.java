package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes6.dex */
public class zzavh {
    public final zzavc zza;
    public final int[] zzb;
    public final zzapg[] zzc;
    public int zzd;

    public zzavh(zzavc zzavcVar, int... iArr) {
        if (zzavcVar != null) {
            this.zza = zzavcVar;
            this.zzc = new zzapg[1];
            for (int i = 0; i <= 0; i++) {
                this.zzc[i] = zzavcVar.zzb(iArr[i]);
            }
            Arrays.sort(this.zzc, new zzavg(null));
            this.zzb = new int[1];
            for (int i2 = 0; i2 <= 0; i2++) {
                this.zzb[i2] = zzavcVar.zza(this.zzc[i2]);
            }
            return;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzavh zzavhVar = (zzavh) obj;
            if (this.zza == zzavhVar.zza && Arrays.equals(this.zzb, zzavhVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzd;
        if (i != 0) {
            return i;
        }
        int identityHashCode = (System.identityHashCode(this.zza) * 31) + Arrays.hashCode(this.zzb);
        this.zzd = identityHashCode;
        return identityHashCode;
    }

    public final int zza(int i) {
        return this.zzb[0];
    }

    public final int zzb() {
        int length = this.zzb.length;
        return 1;
    }

    public final zzapg zzc(int i) {
        return this.zzc[i];
    }

    public final zzavc zzd() {
        return this.zza;
    }
}
