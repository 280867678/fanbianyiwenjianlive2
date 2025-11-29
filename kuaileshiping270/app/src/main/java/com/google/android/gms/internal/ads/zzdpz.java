package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzdpz {
    @Nullable
    public zzbof zza;

    public zzdpz(zzdpo zzdpoVar) {
        this.zza = zzdpoVar;
    }

    @Nullable
    public final synchronized zzbof zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbof zzbofVar) {
        this.zza = zzbofVar;
    }
}
