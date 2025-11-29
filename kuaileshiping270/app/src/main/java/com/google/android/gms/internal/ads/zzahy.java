package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* loaded from: classes6.dex */
public final class zzahy implements zzahn {
    public final /* synthetic */ Context zza;
    public File zzb = null;

    public zzahy(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final File zza() {
        if (this.zzb == null) {
            this.zzb = new File(this.zza.getCacheDir(), "volley");
        }
        return this.zzb;
    }
}
