package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.concurrent.atomic.AtomicReference;

final class zzbc implements GoogleApiClient.ConnectionCallbacks {
    private /* synthetic */ zzba zzfsj;
    private /* synthetic */ AtomicReference zzfsk;
    private /* synthetic */ zzda zzfsl;

    zzbc(zzba zzba, AtomicReference atomicReference, zzda zzda) {
        this.zzfsj = zzba;
        this.zzfsk = atomicReference;
        this.zzfsl = zzda;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        this.zzfsj.zza((GoogleApiClient) this.zzfsk.get(), this.zzfsl, true);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }
}
