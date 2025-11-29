package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;

/* loaded from: classes6.dex */
public final class zzcba {
    public final NativeCustomFormatAd.OnCustomFormatAdLoadedListener zza;
    @Nullable
    public final NativeCustomFormatAd.OnCustomClickListener zzb;
    @Nullable
    @GuardedBy("this")
    public NativeCustomFormatAd zzc;

    public zzcba(NativeCustomFormatAd.OnCustomFormatAdLoadedListener onCustomFormatAdLoadedListener, @Nullable NativeCustomFormatAd.OnCustomClickListener onCustomClickListener) {
        this.zza = onCustomFormatAdLoadedListener;
        this.zzb = onCustomClickListener;
    }

    public final synchronized NativeCustomFormatAd zzf(zzbpc zzbpcVar) {
        NativeCustomFormatAd nativeCustomFormatAd = this.zzc;
        if (nativeCustomFormatAd != null) {
            return nativeCustomFormatAd;
        }
        zzcbb zzcbbVar = new zzcbb(zzbpcVar);
        this.zzc = zzcbbVar;
        return zzcbbVar;
    }

    @Nullable
    public final zzbpm zza() {
        if (this.zzb == null) {
            return null;
        }
        return new zzcax(this, null);
    }

    public final zzbpp zzb() {
        return new zzcaz(this, null);
    }
}
