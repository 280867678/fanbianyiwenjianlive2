package com.google.android.exoplayer2.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class RequirementsWatcher {

    /* renamed from: a */
    public final Context f16489a;

    /* renamed from: b */
    public final Listener f16490b;

    /* renamed from: c */
    public final Requirements f16491c;

    /* renamed from: d */
    public final Handler f16492d = Util.m25308b();
    @Nullable

    /* renamed from: e */
    public DeviceStatusChangeReceiver f16493e;

    /* renamed from: f */
    public int f16494f;
    @Nullable

    /* renamed from: g */
    public NetworkCallback f16495g;

    /* loaded from: classes.dex */
    private class DeviceStatusChangeReceiver extends BroadcastReceiver {
        public DeviceStatusChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                RequirementsWatcher.this.m28292a();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void m28281a(RequirementsWatcher requirementsWatcher, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class NetworkCallback extends ConnectivityManager.NetworkCallback {

        /* renamed from: a */
        public boolean f16496a;

        /* renamed from: b */
        public boolean f16497b;

        public NetworkCallback() {
        }

        /* renamed from: a */
        public /* synthetic */ void m28280a() {
            if (RequirementsWatcher.this.f16495g != null) {
                RequirementsWatcher.this.m28292a();
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m28279b() {
            if (RequirementsWatcher.this.f16495g != null) {
                RequirementsWatcher.this.m28288c();
            }
        }

        /* renamed from: c */
        public final void m28278c() {
            RequirementsWatcher.this.f16492d.post(new Runnable() { // from class: c.b.a.a.i.b
                @Override // java.lang.Runnable
                public final void run() {
                    RequirementsWatcher.NetworkCallback.this.m28280a();
                }
            });
        }

        /* renamed from: d */
        public final void m28277d() {
            RequirementsWatcher.this.f16492d.post(new Runnable() { // from class: c.b.a.a.i.a
                @Override // java.lang.Runnable
                public final void run() {
                    RequirementsWatcher.NetworkCallback.this.m28279b();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            m28278c();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z) {
            if (!z) {
                m28277d();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean hasCapability = networkCapabilities.hasCapability(16);
            if (!this.f16496a || this.f16497b != hasCapability) {
                this.f16496a = true;
                this.f16497b = hasCapability;
                m28278c();
            } else if (hasCapability) {
                m28277d();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            m28278c();
        }
    }

    public RequirementsWatcher(Context context, Listener listener, Requirements requirements) {
        this.f16489a = context.getApplicationContext();
        this.f16490b = listener;
        this.f16491c = requirements;
    }

    /* renamed from: e */
    public int m28284e() {
        this.f16494f = this.f16491c.m28300d(this.f16489a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f16491c.m28295l()) {
            if (Util.f19577a >= 24) {
                m28286d();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f16491c.m28302b()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f16491c.m28296k()) {
            if (Util.f19577a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f16491c.m28294m()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        this.f16493e = new DeviceStatusChangeReceiver();
        this.f16489a.registerReceiver(this.f16493e, intentFilter, null, this.f16492d);
        return this.f16494f;
    }

    /* renamed from: f */
    public void m28283f() {
        Context context = this.f16489a;
        DeviceStatusChangeReceiver deviceStatusChangeReceiver = this.f16493e;
        Assertions.m25717a(deviceStatusChangeReceiver);
        context.unregisterReceiver(deviceStatusChangeReceiver);
        this.f16493e = null;
        if (Util.f19577a >= 24 && this.f16495g != null) {
            m28282g();
        }
    }

    /* renamed from: g */
    public final void m28282g() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f16489a.getSystemService("connectivity");
        Assertions.m25717a(connectivityManager);
        NetworkCallback networkCallback = this.f16495g;
        Assertions.m25717a(networkCallback);
        connectivityManager.unregisterNetworkCallback(networkCallback);
        this.f16495g = null;
    }

    /* renamed from: a */
    public final void m28292a() {
        int d = this.f16491c.m28300d(this.f16489a);
        if (this.f16494f != d) {
            this.f16494f = d;
            this.f16490b.m28281a(this, d);
        }
    }

    /* renamed from: b */
    public Requirements m28290b() {
        return this.f16491c;
    }

    /* renamed from: c */
    public final void m28288c() {
        if ((this.f16494f & 3) != 0) {
            m28292a();
        }
    }

    /* renamed from: d */
    public final void m28286d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f16489a.getSystemService("connectivity");
        Assertions.m25717a(connectivityManager);
        this.f16495g = new NetworkCallback();
        connectivityManager.registerDefaultNetworkCallback(this.f16495g);
    }
}
