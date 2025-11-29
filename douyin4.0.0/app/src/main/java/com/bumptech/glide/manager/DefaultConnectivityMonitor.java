package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
final class DefaultConnectivityMonitor implements ConnectivityMonitor {

    /* renamed from: c */
    private static final String f14085c = "ConnectivityMonitor";

    /* renamed from: a */
    final ConnectivityMonitor.AbstractC2242a f14086a;

    /* renamed from: b */
    boolean f14087b;

    /* renamed from: d */
    private final Context f14088d;

    /* renamed from: e */
    private boolean f14089e;

    /* renamed from: f */
    private final BroadcastReceiver f14090f = new BroadcastReceiver() { // from class: com.bumptech.glide.manager.e.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context context, Intent intent) {
            boolean z = DefaultConnectivityMonitor.this.f14087b;
            DefaultConnectivityMonitor eVar = DefaultConnectivityMonitor.this;
            eVar.f14087b = eVar.m27640a(context);
            if (z != DefaultConnectivityMonitor.this.f14087b) {
                if (Log.isLoggable(DefaultConnectivityMonitor.f14085c, 3)) {
                    Log.d(DefaultConnectivityMonitor.f14085c, "connectivity changed, isConnected: " + DefaultConnectivityMonitor.this.f14087b);
                }
                DefaultConnectivityMonitor.this.f14086a.mo27642a(DefaultConnectivityMonitor.this.f14087b);
            }
        }
    };

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo27454d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultConnectivityMonitor(@NonNull Context context, @NonNull ConnectivityMonitor.AbstractC2242a aVar) {
        this.f14088d = context.getApplicationContext();
        this.f14086a = aVar;
    }

    /* renamed from: a */
    private void m27641a() {
        if (!this.f14089e) {
            this.f14087b = m27640a(this.f14088d);
            try {
                this.f14088d.registerReceiver(this.f14090f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f14089e = true;
            } catch (SecurityException e) {
                if (Log.isLoggable(f14085c, 5)) {
                    Log.w(f14085c, "Failed to register", e);
                }
            }
        }
    }

    /* renamed from: e */
    private void m27639e() {
        if (this.f14089e) {
            this.f14088d.unregisterReceiver(this.f14090f);
            this.f14089e = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    boolean m27640a(@NonNull Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C2280k.m27322a((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable(f14085c, 5)) {
                Log.w(f14085c, "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo27458b() {
        m27641a();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
        m27639e();
    }
}
