package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class zzbe extends zzbh {
    public final /* synthetic */ zzbj zza;
    public final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbe(zzbs zzbsVar, zzbj zzbjVar) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = zzbjVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).unregisterOnMeasurementEventListener(this.zza);
    }
}
