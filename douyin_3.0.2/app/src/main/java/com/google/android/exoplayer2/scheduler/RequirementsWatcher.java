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
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.scheduler.a */
/* loaded from: classes.dex */
public final class RequirementsWatcher {

    /* renamed from: a */
    private static final String f15716a = "RequirementsWatcher";

    /* renamed from: b */
    private final Context f15717b;

    /* renamed from: c */
    private final AbstractC2267c f15718c;

    /* renamed from: d */
    private final Requirements f15719d;

    /* renamed from: e */
    private C2266b f15720e;

    /* renamed from: f */
    private boolean f15721f;

    /* renamed from: g */
    private C2265a f15722g;

    /* compiled from: RequirementsWatcher.java */
    /* renamed from: com.google.android.exoplayer2.scheduler.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC2267c {
        /* renamed from: a */
        void mo22225a(RequirementsWatcher aVar);

        /* renamed from: b */
        void mo22224b(RequirementsWatcher aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m22229b(String str) {
    }

    public RequirementsWatcher(Context context, AbstractC2267c cVar, Requirements requirements) {
        this.f15719d = requirements;
        this.f15718c = cVar;
        this.f15717b = context.getApplicationContext();
        m22229b(this + " created");
    }

    /* renamed from: a */
    public void m22234a() {
        Assertions.m20406a(Looper.myLooper());
        m22231a(true);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f15719d.m22245a() != 0) {
            if (C2493ab.f18334a >= 23) {
                m22227d();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f15719d.m22240b()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f15719d.m22238c()) {
            if (C2493ab.f18334a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        this.f15720e = new C2266b();
        this.f15717b.registerReceiver(this.f15720e, intentFilter, null, new Handler());
        m22229b(this + " started");
    }

    /* renamed from: b */
    public void m22230b() {
        this.f15717b.unregisterReceiver(this.f15720e);
        this.f15720e = null;
        if (this.f15722g != null) {
            m22226e();
        }
        m22229b(this + " stopped");
    }

    /* renamed from: c */
    public Requirements m22228c() {
        return this.f15719d;
    }

    public String toString() {
        return super.toString();
    }

    @TargetApi(23)
    /* renamed from: d */
    private void m22227d() {
        NetworkRequest build = new NetworkRequest.Builder().addCapability(16).build();
        this.f15722g = new C2265a();
        ((ConnectivityManager) this.f15717b.getSystemService("connectivity")).registerNetworkCallback(build, this.f15722g);
    }

    /* renamed from: e */
    private void m22226e() {
        if (C2493ab.f18334a >= 21) {
            ((ConnectivityManager) this.f15717b.getSystemService("connectivity")).unregisterNetworkCallback(this.f15722g);
            this.f15722g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22231a(boolean z) {
        boolean a = this.f15719d.m22244a(this.f15717b);
        if (z || a != this.f15721f) {
            this.f15721f = a;
            if (a) {
                m22229b("start job");
                this.f15718c.mo22225a(this);
                return;
            }
            m22229b("stop job");
            this.f15718c.mo22224b(this);
            return;
        }
        m22229b("requirementsAreMet is still " + a);
    }

    /* compiled from: RequirementsWatcher.java */
    /* renamed from: com.google.android.exoplayer2.scheduler.a$b */
    /* loaded from: classes.dex */
    private class C2266b extends BroadcastReceiver {
        private C2266b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                RequirementsWatcher.m22229b(RequirementsWatcher.this + " received " + intent.getAction());
                RequirementsWatcher.this.m22231a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RequirementsWatcher.java */
    @RequiresApi(api = 21)
    /* renamed from: com.google.android.exoplayer2.scheduler.a$a */
    /* loaded from: classes.dex */
    public final class C2265a extends ConnectivityManager.NetworkCallback {
        private C2265a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            RequirementsWatcher.m22229b(RequirementsWatcher.this + " NetworkCallback.onAvailable");
            RequirementsWatcher.this.m22231a(false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            RequirementsWatcher.m22229b(RequirementsWatcher.this + " NetworkCallback.onLost");
            RequirementsWatcher.this.m22231a(false);
        }
    }
}
