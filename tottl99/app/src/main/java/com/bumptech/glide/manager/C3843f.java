package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.core.content.C0453b;
import com.bumptech.glide.manager.AbstractC3838c;

/* renamed from: com.bumptech.glide.manager.f */
/* loaded from: classes.dex */
public class C3843f implements AbstractC3840d {
    @Override // com.bumptech.glide.manager.AbstractC3840d
    /* renamed from: a */
    public AbstractC3838c mo13507a(Context context, AbstractC3838c.AbstractC3839a abstractC3839a) {
        boolean z = C0453b.m2465a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z ? new C3841e(context, abstractC3839a) : new C3851n();
    }
}
