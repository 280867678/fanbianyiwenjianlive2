package com.google.android.gms.internal.ads;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzod {
    public final zzoh zza;
    public final MediaFormat zzb;
    public final zzab zzc;
    @Nullable
    public final Surface zzd;
    @Nullable
    public final MediaCrypto zze = null;

    public zzod(zzoh zzohVar, MediaFormat mediaFormat, zzab zzabVar, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i, boolean z) {
        this.zza = zzohVar;
        this.zzb = mediaFormat;
        this.zzc = zzabVar;
        this.zzd = surface;
    }

    public static zzod zza(zzoh zzohVar, MediaFormat mediaFormat, zzab zzabVar, @Nullable MediaCrypto mediaCrypto) {
        return new zzod(zzohVar, mediaFormat, zzabVar, null, null, 0, false);
    }

    public static zzod zzb(zzoh zzohVar, MediaFormat mediaFormat, zzab zzabVar, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
        return new zzod(zzohVar, mediaFormat, zzabVar, surface, null, 0, false);
    }
}
