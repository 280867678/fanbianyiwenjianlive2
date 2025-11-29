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
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
final class DefaultConnectivityMonitor implements ConnectivityMonitor {

    /* renamed from: c */
    private static final String f12341c = "ConnectivityMonitor";

    /* renamed from: a */
    final ConnectivityMonitor.AbstractC1957a f12342a;

    /* renamed from: b */
    boolean f12343b;

    /* renamed from: d */
    private final Context f12344d;

    /* renamed from: e */
    private boolean f12345e;

    /* renamed from: f */
    private final BroadcastReceiver f12346f = new BroadcastReceiver() { // from class: com.bumptech.glide.manager.e.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context context, Intent intent) {
            boolean z = DefaultConnectivityMonitor.this.f12343b;
            DefaultConnectivityMonitor eVar = DefaultConnectivityMonitor.this;
            eVar.f12343b = eVar.m24507a(context);
            if (z != DefaultConnectivityMonitor.this.f12343b) {
                if (Log.isLoggable(DefaultConnectivityMonitor.f12341c, 3)) {
                    Log.d(DefaultConnectivityMonitor.f12341c, "connectivity changed, isConnected: " + DefaultConnectivityMonitor.this.f12343b);
                }
                DefaultConnectivityMonitor.this.f12342a.mo24509a(DefaultConnectivityMonitor.this.f12343b);
            }
        }
    };

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo24321d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultConnectivityMonitor(@NonNull Context context, @NonNull ConnectivityMonitor.AbstractC1957a aVar) {
        this.f12344d = context.getApplicationContext();
        this.f12342a = aVar;
    }

    /* renamed from: a */
    private void m24508a() {
        if (!this.f12345e) {
            this.f12343b = m24507a(this.f12344d);
            try {
                this.f12344d.registerReceiver(this.f12346f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f12345e = true;
            } catch (SecurityException e) {
                if (Log.isLoggable(f12341c, 5)) {
                    Log.w(f12341c, "Failed to register", e);
                }
            }
        }
    }

    /* renamed from: e */
    private void m24506e() {
        if (this.f12345e) {
            this.f12344d.unregisterReceiver(this.f12346f);
            this.f12345e = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    boolean m24507a(@NonNull Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C1995k.m24189a((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable(f12341c, 5)) {
                Log.w(f12341c, "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo24325b() {
        m24508a();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
        m24506e();
    }
}
