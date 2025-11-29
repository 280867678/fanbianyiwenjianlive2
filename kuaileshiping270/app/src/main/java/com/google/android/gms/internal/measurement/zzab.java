package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class zzab extends zzbh {
    public final /* synthetic */ Bundle zza;
    public final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzab(zzbs zzbsVar, Bundle bundle) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).setConditionalUserProperty(this.zza, this.zzh);
    }
}
