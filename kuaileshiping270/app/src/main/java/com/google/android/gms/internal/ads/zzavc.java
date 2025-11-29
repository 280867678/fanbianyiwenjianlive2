package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzavc {
    public final int zza = 1;
    public final zzapg[] zzb;
    public int zzc;

    public zzavc(zzapg... zzapgVarArr) {
        this.zzb = zzapgVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzavc.class == obj.getClass() && Arrays.equals(this.zzb, ((zzavc) obj).zzb);
    }

    public final int hashCode() {
        int i = this.zzc;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.zzb) + 527;
        this.zzc = hashCode;
        return hashCode;
    }

    public final int zza(zzapg zzapgVar) {
        for (int i = 0; i <= 0; i++) {
            if (zzapgVar == this.zzb[i]) {
                return i;
            }
        }
        return -1;
    }

    public final zzapg zzb(int i) {
        return this.zzb[i];
    }
}
