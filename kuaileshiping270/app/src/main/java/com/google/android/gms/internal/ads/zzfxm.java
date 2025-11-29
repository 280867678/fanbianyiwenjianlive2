package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzfxm<V> extends zzfwg<V> {
    @CheckForNull
    public zzfxa<V> zza;
    @CheckForNull
    public ScheduledFuture<?> zzb;

    public zzfxm(zzfxa<V> zzfxaVar) {
        if (zzfxaVar != null) {
            this.zza = zzfxaVar;
            return;
        }
        throw null;
    }

    public static <V> zzfxa<V> zzb(zzfxa<V> zzfxaVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzfxm zzfxmVar = new zzfxm(zzfxaVar);
        zzfxj zzfxjVar = new zzfxj(zzfxmVar);
        zzfxmVar.zzb = scheduledExecutorService.schedule(zzfxjVar, j, timeUnit);
        zzfxaVar.zzc(zzfxjVar, zzfwe.INSTANCE);
        return zzfxmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    @CheckForNull
    public final String zzd() {
        zzfxa<V> zzfxaVar = this.zza;
        ScheduledFuture<?> scheduledFuture = this.zzb;
        if (zzfxaVar == null) {
            return null;
        }
        String obj = zzfxaVar.toString();
        StringBuilder sb = new StringBuilder(obj.length() + 14);
        sb.append("inputFuture=[");
        sb.append(obj);
        sb.append("]");
        String sb2 = sb.toString();
        if (scheduledFuture == null) {
            return sb2;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return sb2;
        }
        StringBuilder sb3 = new StringBuilder(sb2.length() + 43);
        sb3.append(sb2);
        sb3.append(", remaining delay=[");
        sb3.append(delay);
        sb3.append(" ms]");
        return sb3.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final void zze() {
        zzq(this.zza);
        ScheduledFuture<?> scheduledFuture = this.zzb;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zza = null;
        this.zzb = null;
    }
}
