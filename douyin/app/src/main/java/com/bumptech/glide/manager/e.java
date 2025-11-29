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
import com.bumptech.glide.manager.c;
import com.bumptech.glide.util.k;

/* compiled from: DefaultConnectivityMonitor.java */
/* loaded from: classes.dex */
final class e implements c {
    private static final String t0 = "ConnectivityMonitor";
    private final Context o0;
    final c.a p0;
    boolean q0;
    private boolean r0;
    private final BroadcastReceiver s0 = new a();

    /* compiled from: DefaultConnectivityMonitor.java */
    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context context, Intent intent) {
            e eVar = e.this;
            boolean z = eVar.q0;
            eVar.q0 = eVar.a(context);
            if (z != e.this.q0) {
                if (Log.isLoggable(e.t0, 3)) {
                    Log.d(e.t0, "connectivity changed, isConnected: " + e.this.q0);
                }
                e eVar2 = e.this;
                eVar2.p0.a(eVar2.q0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@NonNull Context context, @NonNull c.a aVar) {
        this.o0 = context.getApplicationContext();
        this.p0 = aVar;
    }

    private void b() {
        if (!this.r0) {
            this.q0 = a(this.o0);
            try {
                this.o0.registerReceiver(this.s0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.r0 = true;
            } catch (SecurityException e) {
                if (Log.isLoggable(t0, 5)) {
                    Log.w(t0, "Failed to register", e);
                }
            }
        }
    }

    private void c() {
        if (this.r0) {
            this.o0.unregisterReceiver(this.s0);
            this.r0 = false;
        }
    }

    @Override // com.bumptech.glide.manager.i
    public void a() {
    }

    @SuppressLint({"MissingPermission"})
    boolean a(@NonNull Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) k.a((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable(t0, 5)) {
                Log.w(t0, "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
        b();
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
        c();
    }
}
