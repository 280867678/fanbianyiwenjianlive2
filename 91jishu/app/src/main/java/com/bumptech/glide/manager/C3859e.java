package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.bumptech.glide.manager.AbstractC3856c;
import com.bumptech.glide.p295t.C3956j;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
final class C3859e implements AbstractC3856c {

    /* renamed from: a */
    private final Context f14714a;

    /* renamed from: b */
    final AbstractC3856c.AbstractC3857a f14715b;

    /* renamed from: c */
    boolean f14716c;

    /* renamed from: d */
    private boolean f14717d;

    /* renamed from: e */
    private final BroadcastReceiver f14718e = new C3860a();

    /* renamed from: com.bumptech.glide.manager.e$a */
    /* loaded from: classes.dex */
    class C3860a extends BroadcastReceiver {
        C3860a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C3859e c3859e = C3859e.this;
            boolean z = c3859e.f14716c;
            c3859e.f14716c = c3859e.m13310f(context);
            if (z != C3859e.this.f14716c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + C3859e.this.f14716c);
                }
                C3859e c3859e2 = C3859e.this;
                c3859e2.f14715b.mo13311a(c3859e2.f14716c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3859e(Context context, AbstractC3856c.AbstractC3857a abstractC3857a) {
        this.f14714a = context.getApplicationContext();
        this.f14715b = abstractC3857a;
    }

    /* renamed from: h */
    private void m13309h() {
        if (this.f14717d) {
            return;
        }
        this.f14716c = m13310f(this.f14714a);
        try {
            this.f14714a.registerReceiver(this.f14718e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f14717d = true;
        } catch (SecurityException e) {
            if (!Log.isLoggable("ConnectivityMonitor", 5)) {
                return;
            }
            Log.w("ConnectivityMonitor", "Failed to register", e);
        }
    }

    /* renamed from: m */
    private void m13308m() {
        if (!this.f14717d) {
            return;
        }
        this.f14714a.unregisterReceiver(this.f14718e);
        this.f14717d = false;
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: a */
    public void mo13042a() {
        m13309h();
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: b */
    public void mo13041b() {
        m13308m();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: f */
    boolean m13310f(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C3956j.m12961d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    public void onDestroy() {
    }
}
