package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class zzaj extends zzbh {
    public final /* synthetic */ zzbs zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaj(zzbs zzbsVar) {
        super(zzbsVar, true);
        this.zza = zzbsVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zza.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).resetAnalyticsData(this.zzh);
    }
}
