package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzr;

final class zzcxb extends Api.zza<zzcxn, zzcxe> {
    zzcxb() {
    }

    /* Return type fixed from 'com.google.android.gms.common.api.Api$zze' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.content.Context, android.os.Looper, com.google.android.gms.common.internal.zzr, java.lang.Object, com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks, com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener] */
    @Override // com.google.android.gms.common.api.Api.zza
    public final /* synthetic */ zzcxn zza(Context context, Looper looper, zzr zzr, zzcxe zzcxe, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        zzcxe zzcxe2 = zzcxe;
        if (zzcxe2 == null) {
            zzcxe2 = zzcxe.zzkbs;
        }
        return new zzcxn(context, looper, true, zzr, zzcxe2, connectionCallbacks, onConnectionFailedListener);
    }
}
