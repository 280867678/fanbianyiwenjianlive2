package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.RequiresApi;

@RequiresApi(24)
/* loaded from: classes6.dex */
public final class zzcw {
    public final MediaCodec.CryptoInfo zza;
    public final MediaCodec.CryptoInfo.Pattern zzb = new MediaCodec.CryptoInfo.Pattern(0, 0);

    public static /* bridge */ /* synthetic */ void zza(zzcw zzcwVar, int i, int i2) {
        zzcwVar.zzb.set(i, i2);
        zzcwVar.zza.setPattern(zzcwVar.zzb);
    }
}
