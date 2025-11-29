package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes6.dex */
public final class zzbat implements BaseGmsClient.BaseOnConnectionFailedListener {
    public final /* synthetic */ zzcjr zza;
    public final /* synthetic */ zzbau zzb;

    public zzbat(zzbau zzbauVar, zzcjr zzcjrVar) {
        this.zzb = zzbauVar;
        this.zza = zzcjrVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        Object obj;
        obj = this.zzb.zzd;
        synchronized (obj) {
            this.zza.zze(new RuntimeException("Connection failed."));
        }
    }
}
