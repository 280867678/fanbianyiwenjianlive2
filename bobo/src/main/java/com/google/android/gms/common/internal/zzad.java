package com.google.android.gms.common.internal;

import android.support.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

final class zzad implements zzg {
    private /* synthetic */ GoogleApiClient.OnConnectionFailedListener zzgaa;

    zzad(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzgaa = onConnectionFailedListener;
    }

    @Override // com.google.android.gms.common.internal.zzg
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.zzgaa.onConnectionFailed(connectionResult);
    }
}
