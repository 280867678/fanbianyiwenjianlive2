package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.core.content.C0464b;
import com.bumptech.glide.manager.AbstractC3856c;

/* renamed from: com.bumptech.glide.manager.f */
/* loaded from: classes.dex */
public class C3861f implements AbstractC3858d {
    @Override // com.bumptech.glide.manager.AbstractC3858d
    /* renamed from: a */
    public AbstractC3856c mo13307a(Context context, AbstractC3856c.AbstractC3857a abstractC3857a) {
        boolean z = C0464b.m24648a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z ? new C3859e(context, abstractC3857a) : new C3869n();
    }
}
