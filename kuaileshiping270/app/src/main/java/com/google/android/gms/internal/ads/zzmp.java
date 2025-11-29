package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public final class zzmp extends AudioTrack.StreamEventCallback {
    public final /* synthetic */ zzmr zza;
    public final /* synthetic */ zzmq zzb;

    public zzmp(zzmq zzmqVar, zzmr zzmrVar) {
        this.zzb = zzmqVar;
        this.zza = zzmrVar;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onDataRequest(AudioTrack audioTrack, int i) {
        AudioTrack audioTrack2;
        zzlw zzlwVar;
        boolean z;
        zzlw zzlwVar2;
        audioTrack2 = this.zzb.zza.zzn;
        zzdy.zzf(audioTrack == audioTrack2);
        zzlwVar = this.zzb.zza.zzk;
        if (zzlwVar != null) {
            z = this.zzb.zza.zzI;
            if (z) {
                zzlwVar2 = this.zzb.zza.zzk;
                zzlwVar2.zzb();
            }
        }
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onTearDown(@NonNull AudioTrack audioTrack) {
        AudioTrack audioTrack2;
        zzlw zzlwVar;
        boolean z;
        zzlw zzlwVar2;
        audioTrack2 = this.zzb.zza.zzn;
        zzdy.zzf(audioTrack == audioTrack2);
        zzlwVar = this.zzb.zza.zzk;
        if (zzlwVar != null) {
            z = this.zzb.zza.zzI;
            if (z) {
                zzlwVar2 = this.zzb.zza.zzk;
                zzlwVar2.zzb();
            }
        }
    }
}
