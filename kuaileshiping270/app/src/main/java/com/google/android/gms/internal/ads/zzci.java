package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzci {
    public int zza;
    public final zzsb[] zzb;

    public zzci(zzsb[] zzsbVarArr, byte... bArr) {
        this.zzb = zzsbVarArr;
        int length = zzsbVarArr.length;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzci.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.zzb, ((zzci) obj).zzb);
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.zzb) + 527;
        this.zza = hashCode;
        return hashCode;
    }
}
