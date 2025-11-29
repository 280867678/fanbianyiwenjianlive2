package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeCustomTemplateAd;

/* loaded from: classes6.dex */
public final class zzbqn {
    public final NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener zza;
    @Nullable
    public final NativeCustomTemplateAd.OnCustomClickListener zzb;
    @Nullable
    @GuardedBy("this")
    public NativeCustomTemplateAd zzc;

    public zzbqn(NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener onCustomTemplateAdLoadedListener, @Nullable NativeCustomTemplateAd.OnCustomClickListener onCustomClickListener) {
        this.zza = onCustomTemplateAdLoadedListener;
        this.zzb = onCustomClickListener;
    }

    public final synchronized NativeCustomTemplateAd zzf(zzbpc zzbpcVar) {
        NativeCustomTemplateAd nativeCustomTemplateAd = this.zzc;
        if (nativeCustomTemplateAd != null) {
            return nativeCustomTemplateAd;
        }
        zzbpd zzbpdVar = new zzbpd(zzbpcVar);
        this.zzc = zzbpdVar;
        return zzbpdVar;
    }

    @Nullable
    public final zzbpm zzd() {
        if (this.zzb == null) {
            return null;
        }
        return new zzbqk(this, null);
    }

    public final zzbpp zze() {
        return new zzbqm(this, null);
    }
}
