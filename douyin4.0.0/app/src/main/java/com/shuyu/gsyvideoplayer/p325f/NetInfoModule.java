package com.shuyu.gsyvideoplayer.p325f;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.core.net.ConnectivityManagerCompat;

/* renamed from: com.shuyu.gsyvideoplayer.f.k */
/* loaded from: classes2.dex */
public class NetInfoModule {

    /* renamed from: a */
    private static final String f33894a = "NONE";

    /* renamed from: b */
    private static final String f33895b = "UNKNOWN";

    /* renamed from: c */
    private static final String f33896c = "To use NetInfo on Android, add the following to your AndroidManifest.xml:\n<uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" />";

    /* renamed from: d */
    private static final String f33897d = "E_MISSING_PERMISSION";

    /* renamed from: e */
    private final ConnectivityManager f33898e;

    /* renamed from: g */
    private AbstractC6744b f33900g;

    /* renamed from: i */
    private Context f33902i;

    /* renamed from: h */
    private String f33901h = "";

    /* renamed from: j */
    private boolean f33903j = false;

    /* renamed from: f */
    private final C6743a f33899f = new C6743a();

    /* compiled from: NetInfoModule.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.k$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6744b {
        /* renamed from: a */
        void mo4311a(String str);
    }

    /* renamed from: c */
    public void m5278c() {
    }

    public NetInfoModule(Context context, AbstractC6744b bVar) {
        this.f33902i = context;
        this.f33898e = (ConnectivityManager) context.getSystemService("connectivity");
        this.f33900g = bVar;
    }

    /* renamed from: a */
    public void m5281a() {
        m5274g();
    }

    /* renamed from: b */
    public void m5279b() {
        m5273h();
    }

    /* renamed from: d */
    public String m5277d() {
        return this.f33903j ? f33897d : this.f33901h;
    }

    /* renamed from: e */
    public boolean m5276e() {
        if (this.f33903j) {
            return false;
        }
        return ConnectivityManagerCompat.m39324a(this.f33898e);
    }

    /* renamed from: g */
    private void m5274g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.f33902i.registerReceiver(this.f33899f, intentFilter);
        this.f33899f.m5269a(true);
    }

    /* renamed from: h */
    private void m5273h() {
        if (this.f33899f.m5270a()) {
            this.f33902i.unregisterReceiver(this.f33899f);
            this.f33899f.m5269a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m5272i() {
        String f = m5275f();
        if (!f.equalsIgnoreCase(this.f33901h)) {
            this.f33901h = f;
            m5271j();
        }
    }

    /* renamed from: f */
    public String m5275f() {
        try {
            NetworkInfo activeNetworkInfo = this.f33898e.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return ConnectivityManager.isNetworkTypeValid(activeNetworkInfo.getType()) ? activeNetworkInfo.getTypeName().toUpperCase() : f33895b;
            }
            return f33894a;
        } catch (SecurityException unused) {
            this.f33903j = true;
            return f33895b;
        }
    }

    /* renamed from: j */
    private void m5271j() {
        AbstractC6744b bVar = this.f33900g;
        if (bVar != null) {
            bVar.mo4311a(this.f33901h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NetInfoModule.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.k$a */
    /* loaded from: classes2.dex */
    public class C6743a extends BroadcastReceiver {

        /* renamed from: b */
        private boolean f33905b;

        private C6743a() {
            this.f33905b = false;
        }

        /* renamed from: a */
        public void m5269a(boolean z) {
            this.f33905b = z;
        }

        /* renamed from: a */
        public boolean m5270a() {
            return this.f33905b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                NetInfoModule.this.m5272i();
            }
        }
    }
}
