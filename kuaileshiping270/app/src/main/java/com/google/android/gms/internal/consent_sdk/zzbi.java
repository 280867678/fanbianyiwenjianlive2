package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;

/* loaded from: classes6.dex */
public final class zzbi implements zzcp<zzbe> {
    public final zzct<zzbh> zza;
    public final zzct<Handler> zzb;
    public final zzct<zzbj> zzc;

    public zzbi(zzct<zzbh> zzctVar, zzct<Handler> zzctVar2, zzct<zzbj> zzctVar3) {
        this.zza = zzctVar;
        this.zzb = zzctVar2;
        this.zzc = zzctVar3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzct
    public final /* synthetic */ Object zza() {
        return new zzbe(this.zza.zza(), this.zzb.zza(), this.zzc.zza());
    }
}
