package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.bumptech.glide.manager.AbstractC3838c;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
final class C3841e implements AbstractC3838c {

    /* renamed from: a */
    private final Context f14708a;

    /* renamed from: b */
    final AbstractC3838c.AbstractC3839a f14709b;

    /* renamed from: c */
    boolean f14710c;

    /* renamed from: d */
    private boolean f14711d;

    /* renamed from: e */
    private final BroadcastReceiver f14712e = new C3842a();

    /* renamed from: com.bumptech.glide.manager.e$a */
    /* loaded from: classes.dex */
    class C3842a extends BroadcastReceiver {
        C3842a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C3841e c3841e = C3841e.this;
            boolean z = c3841e.f14710c;
            c3841e.f14710c = c3841e.mo13508f(context);
            if (z != C3841e.this.f14710c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + C3841e.this.f14710c);
                }
                C3841e c3841e2 = C3841e.this;
                c3841e2.f14709b.mo12937a(c3841e2.f14710c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3841e(Context context, AbstractC3838c.AbstractC3839a abstractC3839a) {
        this.f14708a = context.getApplicationContext();
        this.f14709b = abstractC3839a;
    }

    /* renamed from: h */
    private void m16979h() {
        if (this.f14711d) {
            return;
        }
        this.f14710c = mo13508f(this.f14708a);
        try {
            this.f14708a.registerReceiver(this.f14712e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f14711d = true;
        } catch (SecurityException e) {
            if (!Log.isLoggable("ConnectivityMonitor", 5)) {
                return;
            }
            Log.w("ConnectivityMonitor", "Failed to register", e);
        }
    }

    /* renamed from: m */
    private void m16980m() {
        if (!this.f14711d) {
            return;
        }
        this.f14708a.unregisterReceiver(this.f14712e);
        this.f14711d = false;
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: a */
    public void mo12913a() {
        m16979h();
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: b */
    public void mo12914b() {
        m16980m();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: f */
    boolean mo13508f(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C3938j.m17439d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    public void onDestroy() {
    }
}
