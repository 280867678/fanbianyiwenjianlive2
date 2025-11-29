package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzexw implements zzevn<zzexx> {
    public final zzcik zza;
    public final boolean zzb;
    public final ScheduledExecutorService zzc;
    public final zzfxb zzd;
    public final String zze;
    public final zzcia zzf;

    public zzexw(zzcik zzcikVar, boolean z, zzcia zzciaVar, zzfxb zzfxbVar, String str, ScheduledExecutorService scheduledExecutorService, byte[] bArr) {
        this.zza = zzcikVar;
        this.zzb = z;
        this.zzf = zzciaVar;
        this.zzd = zzfxbVar;
        this.zze = str;
        this.zzc = scheduledExecutorService;
    }

    public final /* synthetic */ zzexx zza(Exception exc) {
        this.zza.zzs(exc, "TrustlessTokenSignal");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzexx> zzb() {
        if (zzbnj.zza.zze().booleanValue() || this.zzb) {
            return zzfwq.zzf(zzfwq.zzo(zzfwq.zzm(zzfwq.zzi(null), zzexv.zza, this.zzd), zzbnj.zzc.zze().longValue(), TimeUnit.MILLISECONDS, this.zzc), Exception.class, new zzfpv() { // from class: com.google.android.gms.internal.ads.zzexu
                @Override // com.google.android.gms.internal.ads.zzfpv
                public final Object apply(Object obj) {
                    zzexw.this.zza((Exception) obj);
                    return null;
                }
            }, this.zzd);
        }
        return zzfwq.zzi(null);
    }
}
