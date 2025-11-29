package com.google.android.gms.internal.consent_sdk;

/* loaded from: classes6.dex */
public final class zzm implements zzcp<zzj> {
    public final zzct<zzal> zza;
    public final zzct<zzp> zzb;
    public final zzct<zzaz> zzc;

    public zzm(zzct<zzal> zzctVar, zzct<zzp> zzctVar2, zzct<zzaz> zzctVar3) {
        this.zza = zzctVar;
        this.zzb = zzctVar2;
        this.zzc = zzctVar3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzct
    public final /* synthetic */ Object zza() {
        return new zzj(this.zza.zza(), this.zzb.zza(), this.zzc.zza());
    }
}
