package com.google.android.gms.common.api.internal;

import android.support.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.zzz;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

/* access modifiers changed from: package-private */
public final class zzbe implements ResultCallback<Status> {
    private /* synthetic */ GoogleApiClient zzesc;
    private /* synthetic */ zzba zzfsj;
    private /* synthetic */ zzda zzfsl;
    private /* synthetic */ boolean zzfsm;

    zzbe(zzba zzba, zzda zzda, boolean z, GoogleApiClient googleApiClient) {
        this.zzfsj = zzba;
        this.zzfsl = zzda;
        this.zzfsm = z;
        this.zzesc = googleApiClient;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.common.api.Result] */
    @Override // com.google.android.gms.common.api.ResultCallback
    public final /* synthetic */ void onResult(@NonNull Status status) {
        Status status2 = status;
        zzz.zzbt(this.zzfsj.mContext).zzabv();
        if (status2.isSuccess() && this.zzfsj.isConnected()) {
            this.zzfsj.reconnect();
        }
        this.zzfsl.setResult(status2);
        if (this.zzfsm) {
            this.zzesc.disconnect();
        }
    }
}
