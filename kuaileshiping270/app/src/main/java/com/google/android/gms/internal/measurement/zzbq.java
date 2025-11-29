package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes6.dex */
public final class zzbq extends zzbh {
    public final /* synthetic */ Activity zza;
    public final /* synthetic */ zzbr zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbq(zzbr zzbrVar, Activity activity) {
        super(zzbrVar.zza, true);
        this.zzb = zzbrVar;
        this.zza = activity;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zzb.zza.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).onActivityDestroyed(ObjectWrapper.wrap(this.zza), this.zzi);
    }
}
