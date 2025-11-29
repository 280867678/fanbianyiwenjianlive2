package androidx.work.impl.m.g;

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
import androidx.work.j;

/* compiled from: NetworkStateTracker.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class e extends d<androidx.work.impl.m.b> {
    static final String j = j.a("NetworkStateTracker");
    private final ConnectivityManager g = (ConnectivityManager) this.f2263b.getSystemService("connectivity");
    @RequiresApi(24)
    private b h;
    private a i;

    /* compiled from: NetworkStateTracker.java */
    /* loaded from: classes.dex */
    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                j.a().a(e.j, "Network broadcast received", new Throwable[0]);
                e eVar = e.this;
                eVar.a((e) eVar.d());
            }
        }
    }

    /* compiled from: NetworkStateTracker.java */
    @RequiresApi(24)
    /* loaded from: classes.dex */
    private class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            j.a().a(e.j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            e eVar = e.this;
            eVar.a((e) eVar.d());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            j.a().a(e.j, "Network connection lost", new Throwable[0]);
            e eVar = e.this;
            eVar.a((e) eVar.d());
        }
    }

    public e(@NonNull Context context, @NonNull androidx.work.impl.utils.t.a aVar) {
        super(context, aVar);
        if (f()) {
            this.h = new b();
        } else {
            this.i = new a();
        }
    }

    private boolean e() {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        NetworkCapabilities networkCapabilities = this.g.getNetworkCapabilities(this.g.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(16);
    }

    private static boolean f() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Override // androidx.work.impl.m.g.d
    public void b() {
        if (f()) {
            try {
                j.a().a(j, "Registering network callback", new Throwable[0]);
                this.g.registerDefaultNetworkCallback(this.h);
            } catch (IllegalArgumentException | SecurityException e) {
                j.a().b(j, "Received exception while registering network callback", e);
            }
        } else {
            j.a().a(j, "Registering broadcast receiver", new Throwable[0]);
            this.f2263b.registerReceiver(this.i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    @Override // androidx.work.impl.m.g.d
    public void c() {
        if (f()) {
            try {
                j.a().a(j, "Unregistering network callback", new Throwable[0]);
                this.g.unregisterNetworkCallback(this.h);
            } catch (IllegalArgumentException | SecurityException e) {
                j.a().b(j, "Received exception while unregistering network callback", e);
            }
        } else {
            j.a().a(j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f2263b.unregisterReceiver(this.i);
        }
    }

    androidx.work.impl.m.b d() {
        NetworkInfo activeNetworkInfo = this.g.getActiveNetworkInfo();
        boolean z = true;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean e = e();
        boolean b2 = ConnectivityManagerCompat.b(this.g);
        if (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) {
            z = false;
        }
        return new androidx.work.impl.m.b(z2, e, b2, z);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.work.impl.m.g.d
    public androidx.work.impl.m.b a() {
        return d();
    }
}
