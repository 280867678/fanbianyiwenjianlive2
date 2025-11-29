package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzdbj {
    public final Executor zza;
    public final ScheduledExecutorService zzb;
    public final zzfxa<zzdbc> zzc;
    public volatile boolean zzd = true;

    public zzdbj(Executor executor, ScheduledExecutorService scheduledExecutorService, zzfxa<zzdbc> zzfxaVar) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = zzfxaVar;
    }

    public static /* bridge */ /* synthetic */ void zzb(final zzdbj zzdbjVar, List list, final zzfwm zzfwmVar) {
        if (list == null || list.isEmpty()) {
            zzdbjVar.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdbg
                @Override // java.lang.Runnable
                public final void run() {
                    zzfwm.this.zza(new zzecd(3));
                }
            });
            return;
        }
        zzfxa zzi = zzfwq.zzi(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final zzfxa zzfxaVar = (zzfxa) it.next();
            zzi = zzfwq.zzn(zzfwq.zzg(zzi, Throwable.class, new zzfvx() { // from class: com.google.android.gms.internal.ads.zzdbe
                @Override // com.google.android.gms.internal.ads.zzfvx
                public final zzfxa zza(Object obj) {
                    zzfwm.this.zza((Throwable) obj);
                    return zzfwq.zzi(null);
                }
            }, zzdbjVar.zza), new zzfvx() { // from class: com.google.android.gms.internal.ads.zzdbd
                @Override // com.google.android.gms.internal.ads.zzfvx
                public final zzfxa zza(Object obj) {
                    return zzdbj.this.zza(zzfwmVar, zzfxaVar, (zzdav) obj);
                }
            }, zzdbjVar.zza);
        }
        zzfwq.zzr(zzi, new zzdbi(zzdbjVar, zzfwmVar), zzdbjVar.zza);
    }

    public final /* synthetic */ zzfxa zza(zzfwm zzfwmVar, zzfxa zzfxaVar, zzdav zzdavVar) throws Exception {
        if (zzdavVar != null) {
            zzfwmVar.zzb(zzdavVar);
        }
        return zzfwq.zzo(zzfxaVar, zzbni.zzb.zze().longValue(), TimeUnit.MILLISECONDS, this.zzb);
    }

    public final /* synthetic */ void zzd() {
        this.zzd = false;
    }

    public final void zze(zzfwm<zzdav> zzfwmVar) {
        zzfwq.zzr(this.zzc, new zzdbh(this, zzfwmVar), this.zza);
    }

    public final boolean zzf() {
        return this.zzd;
    }
}
