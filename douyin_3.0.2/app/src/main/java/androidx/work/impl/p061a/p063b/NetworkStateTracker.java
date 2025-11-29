package androidx.work.impl.p061a.p063b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.Logger;
import androidx.work.impl.p061a.NetworkState;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.e */
/* loaded from: classes.dex */
public class NetworkStateTracker extends ConstraintTracker<NetworkState> {

    /* renamed from: a */
    static final String f8134a = Logger.m30898a("NetworkStateTracker");

    /* renamed from: b */
    private final ConnectivityManager f8135b = (ConnectivityManager) this.f8131c.getSystemService("connectivity");
    @RequiresApi(24)

    /* renamed from: d */
    private C1131b f8136d;

    /* renamed from: e */
    private C1130a f8137e;

    public NetworkStateTracker(Context context) {
        super(context);
        if (m30835f()) {
            this.f8136d = new C1131b();
        } else {
            this.f8137e = new C1130a();
        }
    }

    /* renamed from: a */
    public NetworkState mo30830c() {
        return m30838b();
    }

    @Override // androidx.work.impl.p061a.p063b.ConstraintTracker
    /* renamed from: d */
    public void mo30837d() {
        if (m30835f()) {
            Logger.m30900a().mo30896b(f8134a, "Registering network callback", new Throwable[0]);
            this.f8135b.registerDefaultNetworkCallback(this.f8136d);
            return;
        }
        Logger.m30900a().mo30896b(f8134a, "Registering broadcast receiver", new Throwable[0]);
        this.f8131c.registerReceiver(this.f8137e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // androidx.work.impl.p061a.p063b.ConstraintTracker
    /* renamed from: e */
    public void mo30836e() {
        if (m30835f()) {
            try {
                Logger.m30900a().mo30896b(f8134a, "Unregistering network callback", new Throwable[0]);
                this.f8135b.unregisterNetworkCallback(this.f8136d);
            } catch (IllegalArgumentException e) {
                Logger.m30900a().mo30893e(f8134a, "Received exception while unregistering network callback", e);
            }
        } else {
            Logger.m30900a().mo30896b(f8134a, "Unregistering broadcast receiver", new Throwable[0]);
            this.f8131c.unregisterReceiver(this.f8137e);
        }
    }

    /* renamed from: f */
    private static boolean m30835f() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: b */
    NetworkState m30838b() {
        NetworkInfo activeNetworkInfo = this.f8135b.getActiveNetworkInfo();
        boolean z = true;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean g = m30834g();
        boolean a = ConnectivityManagerCompat.m35550a(this.f8135b);
        if (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) {
            z = false;
        }
        return new NetworkState(z2, g, a, z);
    }

    /* renamed from: g */
    private boolean m30834g() {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        NetworkCapabilities networkCapabilities = this.f8135b.getNetworkCapabilities(this.f8135b.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(16);
    }

    /* compiled from: NetworkStateTracker.java */
    @RequiresApi(24)
    /* renamed from: androidx.work.impl.a.b.e$b */
    /* loaded from: classes.dex */
    private class C1131b extends ConnectivityManager.NetworkCallback {
        C1131b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Logger.m30900a().mo30896b(NetworkStateTracker.f8134a, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            NetworkStateTracker eVar = NetworkStateTracker.this;
            eVar.m30841a((NetworkStateTracker) eVar.m30838b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Logger.m30900a().mo30896b(NetworkStateTracker.f8134a, "Network connection lost", new Throwable[0]);
            NetworkStateTracker eVar = NetworkStateTracker.this;
            eVar.m30841a((NetworkStateTracker) eVar.m30838b());
        }
    }

    /* compiled from: NetworkStateTracker.java */
    /* renamed from: androidx.work.impl.a.b.e$a */
    /* loaded from: classes.dex */
    private class C1130a extends BroadcastReceiver {
        C1130a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Logger.m30900a().mo30896b(NetworkStateTracker.f8134a, "Network broadcast received", new Throwable[0]);
                NetworkStateTracker eVar = NetworkStateTracker.this;
                eVar.m30841a((NetworkStateTracker) eVar.m30838b());
            }
        }
    }
}
