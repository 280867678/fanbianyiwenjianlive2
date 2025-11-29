package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.support.v4.app.NotificationCompat;
import com.google.android.exoplayer2.util.a0;

/* compiled from: Requirements.java */
/* loaded from: classes.dex */
public final class a {
    private final int a;

    public a(int i) {
        this.a = i;
    }

    private static void a(String str) {
    }

    private boolean d(Context context) {
        int a = a();
        if (a == 0) {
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
            if (a == 1) {
                return true;
            }
            if (a == 3) {
                boolean isRoaming = activeNetworkInfo.isRoaming();
                a("Roaming: " + isRoaming);
                return !isRoaming;
            }
            boolean a2 = a(connectivityManager, activeNetworkInfo);
            a("Metered network: " + a2);
            if (a == 2) {
                return !a2;
            }
            if (a == 4) {
                return a2;
            }
            throw new IllegalStateException();
        }
    }

    public int a() {
        return this.a & 7;
    }

    public boolean b() {
        return (this.a & 16) != 0;
    }

    public boolean c() {
        return (this.a & 8) != 0;
    }

    public String toString() {
        return super.toString();
    }

    private boolean b(Context context) {
        if (!b()) {
            return true;
        }
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean c(Context context) {
        if (!c()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        int i = a0.a;
        if (i >= 23) {
            if (!powerManager.isDeviceIdleMode()) {
                return true;
            }
        } else if (i >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    public boolean a(Context context) {
        return d(context) && b(context) && c(context);
    }

    private static boolean a(ConnectivityManager connectivityManager) {
        if (a0.a < 23) {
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

    private static boolean a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (a0.a >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }
}
