package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;

@Deprecated
/* loaded from: classes6.dex */
public final class zzblq {
    public static boolean zza(@Nullable zzbly zzblyVar, @Nullable zzblv zzblvVar, String... strArr) {
        if (zzblvVar == null) {
            return false;
        }
        zzblyVar.zze(zzblvVar, zzt.zzA().elapsedRealtime(), strArr);
        return true;
    }
}
