package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* loaded from: classes6.dex */
public final class zzq implements zzcp<zzn> {
    public final zzct<Application> zza;
    public final zzct<zzb> zzb;
    public final zzct<zzal> zzc;

    public zzq(zzct<Application> zzctVar, zzct<zzb> zzctVar2, zzct<zzal> zzctVar3) {
        this.zza = zzctVar;
        this.zzb = zzctVar2;
        this.zzc = zzctVar3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzct
    public final /* synthetic */ Object zza() {
        return new zzn(this.zza.zza(), this.zzb.zza(), this.zzc.zza());
    }
}
