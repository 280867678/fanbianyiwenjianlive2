package com.shuyu.gsyvideoplayer.k;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.core.net.ConnectivityManagerCompat;

/* compiled from: NetInfoModule.java */
/* loaded from: classes2.dex */
public class k {
    private static final String g = "NONE";
    private static final String h = "UNKNOWN";
    private static final String i = "To use NetInfo on Android, add the following to your AndroidManifest.xml:\n<uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" />";
    private static final String j = "E_MISSING_PERMISSION";

    /* renamed from: a  reason: collision with root package name */
    private final ConnectivityManager f9547a;

    /* renamed from: c  reason: collision with root package name */
    private c f9549c;
    private Context e;

    /* renamed from: d  reason: collision with root package name */
    private String f9550d = "";
    private boolean f = false;

    /* renamed from: b  reason: collision with root package name */
    private final b f9548b = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NetInfoModule.java */
    /* loaded from: classes2.dex */
    public class b extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private boolean f9551a;

        private b() {
            this.f9551a = false;
        }

        public void a(boolean z) {
            this.f9551a = z;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                k.this.j();
            }
        }

        public boolean a() {
            return this.f9551a;
        }
    }

    /* compiled from: NetInfoModule.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(String str);
    }

    public k(Context context, c cVar) {
        this.e = context;
        this.f9547a = (ConnectivityManager) context.getSystemService("connectivity");
        this.f9549c = cVar;
    }

    private void g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.e.registerReceiver(this.f9548b, intentFilter);
        this.f9548b.a(true);
    }

    private void h() {
        c cVar = this.f9549c;
        if (cVar != null) {
            cVar.a(this.f9550d);
        }
    }

    private void i() {
        if (this.f9548b.a()) {
            this.e.unregisterReceiver(this.f9548b);
            this.f9548b.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        String a2 = a();
        if (!a2.equalsIgnoreCase(this.f9550d)) {
            this.f9550d = a2;
            h();
        }
    }

    public String b() {
        return this.f ? j : this.f9550d;
    }

    public boolean c() {
        if (this.f) {
            return false;
        }
        return ConnectivityManagerCompat.b(this.f9547a);
    }

    public void d() {
    }

    public void e() {
        i();
    }

    public void f() {
        g();
    }

    public String a() {
        String str = h;
        try {
            NetworkInfo activeNetworkInfo = this.f9547a.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (!ConnectivityManager.isNetworkTypeValid(activeNetworkInfo.getType())) {
                    return str;
                }
                str = activeNetworkInfo.getTypeName().toUpperCase();
                return str;
            }
            return g;
        } catch (SecurityException unused) {
            this.f = true;
            return str;
        }
    }
}
