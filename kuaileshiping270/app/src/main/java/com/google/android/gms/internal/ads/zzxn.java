package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzxn {
    public final zzxq zza;
    public final zzxq zzb;

    public zzxn(zzxq zzxqVar, zzxq zzxqVar2) {
        this.zza = zzxqVar;
        this.zzb = zzxqVar2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzxn.class == obj.getClass()) {
            zzxn zzxnVar = (zzxn) obj;
            if (this.zza.equals(zzxnVar.zza) && this.zzb.equals(zzxnVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String zzxqVar = this.zza.toString();
        String concat = this.zza.equals(this.zzb) ? "" : ", ".concat(this.zzb.toString());
        StringBuilder sb = new StringBuilder(zzxqVar.length() + 2 + concat.length());
        sb.append("[");
        sb.append(zzxqVar);
        sb.append(concat);
        sb.append("]");
        return sb.toString();
    }
}
