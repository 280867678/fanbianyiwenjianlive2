package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzavd {
    public static final zzavd zza = new zzavd(new zzavc[0]);
    public final int zzb;
    public final zzavc[] zzc;
    public int zzd;

    public zzavd(zzavc... zzavcVarArr) {
        this.zzc = zzavcVarArr;
        this.zzb = zzavcVarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzavd.class == obj.getClass()) {
            zzavd zzavdVar = (zzavd) obj;
            if (this.zzb == zzavdVar.zzb && Arrays.equals(this.zzc, zzavdVar.zzc)) {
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
        int hashCode = Arrays.hashCode(this.zzc);
        this.zzd = hashCode;
        return hashCode;
    }

    public final int zza(zzavc zzavcVar) {
        for (int i = 0; i < this.zzb; i++) {
            if (this.zzc[i] == zzavcVar) {
                return i;
            }
        }
        return -1;
    }

    public final zzavc zzb(int i) {
        return this.zzc[i];
    }
}
