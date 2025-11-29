package com.shuyu.gsyvideoplayer.p296f;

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
    private static final String f30261a = "NONE";

    /* renamed from: b */
    private static final String f30262b = "UNKNOWN";

    /* renamed from: c */
    private static final String f30263c = "To use NetInfo on Android, add the following to your AndroidManifest.xml:\n<uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" />";

    /* renamed from: d */
    private static final String f30264d = "E_MISSING_PERMISSION";

    /* renamed from: e */
    private final ConnectivityManager f30265e;

    /* renamed from: g */
    private AbstractC5672b f30267g;

    /* renamed from: i */
    private Context f30269i;

    /* renamed from: h */
    private String f30268h = "";

    /* renamed from: j */
    private boolean f30270j = false;

    /* renamed from: f */
    private final C5671a f30266f = new C5671a();

    /* compiled from: NetInfoModule.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.k$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5672b {
        /* renamed from: a */
        void mo4384a(String str);
    }

    /* renamed from: c */
    public void m5357c() {
    }

    public NetInfoModule(Context context, AbstractC5672b bVar) {
        this.f30269i = context;
        this.f30265e = (ConnectivityManager) context.getSystemService("connectivity");
        this.f30267g = bVar;
    }

    /* renamed from: a */
    public void m5360a() {
        m5353g();
    }

    /* renamed from: b */
    public void m5358b() {
        m5352h();
    }

    /* renamed from: d */
    public String m5356d() {
        return this.f30270j ? f30264d : this.f30268h;
    }

    /* renamed from: e */
    public boolean m5355e() {
        if (this.f30270j) {
            return false;
        }
        return ConnectivityManagerCompat.m35550a(this.f30265e);
    }

    /* renamed from: g */
    private void m5353g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.f30269i.registerReceiver(this.f30266f, intentFilter);
        this.f30266f.m5348a(true);
    }

    /* renamed from: h */
    private void m5352h() {
        if (this.f30266f.m5349a()) {
            this.f30269i.unregisterReceiver(this.f30266f);
            this.f30266f.m5348a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m5351i() {
        String f = m5354f();
        if (!f.equalsIgnoreCase(this.f30268h)) {
            this.f30268h = f;
            m5350j();
        }
    }

    /* renamed from: f */
    public String m5354f() {
        try {
            NetworkInfo activeNetworkInfo = this.f30265e.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return ConnectivityManager.isNetworkTypeValid(activeNetworkInfo.getType()) ? activeNetworkInfo.getTypeName().toUpperCase() : f30262b;
            }
            return f30261a;
        } catch (SecurityException unused) {
            this.f30270j = true;
            return f30262b;
        }
    }

    /* renamed from: j */
    private void m5350j() {
        AbstractC5672b bVar = this.f30267g;
        if (bVar != null) {
            bVar.mo4384a(this.f30268h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NetInfoModule.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.k$a */
    /* loaded from: classes2.dex */
    public class C5671a extends BroadcastReceiver {

        /* renamed from: b */
        private boolean f30272b;

        private C5671a() {
            this.f30272b = false;
        }

        /* renamed from: a */
        public void m5348a(boolean z) {
            this.f30272b = z;
        }

        /* renamed from: a */
        public boolean m5349a() {
            return this.f30272b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                NetInfoModule.this.m5351i();
            }
        }
    }
}
