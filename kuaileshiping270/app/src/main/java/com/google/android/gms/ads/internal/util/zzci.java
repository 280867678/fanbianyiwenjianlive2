package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;

@TargetApi(17)
/* loaded from: classes6.dex */
public final class zzci {
    public static zzci zzb;
    public String zza;

    public static zzci zza() {
        if (zzb == null) {
            zzb = new zzci();
        }
        return zzb;
    }
}
