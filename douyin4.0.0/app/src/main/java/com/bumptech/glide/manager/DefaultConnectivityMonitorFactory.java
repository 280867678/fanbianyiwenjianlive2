package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.ConnectivityMonitor;

/* renamed from: com.bumptech.glide.manager.f */
/* loaded from: classes.dex */
public class DefaultConnectivityMonitorFactory implements ConnectivityMonitorFactory {

    /* renamed from: a */
    private static final String f14092a = "ConnectivityMonitor";

    /* renamed from: b */
    private static final String f14093b = "android.permission.ACCESS_NETWORK_STATE";

    @Override // com.bumptech.glide.manager.ConnectivityMonitorFactory
    @NonNull
    /* renamed from: a */
    public ConnectivityMonitor mo27638a(@NonNull Context context, @NonNull ConnectivityMonitor.AbstractC2242a aVar) {
        boolean z = ContextCompat.m39726b(context, f14093b) == 0;
        if (Log.isLoggable(f14092a, 3)) {
            Log.d(f14092a, z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        if (z) {
            return new DefaultConnectivityMonitor(context, aVar);
        }
        return new NullConnectivityMonitor();
    }
}
