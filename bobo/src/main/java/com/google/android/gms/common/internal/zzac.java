package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.support.annotation.Nullable;
import com.google.android.gms.common.api.GoogleApiClient;

final class zzac implements zzf {
    private /* synthetic */ GoogleApiClient.ConnectionCallbacks zzfzz;

    zzac(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzfzz = connectionCallbacks;
    }

    @Override // com.google.android.gms.common.internal.zzf
    public final void onConnected(@Nullable Bundle bundle) {
        this.zzfzz.onConnected(bundle);
    }

    @Override // com.google.android.gms.common.internal.zzf
    public final void onConnectionSuspended(int i) {
        this.zzfzz.onConnectionSuspended(i);
    }
}
