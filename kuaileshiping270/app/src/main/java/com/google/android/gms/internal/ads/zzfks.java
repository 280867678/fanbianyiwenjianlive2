package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzfks {
    public final zzflz zza;
    public final String zzb;
    public final zzfkg zzc;
    public final String zzd = "Ad overlay";

    public zzfks(View view, zzfkg zzfkgVar, @Nullable String str) {
        this.zza = new zzflz(view);
        this.zzb = view.getClass().getCanonicalName();
        this.zzc = zzfkgVar;
    }

    public final zzfkg zza() {
        return this.zzc;
    }

    public final zzflz zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zzb;
    }
}
