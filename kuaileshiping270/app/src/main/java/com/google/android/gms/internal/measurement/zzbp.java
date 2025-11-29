package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes6.dex */
public final class zzbp extends zzbh {
    public final /* synthetic */ Activity zza;
    public final /* synthetic */ zzn zzb;
    public final /* synthetic */ zzbr zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbp(zzbr zzbrVar, Activity activity, zzn zznVar) {
        super(zzbrVar.zza, true);
        this.zzc = zzbrVar;
        this.zza = activity;
        this.zzb = zznVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() throws RemoteException {
        zzq zzqVar;
        zzqVar = this.zzc.zza.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).onActivitySaveInstanceState(ObjectWrapper.wrap(this.zza), this.zzb, this.zzi);
    }
}
