package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicInteger;

@Deprecated
/* loaded from: classes6.dex */
public class zzcjy<T> {
    public final zzcjr<T> zza = new zzcjr<>();
    public final AtomicInteger zzb = new AtomicInteger(0);

    public zzcjy() {
        zzfwq.zzr(this.zza, new zzcjw(this), zzcjm.zzf);
    }

    @Deprecated
    public final int zze() {
        return this.zzb.get();
    }

    @Deprecated
    public final void zzg() {
        this.zza.zze(new Exception());
    }

    @Deprecated
    public final void zzh(T t) {
        this.zza.zzd(t);
    }

    @Deprecated
    public final void zzi(zzcjv<T> zzcjvVar, zzcjt zzcjtVar) {
        zzfwq.zzr(this.zza, new zzcjx(this, zzcjvVar, zzcjtVar), zzcjm.zzf);
    }
}
