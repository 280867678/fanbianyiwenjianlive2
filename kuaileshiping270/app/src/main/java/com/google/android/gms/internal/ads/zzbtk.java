package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes6.dex */
public final class zzbtk implements BaseGmsClient.BaseConnectionCallbacks {
    public final /* synthetic */ zzcjr zza;
    public final /* synthetic */ zzbtm zzb;

    public zzbtk(zzbtm zzbtmVar, zzcjr zzcjrVar) {
        this.zzb = zzbtmVar;
        this.zza = zzcjrVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle bundle) {
        zzbsz zzbszVar;
        try {
            zzcjr zzcjrVar = this.zza;
            zzbszVar = this.zzb.zza;
            zzcjrVar.zzd(zzbszVar.zzp());
        } catch (DeadObjectException e) {
            this.zza.zze(e);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        zzcjr zzcjrVar = this.zza;
        StringBuilder sb = new StringBuilder(34);
        sb.append("onConnectionSuspended: ");
        sb.append(i);
        zzcjrVar.zze(new RuntimeException(sb.toString()));
    }
}
