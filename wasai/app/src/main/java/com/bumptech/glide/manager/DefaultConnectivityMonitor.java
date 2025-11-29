package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.p241g.C2725j;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
final class DefaultConnectivityMonitor implements ConnectivityMonitor {

    /* renamed from: a */
    final ConnectivityMonitor.AbstractC2904a f14366a;

    /* renamed from: b */
    boolean f14367b;

    /* renamed from: c */
    private final Context f14368c;

    /* renamed from: d */
    private boolean f14369d;

    /* renamed from: e */
    private final BroadcastReceiver f14370e = new BroadcastReceiver() { // from class: com.bumptech.glide.manager.e.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = DefaultConnectivityMonitor.this.f14367b;
            DefaultConnectivityMonitor eVar = DefaultConnectivityMonitor.this;
            eVar.f14367b = eVar.m10447a(context);
            if (z != DefaultConnectivityMonitor.this.f14367b) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + DefaultConnectivityMonitor.this.f14367b);
                }
                DefaultConnectivityMonitor.this.f14366a.mo10449a(DefaultConnectivityMonitor.this.f14367b);
            }
        }
    };

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: e */
    public void mo10407e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultConnectivityMonitor(Context context, ConnectivityMonitor.AbstractC2904a aVar) {
        this.f14368c = context.getApplicationContext();
        this.f14366a = aVar;
    }

    /* renamed from: a */
    private void m10448a() {
        if (!this.f14369d) {
            this.f14367b = m10447a(this.f14368c);
            try {
                this.f14368c.registerReceiver(this.f14370e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f14369d = true;
            } catch (SecurityException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register", e);
                }
            }
        }
    }

    /* renamed from: b */
    private void m10446b() {
        if (this.f14369d) {
            this.f14368c.unregisterReceiver(this.f14370e);
            this.f14369d = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    boolean m10447a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C2725j.m11214a((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo10409c() {
        m10448a();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo10408d() {
        m10446b();
    }
}
