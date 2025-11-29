package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzbo implements zzcp<zzbj> {
    public final zzct<Application> zza;
    public final zzct<zzbh> zzb;
    public final zzct<Handler> zzc;
    public final zzct<Executor> zzd;
    public final zzct<zze> zze;
    public final zzct<zzaj> zzf;
    public final zzct<zzat> zzg;

    public zzbo(zzct<Application> zzctVar, zzct<zzbh> zzctVar2, zzct<Handler> zzctVar3, zzct<Executor> zzctVar4, zzct<zze> zzctVar5, zzct<zzaj> zzctVar6, zzct<zzat> zzctVar7) {
        this.zza = zzctVar;
        this.zzb = zzctVar2;
        this.zzc = zzctVar3;
        this.zzd = zzctVar4;
        this.zze = zzctVar5;
        this.zzf = zzctVar6;
        this.zzg = zzctVar7;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzct
    public final /* synthetic */ Object zza() {
        return new zzbj(this.zza.zza(), this.zzb.zza(), this.zzc.zza(), this.zzd.zza(), this.zze.zza(), this.zzf.zza(), this.zzg.zza());
    }
}
