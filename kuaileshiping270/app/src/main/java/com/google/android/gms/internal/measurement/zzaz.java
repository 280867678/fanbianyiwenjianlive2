package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class zzaz extends zzbh {
    public final /* synthetic */ zzn zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ zzbs zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaz(zzbs zzbsVar, zzn zznVar, int i) {
        super(zzbsVar, true);
        this.zzc = zzbsVar;
        this.zza = zznVar;
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zzc.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).getTestFlag(this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zzb() {
        this.zza.zzb(null);
    }
}
