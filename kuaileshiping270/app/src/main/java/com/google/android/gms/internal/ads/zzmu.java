package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.MediaCodecAudioRenderer;

/* loaded from: classes6.dex */
public final class zzmu implements zzlw {
    public final /* synthetic */ zzmv zza;

    public /* synthetic */ zzmu(zzmv zzmvVar, zzmt zzmtVar) {
        this.zza = zzmvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlw
    public final void zza(Exception exc) {
        zzep.zza(MediaCodecAudioRenderer.TAG, "Audio sink error", exc);
        zzmv.zzT(this.zza).zzb(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzlw
    public final void zzb() {
        if (zzmv.zzS(this.zza) != null) {
            zzmv.zzS(this.zza).zzb();
        }
    }
}
