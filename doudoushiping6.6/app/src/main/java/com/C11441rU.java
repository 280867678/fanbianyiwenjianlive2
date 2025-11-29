package com;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* compiled from: ۢۢۖۢۢۖۢۖۖۢۢۢۖۢۖۖۖۢۖۖۖۖۖۢۖۖۢۖۖۢ */
/* renamed from: com.rU */
/* loaded from: classes6.dex */
public final class C11441rU implements AbstractC3474bO {

    /* renamed from: a */
    public final Context f39164a;

    /* renamed from: b */
    public final AbstractC11270pm f39165b;

    /* renamed from: c */
    public boolean f39166c;

    /* renamed from: d */
    public boolean f39167d;

    /* renamed from: e */
    public final BroadcastReceiver f39168e = new C11440rT(this);

    public C11441rU(Context context, AbstractC11270pm pmVar) {
        this.f39164a = context.getApplicationContext();
        this.f39165b = pmVar;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public boolean m33553a(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        C11458rl.m33503a(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
            return true;
        }
    }

    @Override // com.AbstractC2396aP
    /* renamed from: b */
    public void mo33552b() {
        if (this.f39167d) {
            this.f39164a.unregisterReceiver(this.f39168e);
            this.f39167d = false;
        }
    }

    @Override // com.AbstractC2396aP
    /* renamed from: d */
    public void mo33551d() {
    }

    @Override // com.AbstractC2396aP
    /* renamed from: a */
    public void mo33554a() {
        if (!this.f39167d) {
            this.f39166c = m33553a(this.f39164a);
            try {
                this.f39164a.registerReceiver(this.f39168e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f39167d = true;
            } catch (SecurityException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
            }
        }
    }
}
