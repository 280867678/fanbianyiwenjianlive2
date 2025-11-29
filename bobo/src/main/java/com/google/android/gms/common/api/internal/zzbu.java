package com.google.android.gms.common.api.internal;

import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzan;
import com.google.android.gms.common.internal.zzj;
import java.util.Set;

/* access modifiers changed from: package-private */
public final class zzbu implements zzcy, zzj {
    private Set<Scope> zzehs = null;
    private final zzh<?> zzfmf;
    private final Api.zze zzfpv;
    private zzan zzfrh = null;
    final /* synthetic */ zzbm zzfti;
    private boolean zzftu = false;

    public zzbu(zzbm zzbm, Api.zze zze, zzh<?> zzh) {
        this.zzfti = zzbm;
        this.zzfpv = zze;
        this.zzfmf = zzh;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @WorkerThread
    private final void zzajg() {
        zzan zzan;
        if (this.zzftu && (zzan = this.zzfrh) != null) {
            this.zzfpv.zza(zzan, this.zzehs);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcy
    @WorkerThread
    public final void zzb(zzan zzan, Set<Scope> set) {
        if (zzan == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            zzh(new ConnectionResult(4));
            return;
        }
        this.zzfrh = zzan;
        this.zzehs = set;
        zzajg();
    }

    @Override // com.google.android.gms.common.internal.zzj
    public final void zzf(@NonNull ConnectionResult connectionResult) {
        this.zzfti.mHandler.post(new zzbv(this, connectionResult));
    }

    @Override // com.google.android.gms.common.api.internal.zzcy
    @WorkerThread
    public final void zzh(ConnectionResult connectionResult) {
        ((zzbo) this.zzfti.zzfpy.get(this.zzfmf)).zzh(connectionResult);
    }
}
