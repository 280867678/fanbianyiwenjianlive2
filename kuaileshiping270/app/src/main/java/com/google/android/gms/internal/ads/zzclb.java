package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import com.google.android.gms.ads.internal.util.zzt;
import java.util.concurrent.TimeUnit;

@TargetApi(14)
/* loaded from: classes6.dex */
public final class zzclb {
    public long zzb;
    public final long zza = TimeUnit.MILLISECONDS.toNanos(((Long) zzbgq.zzc().zzb(zzblj.zzy)).longValue());
    public boolean zzc = true;

    public final void zza(SurfaceTexture surfaceTexture, zzckn zzcknVar) {
        if (zzcknVar != null) {
            long timestamp = surfaceTexture.getTimestamp();
            if (this.zzc || Math.abs(timestamp - this.zzb) >= this.zza) {
                this.zzc = false;
                this.zzb = timestamp;
                zzt.zza.post(new zzcla(this, zzcknVar));
            }
        }
    }

    public final void zzb() {
        this.zzc = true;
    }
}
