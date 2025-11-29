package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzjb {
    @Nullable
    public final PowerManager zza;

    public zzjb(Context context) {
        this.zza = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
