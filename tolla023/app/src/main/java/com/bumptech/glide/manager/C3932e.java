package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.bumptech.glide.manager.AbstractC3929c;
import com.bumptech.glide.p300t.C4029j;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
final class C3932e implements AbstractC3929c {

    /* renamed from: a */
    private final Context f14887a;

    /* renamed from: b */
    final AbstractC3929c.AbstractC3930a f14888b;

    /* renamed from: c */
    boolean f14889c;

    /* renamed from: d */
    private boolean f14890d;

    /* renamed from: e */
    private final BroadcastReceiver f14891e = new C3933a();

    /* renamed from: com.bumptech.glide.manager.e$a */
    /* loaded from: classes.dex */
    class C3933a extends BroadcastReceiver {
        C3933a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C3932e c3932e = C3932e.this;
            boolean z = c3932e.f14889c;
            c3932e.f14889c = c3932e.m14221f(context);
            if (z != C3932e.this.f14889c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + C3932e.this.f14889c);
                }
                C3932e c3932e2 = C3932e.this;
                c3932e2.f14888b.mo14222a(c3932e2.f14889c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3932e(Context context, AbstractC3929c.AbstractC3930a abstractC3930a) {
        this.f14887a = context.getApplicationContext();
        this.f14888b = abstractC3930a;
    }

    /* renamed from: h */
    private void m14220h() {
        if (this.f14890d) {
            return;
        }
        this.f14889c = m14221f(this.f14887a);
        try {
            this.f14887a.registerReceiver(this.f14891e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f14890d = true;
        } catch (SecurityException e) {
            if (!Log.isLoggable("ConnectivityMonitor", 5)) {
                return;
            }
            Log.w("ConnectivityMonitor", "Failed to register", e);
        }
    }

    /* renamed from: m */
    private void m14219m() {
        if (!this.f14890d) {
            return;
        }
        this.f14887a.unregisterReceiver(this.f14891e);
        this.f14890d = false;
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: a */
    public void mo13953a() {
        m14219m();
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: b */
    public void mo13952b() {
        m14220h();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: f */
    boolean m14221f(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C4029j.m13872d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    public void onDestroy() {
    }
}
