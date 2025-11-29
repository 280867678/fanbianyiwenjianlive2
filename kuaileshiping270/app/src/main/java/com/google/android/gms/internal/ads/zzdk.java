package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzdk {
    @Nullable
    public Uri zza;
    public final int zzb = 1;
    public Map<String, String> zzc = Collections.emptyMap();
    public long zzd;
    public int zze;

    public final zzdk zza(int i) {
        this.zze = 6;
        return this;
    }

    public final zzdk zzb(Map<String, String> map) {
        this.zzc = map;
        return this;
    }

    public final zzdk zzc(long j) {
        this.zzd = j;
        return this;
    }

    public final zzdk zzd(Uri uri) {
        this.zza = uri;
        return this;
    }

    public final zzdm zze() {
        Uri uri = this.zza;
        if (uri != null) {
            return new zzdm(uri, this.zzc, this.zzd, this.zze);
        }
        throw new IllegalStateException("The uri must be set.");
    }
}
