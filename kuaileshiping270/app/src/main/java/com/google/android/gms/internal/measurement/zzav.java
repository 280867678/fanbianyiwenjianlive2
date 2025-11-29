package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class zzav extends zzbh {
    public final /* synthetic */ Bundle zza;
    public final /* synthetic */ zzn zzb;
    public final /* synthetic */ zzbs zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzav(zzbs zzbsVar, Bundle bundle, zzn zznVar) {
        super(zzbsVar, true);
        this.zzc = zzbsVar;
        this.zza = bundle;
        this.zzb = zznVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zzc.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).performAction(this.zza, this.zzb, this.zzh);
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zzb() {
        this.zzb.zzb(null);
    }
}
