package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzcjx implements zzfwm {
    public final /* synthetic */ zzcjv zza;
    public final /* synthetic */ zzcjt zzb;

    public zzcjx(zzcjy zzcjyVar, zzcjv zzcjvVar, zzcjt zzcjtVar) {
        this.zza = zzcjvVar;
        this.zzb = zzcjtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm
    public final void zza(Throwable th) {
        this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzfwm
    public final void zzb(@Nullable Object obj) {
        this.zza.zza(obj);
    }
}
