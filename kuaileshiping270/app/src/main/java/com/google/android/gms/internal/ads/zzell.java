package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzell<AdT> implements zzfvx<zzfdz, AdT> {
    public final zzfie zza;
    public final zzdet zzb;
    public final zzfjp zzc;
    public final zzfjs zzd;
    public final Executor zze;
    public final ScheduledExecutorService zzf;
    public final zzday<AdT> zzg;
    public final zzelg zzh;
    public final zzehy zzi;

    public zzell(zzfie zzfieVar, zzelg zzelgVar, zzdet zzdetVar, zzfjp zzfjpVar, zzfjs zzfjsVar, zzday<AdT> zzdayVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzehy zzehyVar) {
        this.zza = zzfieVar;
        this.zzh = zzelgVar;
        this.zzb = zzdetVar;
        this.zzc = zzfjpVar;
        this.zzd = zzfjsVar;
        this.zzg = zzdayVar;
        this.zze = executor;
        this.zzf = scheduledExecutorService;
        this.zzi = zzehyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0115  */
    @Override // com.google.android.gms.internal.ads.zzfvx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ com.google.android.gms.internal.ads.zzfxa zza(com.google.android.gms.internal.ads.zzfdz r9) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzell.zza(java.lang.Object):com.google.android.gms.internal.ads.zzfxa");
    }

    public final /* synthetic */ zzfxa zzb(zzfdz zzfdzVar, zzfdn zzfdnVar, zzeht zzehtVar, Throwable th) throws Exception {
        zzelg zzelgVar = this.zzh;
        zzfxa zzo = zzfwq.zzo(zzehtVar.zza(zzfdzVar, zzfdnVar), zzfdnVar.zzO, TimeUnit.MILLISECONDS, this.zzf);
        zzelgVar.zze(zzfdzVar, zzfdnVar, zzo, this.zzc);
        return zzo;
    }
}
