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
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public final class DefaultConnectivityMonitor implements ConnectivityMonitor {

    /* renamed from: a */
    public final Context f12122a;

    /* renamed from: b */
    public final ConnectivityMonitor.ConnectivityListener f12123b;

    /* renamed from: c */
    public boolean f12124c;

    /* renamed from: d */
    public boolean f12125d;

    /* renamed from: e */
    public final BroadcastReceiver f12126e = new BroadcastReceiver() { // from class: com.bumptech.glide.manager.DefaultConnectivityMonitor.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context context, Intent intent) {
            DefaultConnectivityMonitor defaultConnectivityMonitor = DefaultConnectivityMonitor.this;
            boolean z = defaultConnectivityMonitor.f12124c;
            defaultConnectivityMonitor.f12124c = defaultConnectivityMonitor.m32359a(context);
            if (z != DefaultConnectivityMonitor.this.f12124c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + DefaultConnectivityMonitor.this.f12124c);
                }
                DefaultConnectivityMonitor defaultConnectivityMonitor2 = DefaultConnectivityMonitor.this;
                defaultConnectivityMonitor2.f12123b.mo32360a(defaultConnectivityMonitor2.f12124c);
            }
        }
    };

    public DefaultConnectivityMonitor(@NonNull Context context, @NonNull ConnectivityMonitor.ConnectivityListener connectivityListener) {
        this.f12122a = context.getApplicationContext();
        this.f12123b = connectivityListener;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public boolean m32359a(@NonNull Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Preconditions.m32081a(connectivityManager);
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo32160b() {
        m32357d();
    }

    /* renamed from: c */
    public final void m32358c() {
        if (!this.f12125d) {
            this.f12124c = m32359a(this.f12122a);
            try {
                this.f12122a.registerReceiver(this.f12126e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f12125d = true;
            } catch (SecurityException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register", e);
                }
            }
        }
    }

    /* renamed from: d */
    public final void m32357d() {
        if (this.f12125d) {
            this.f12122a.unregisterReceiver(this.f12126e);
            this.f12125d = false;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: a */
    public void mo32161a() {
        m32358c();
    }
}
