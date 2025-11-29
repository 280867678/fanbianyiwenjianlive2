package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class zzax extends zzbh {
    public final /* synthetic */ String zza;
    public final /* synthetic */ zzn zzb;
    public final /* synthetic */ zzbs zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzbs zzbsVar, String str, zzn zznVar) {
        super(zzbsVar, true);
        this.zzc = zzbsVar;
        this.zza = str;
        this.zzb = zznVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zzc.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).getMaxUserProperties(this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zzb() {
        this.zzb.zzb(null);
    }
}
