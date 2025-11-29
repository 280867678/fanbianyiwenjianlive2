package com.google.android.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.b0;

/* compiled from: RequirementsWatcher.java */
/* loaded from: classes.dex */
public final class a {
    private static final String g = "RequirementsWatcher";

    /* renamed from: a  reason: collision with root package name */
    private final Context f5052a;

    /* renamed from: b  reason: collision with root package name */
    private final d f5053b;

    /* renamed from: c  reason: collision with root package name */
    private final Requirements f5054c;

    /* renamed from: d  reason: collision with root package name */
    private c f5055d;
    private boolean e;
    private b f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RequirementsWatcher.java */
    @RequiresApi(api = 21)
    /* loaded from: classes.dex */
    public final class b extends ConnectivityManager.NetworkCallback {
        private b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            a.b(a.this + " NetworkCallback.onAvailable");
            a.this.a(false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            a.b(a.this + " NetworkCallback.onLost");
            a.this.a(false);
        }
    }

    /* compiled from: RequirementsWatcher.java */
    /* loaded from: classes.dex */
    private class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                a.b(a.this + " received " + intent.getAction());
                a.this.a(false);
            }
        }
    }

    /* compiled from: RequirementsWatcher.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(a aVar);

        void b(a aVar);
    }

    public a(Context context, d dVar, Requirements requirements) {
        this.f5054c = requirements;
        this.f5053b = dVar;
        this.f5052a = context.getApplicationContext();
        b(this + " created");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
    }

    @TargetApi(23)
    private void d() {
        NetworkRequest build = new NetworkRequest.Builder().addCapability(16).build();
        this.f = new b();
        ((ConnectivityManager) this.f5052a.getSystemService("connectivity")).registerNetworkCallback(build, this.f);
    }

    private void e() {
        if (b0.f5637a >= 21) {
            ((ConnectivityManager) this.f5052a.getSystemService("connectivity")).unregisterNetworkCallback(this.f);
            this.f = null;
        }
    }

    public void b() {
        com.google.android.exoplayer2.util.a.a(Looper.myLooper());
        a(true);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f5054c.a() != 0) {
            if (b0.f5637a >= 23) {
                d();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f5054c.c()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f5054c.d()) {
            if (b0.f5637a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        this.f5055d = new c();
        this.f5052a.registerReceiver(this.f5055d, intentFilter, null, new Handler());
        b(this + " started");
    }

    public void c() {
        this.f5052a.unregisterReceiver(this.f5055d);
        this.f5055d = null;
        if (this.f != null) {
            e();
        }
        b(this + " stopped");
    }

    public String toString() {
        return super.toString();
    }

    public Requirements a() {
        return this.f5054c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        boolean a2 = this.f5054c.a(this.f5052a);
        if (z || a2 != this.e) {
            this.e = a2;
            if (a2) {
                b("start job");
                this.f5053b.a(this);
                return;
            }
            b("stop job");
            this.f5053b.b(this);
            return;
        }
        b("requirementsAreMet is still " + a2);
    }
}
