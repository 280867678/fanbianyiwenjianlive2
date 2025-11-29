package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzv implements zzcp<zzp> {
    public final zzct<Application> zza;
    public final zzct<zzab> zzb;
    public final zzct<Handler> zzc;
    public final zzct<Executor> zzd;
    public final zzct<zzal> zze;
    public final zzct<zzaz> zzf;
    public final zzct<zzn> zzg;
    public final zzct<zzz> zzh;
    public final zzct<zze> zzi;

    public zzv(zzct<Application> zzctVar, zzct<zzab> zzctVar2, zzct<Handler> zzctVar3, zzct<Executor> zzctVar4, zzct<zzal> zzctVar5, zzct<zzaz> zzctVar6, zzct<zzn> zzctVar7, zzct<zzz> zzctVar8, zzct<zze> zzctVar9) {
        this.zza = zzctVar;
        this.zzb = zzctVar2;
        this.zzc = zzctVar3;
        this.zzd = zzctVar4;
        this.zze = zzctVar5;
        this.zzf = zzctVar6;
        this.zzg = zzctVar7;
        this.zzh = zzctVar8;
        this.zzi = zzctVar9;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzct
    public final /* synthetic */ Object zza() {
        return new zzp(this.zza.zza(), this.zzb.zza(), this.zzc.zza(), this.zzd.zza(), this.zze.zza(), this.zzf.zza(), this.zzg.zza(), this.zzh.zza(), this.zzi.zza());
    }
}
