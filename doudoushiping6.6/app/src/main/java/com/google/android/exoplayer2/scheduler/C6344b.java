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
import android.support.annotation.AbstractC0213ak;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.scheduler.b */
/* loaded from: classes4.dex */
public final class C6344b {

    /* renamed from: a */
    private static final String f19865a = "RequirementsWatcher";

    /* renamed from: b */
    private final Context f19866b;

    /* renamed from: c */
    private final AbstractC6348c f19867c;

    /* renamed from: d */
    private final C6342a f19868d;

    /* renamed from: e */
    private C6347b f19869e;

    /* renamed from: f */
    private boolean f19870f;

    /* renamed from: g */
    private C6346a f19871g;

    /* renamed from: com.google.android.exoplayer2.scheduler.b$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6348c {
        /* renamed from: a */
        void mo49649a(C6344b bVar);

        /* renamed from: b */
        void mo49648b(C6344b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m49653b(String str) {
    }

    public C6344b(Context context, AbstractC6348c cVar, C6342a aVar) {
        this.f19868d = aVar;
        this.f19867c = cVar;
        this.f19866b = context.getApplicationContext();
        m49653b(this + " created");
    }

    /* renamed from: a */
    public void m49658a() {
        C6808a.m47828a(Looper.myLooper());
        m49655a(true);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f19868d.m49669a() != 0) {
            if (C6812ad.f22479a >= 23) {
                m49651d();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f19868d.m49664b()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f19868d.m49662c()) {
            if (C6812ad.f22479a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        this.f19869e = new C6347b();
        this.f19866b.registerReceiver(this.f19869e, intentFilter, null, new Handler());
        m49653b(this + " started");
    }

    /* renamed from: b */
    public void m49654b() {
        this.f19866b.unregisterReceiver(this.f19869e);
        this.f19869e = null;
        if (this.f19871g != null) {
            m49650e();
        }
        m49653b(this + " stopped");
    }

    /* renamed from: c */
    public C6342a m49652c() {
        return this.f19868d;
    }

    public String toString() {
        return super.toString();
    }

    @TargetApi(23)
    /* renamed from: d */
    private void m49651d() {
        NetworkRequest build = new NetworkRequest.Builder().addCapability(16).build();
        this.f19871g = new C6346a();
        ((ConnectivityManager) this.f19866b.getSystemService("connectivity")).registerNetworkCallback(build, this.f19871g);
    }

    /* renamed from: e */
    private void m49650e() {
        if (C6812ad.f22479a >= 21) {
            ((ConnectivityManager) this.f19866b.getSystemService("connectivity")).unregisterNetworkCallback(this.f19871g);
            this.f19871g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m49655a(boolean z) {
        boolean a = this.f19868d.m49668a(this.f19866b);
        if (z || a != this.f19870f) {
            this.f19870f = a;
            if (a) {
                m49653b("start job");
                this.f19867c.mo49649a(this);
                return;
            }
            m49653b("stop job");
            this.f19867c.mo49648b(this);
            return;
        }
        m49653b("requirementsAreMet is still " + a);
    }

    /* renamed from: com.google.android.exoplayer2.scheduler.b$b */
    /* loaded from: classes4.dex */
    private class C6347b extends BroadcastReceiver {
        private C6347b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                C6344b.m49653b(C6344b.this + " received " + intent.getAction());
                C6344b.this.m49655a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0213ak(m72228b = 21)
    /* renamed from: com.google.android.exoplayer2.scheduler.b$a */
    /* loaded from: classes4.dex */
    public final class C6346a extends ConnectivityManager.NetworkCallback {
        private C6346a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            C6344b.m49653b(C6344b.this + " NetworkCallback.onAvailable");
            C6344b.this.m49655a(false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            C6344b.m49653b(C6344b.this + " NetworkCallback.onLost");
            C6344b.this.m49655a(false);
        }
    }
}
