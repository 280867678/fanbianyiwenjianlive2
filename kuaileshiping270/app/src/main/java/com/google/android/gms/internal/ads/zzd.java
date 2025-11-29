package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzd {
    public final long zzc = 0;
    public final zzc[] zze;
    public static final zzd zza = new zzd(null, new zzc[0], 0, C1080C.TIME_UNSET, 0);
    public static final zzc zzd = new zzc(0).zzb(0);
    public static final zzj<zzd> zzb = zza.zza;

    public zzd(@Nullable Object obj, zzc[] zzcVarArr, long j, long j2, int i) {
        this.zze = zzcVarArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzd.class == obj.getClass()) {
            zzd zzdVar = (zzd) obj;
            if (zzfn.zzP(null, null) && Arrays.equals(this.zze, zzdVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) C1080C.TIME_UNSET) * 961) + Arrays.hashCode(this.zze);
    }

    public final String toString() {
        return "AdPlaybackState(adsId=" + ((Object) null) + ", adResumePositionUs=0, adGroups=[])";
    }

    public final zzc zza(@IntRange(from = 0) int i) {
        return i < 0 ? zzd : this.zze[i];
    }
}
