package androidx.work.impl.p063a.p065b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.Logger;
import androidx.work.impl.p063a.NetworkState;
import androidx.work.impl.utils.p069b.AbstractC1391a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.e */
/* loaded from: classes.dex */
public class NetworkStateTracker extends ConstraintTracker<NetworkState> {

    /* renamed from: a */
    static final String f9532a = Logger.m34417a("NetworkStateTracker");

    /* renamed from: e */
    private final ConnectivityManager f9533e = (ConnectivityManager) this.f9526c.getSystemService("connectivity");
    @RequiresApi(24)

    /* renamed from: f */
    private C1310b f9534f;

    /* renamed from: g */
    private C1309a f9535g;

    public NetworkStateTracker(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        super(context, aVar);
        if (m34802f()) {
            this.f9534f = new C1310b();
        } else {
            this.f9535g = new C1309a();
        }
    }

    /* renamed from: a */
    public NetworkState mo34797c() {
        return m34805b();
    }

    @Override // androidx.work.impl.p063a.p065b.ConstraintTracker
    /* renamed from: d */
    public void mo34804d() {
        if (m34802f()) {
            try {
                Logger.m34419a().mo34415b(f9532a, "Registering network callback", new Throwable[0]);
                this.f9533e.registerDefaultNetworkCallback(this.f9534f);
            } catch (IllegalArgumentException | SecurityException e) {
                Logger.m34419a().mo34412e(f9532a, "Received exception while registering network callback", e);
            }
        } else {
            Logger.m34419a().mo34415b(f9532a, "Registering broadcast receiver", new Throwable[0]);
            this.f9526c.registerReceiver(this.f9535g, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    @Override // androidx.work.impl.p063a.p065b.ConstraintTracker
    /* renamed from: e */
    public void mo34803e() {
        if (m34802f()) {
            try {
                Logger.m34419a().mo34415b(f9532a, "Unregistering network callback", new Throwable[0]);
                this.f9533e.unregisterNetworkCallback(this.f9534f);
            } catch (IllegalArgumentException | SecurityException e) {
                Logger.m34419a().mo34412e(f9532a, "Received exception while unregistering network callback", e);
            }
        } else {
            Logger.m34419a().mo34415b(f9532a, "Unregistering broadcast receiver", new Throwable[0]);
            this.f9526c.unregisterReceiver(this.f9535g);
        }
    }

    /* renamed from: f */
    private static boolean m34802f() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: b */
    NetworkState m34805b() {
        NetworkInfo activeNetworkInfo = this.f9533e.getActiveNetworkInfo();
        boolean z = true;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean g = m34801g();
        boolean a = ConnectivityManagerCompat.m39324a(this.f9533e);
        if (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) {
            z = false;
        }
        return new NetworkState(z2, g, a, z);
    }

    /* renamed from: g */
    private boolean m34801g() {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        NetworkCapabilities networkCapabilities = this.f9533e.getNetworkCapabilities(this.f9533e.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(16);
    }

    /* compiled from: NetworkStateTracker.java */
    @RequiresApi(24)
    /* renamed from: androidx.work.impl.a.b.e$b */
    /* loaded from: classes.dex */
    private class C1310b extends ConnectivityManager.NetworkCallback {
        C1310b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            Logger.m34419a().mo34415b(NetworkStateTracker.f9532a, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            NetworkStateTracker eVar = NetworkStateTracker.this;
            eVar.m34808a((NetworkStateTracker) eVar.m34805b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            Logger.m34419a().mo34415b(NetworkStateTracker.f9532a, "Network connection lost", new Throwable[0]);
            NetworkStateTracker eVar = NetworkStateTracker.this;
            eVar.m34808a((NetworkStateTracker) eVar.m34805b());
        }
    }

    /* compiled from: NetworkStateTracker.java */
    /* renamed from: androidx.work.impl.a.b.e$a */
    /* loaded from: classes.dex */
    private class C1309a extends BroadcastReceiver {
        C1309a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Logger.m34419a().mo34415b(NetworkStateTracker.f9532a, "Network broadcast received", new Throwable[0]);
                NetworkStateTracker eVar = NetworkStateTracker.this;
                eVar.m34808a((NetworkStateTracker) eVar.m34805b());
            }
        }
    }
}
