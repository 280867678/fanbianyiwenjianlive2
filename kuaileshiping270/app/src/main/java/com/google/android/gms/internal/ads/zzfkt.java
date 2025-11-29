package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

/* loaded from: classes6.dex */
public final class zzfkt {
    @SuppressLint({"StaticFieldLeak"})
    public static final zzfkt zza = new zzfkt();
    public Context zzb;

    public static zzfkt zzb() {
        return zza;
    }

    public final Context zza() {
        return this.zzb;
    }

    public final void zzc(Context context) {
        this.zzb = context != null ? context.getApplicationContext() : null;
    }
}
