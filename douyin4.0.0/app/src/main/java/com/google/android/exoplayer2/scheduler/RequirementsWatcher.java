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
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.scheduler.a */
/* loaded from: classes.dex */
public final class RequirementsWatcher {

    /* renamed from: a */
    private static final String f17742a = "RequirementsWatcher";

    /* renamed from: b */
    private final Context f17743b;

    /* renamed from: c */
    private final AbstractC2629c f17744c;

    /* renamed from: d */
    private final Requirements f17745d;

    /* renamed from: e */
    private C2628b f17746e;

    /* renamed from: f */
    private boolean f17747f;

    /* renamed from: g */
    private C2627a f17748g;

    /* compiled from: RequirementsWatcher.java */
    /* renamed from: com.google.android.exoplayer2.scheduler.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC2629c {
        /* renamed from: a */
        void mo24810a(RequirementsWatcher aVar);

        /* renamed from: b */
        void mo24809b(RequirementsWatcher aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m24814b(String str) {
    }

    public RequirementsWatcher(Context context, AbstractC2629c cVar, Requirements requirements) {
        this.f17745d = requirements;
        this.f17744c = cVar;
        this.f17743b = context.getApplicationContext();
        m24814b(this + " created");
    }

    /* renamed from: a */
    public void m24819a() {
        Assertions.m22991a(Looper.myLooper());
        m24816a(true);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f17745d.m24830a() != 0) {
            if (C2855ab.f20360a >= 23) {
                m24812d();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f17745d.m24825b()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f17745d.m24823c()) {
            if (C2855ab.f20360a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        this.f17746e = new C2628b();
        this.f17743b.registerReceiver(this.f17746e, intentFilter, null, new Handler());
        m24814b(this + " started");
    }

    /* renamed from: b */
    public void m24815b() {
        this.f17743b.unregisterReceiver(this.f17746e);
        this.f17746e = null;
        if (this.f17748g != null) {
            m24811e();
        }
        m24814b(this + " stopped");
    }

    /* renamed from: c */
    public Requirements m24813c() {
        return this.f17745d;
    }

    public String toString() {
        return super.toString();
    }

    @TargetApi(23)
    /* renamed from: d */
    private void m24812d() {
        NetworkRequest build = new NetworkRequest.Builder().addCapability(16).build();
        this.f17748g = new C2627a();
        ((ConnectivityManager) this.f17743b.getSystemService("connectivity")).registerNetworkCallback(build, this.f17748g);
    }

    /* renamed from: e */
    private void m24811e() {
        if (C2855ab.f20360a >= 21) {
            ((ConnectivityManager) this.f17743b.getSystemService("connectivity")).unregisterNetworkCallback(this.f17748g);
            this.f17748g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24816a(boolean z) {
        boolean a = this.f17745d.m24829a(this.f17743b);
        if (z || a != this.f17747f) {
            this.f17747f = a;
            if (a) {
                m24814b("start job");
                this.f17744c.mo24810a(this);
                return;
            }
            m24814b("stop job");
            this.f17744c.mo24809b(this);
            return;
        }
        m24814b("requirementsAreMet is still " + a);
    }

    /* compiled from: RequirementsWatcher.java */
    /* renamed from: com.google.android.exoplayer2.scheduler.a$b */
    /* loaded from: classes.dex */
    private class C2628b extends BroadcastReceiver {
        private C2628b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                RequirementsWatcher.m24814b(RequirementsWatcher.this + " received " + intent.getAction());
                RequirementsWatcher.this.m24816a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RequirementsWatcher.java */
    @RequiresApi(api = 21)
    /* renamed from: com.google.android.exoplayer2.scheduler.a$a */
    /* loaded from: classes.dex */
    public final class C2627a extends ConnectivityManager.NetworkCallback {
        private C2627a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            RequirementsWatcher.m24814b(RequirementsWatcher.this + " NetworkCallback.onAvailable");
            RequirementsWatcher.this.m24816a(false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            RequirementsWatcher.m24814b(RequirementsWatcher.this + " NetworkCallback.onLost");
            RequirementsWatcher.this.m24816a(false);
        }
    }
}
