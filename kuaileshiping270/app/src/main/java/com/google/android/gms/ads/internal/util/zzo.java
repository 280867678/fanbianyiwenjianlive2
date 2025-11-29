package com.google.android.gms.ads.internal.util;

import android.net.ConnectivityManager;
import android.net.Network;

/* loaded from: classes6.dex */
public final class zzo extends ConnectivityManager.NetworkCallback {
    public zzo(zzt zztVar) {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        synchronized (zzt.class) {
            zzt.zzb = true;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        synchronized (zzt.class) {
            zzt.zzb = false;
        }
    }
}
