package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class zzag extends zzbh {
    public final /* synthetic */ Boolean zza;
    public final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzbs zzbsVar, Boolean bool) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = bool;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzq zzqVar2;
        if (this.zza != null) {
            zzqVar2 = this.zzb.zzj;
            ((zzq) Preconditions.checkNotNull(zzqVar2)).setMeasurementEnabled(this.zza.booleanValue(), this.zzh);
            return;
        }
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).clearMeasurementEnabled(this.zzh);
    }
}
