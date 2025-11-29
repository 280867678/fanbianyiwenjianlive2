package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.core.content.C0464b;
import com.bumptech.glide.manager.AbstractC3929c;

/* renamed from: com.bumptech.glide.manager.f */
/* loaded from: classes.dex */
public class C3934f implements AbstractC3931d {
    @Override // com.bumptech.glide.manager.AbstractC3931d
    /* renamed from: a */
    public AbstractC3929c mo14218a(Context context, AbstractC3929c.AbstractC3930a abstractC3930a) {
        boolean z = C0464b.m25683a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z ? new C3932e(context, abstractC3930a) : new C3942n();
    }
}
