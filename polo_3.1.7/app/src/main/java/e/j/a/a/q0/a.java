package e.j.a.a.q0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import e.j.a.a.w0.i0;

/* compiled from: Requirements.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f9825a;

    public a(int i2, boolean z, boolean z2) {
        this(i2 | (z ? 16 : 0) | (z2 ? 8 : 0));
    }

    public static void a(String str) {
    }

    public int a() {
        return this.f9825a & 7;
    }

    public boolean b() {
        return (this.f9825a & 16) != 0;
    }

    public boolean c() {
        return (this.f9825a & 8) != 0;
    }

    public boolean d(Context context) {
        return c(context) && a(context) && b(context);
    }

    public String toString() {
        return super.toString();
    }

    public a(int i2) {
        this.f9825a = i2;
    }

    public final boolean a(Context context) {
        if (!b()) {
            return true;
        }
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    public final boolean b(Context context) {
        if (!c()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        int i2 = i0.f10860a;
        if (i2 >= 23) {
            return powerManager.isDeviceIdleMode();
        }
        if (i2 >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    public final boolean c(Context context) {
        int a2 = a();
        if (a2 == 0) {
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            a("No network info or no connection.");
            return false;
        } else if (!a(connectivityManager)) {
            return false;
        } else {
            if (a2 == 1) {
                return true;
            }
            if (a2 == 3) {
                boolean isRoaming = activeNetworkInfo.isRoaming();
                a("Roaming: " + isRoaming);
                return !isRoaming;
            }
            boolean a3 = a(connectivityManager, activeNetworkInfo);
            a("Metered network: " + a3);
            if (a2 == 2) {
                return !a3;
            }
            if (a2 == 4) {
                return a3;
            }
            throw new IllegalStateException();
        }
    }

    public static boolean a(ConnectivityManager connectivityManager) {
        if (i0.f10860a < 23) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z = false;
        if (activeNetwork == null) {
            a("No active network.");
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
            z = true;
        }
        a("Network capability validated: " + z);
        return !z;
    }

    public static boolean a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (i0.f10860a >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }
}
