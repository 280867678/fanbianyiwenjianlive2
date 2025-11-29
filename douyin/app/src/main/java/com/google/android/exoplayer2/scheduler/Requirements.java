package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.google.android.exoplayer2.util.b0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Requirements {

    /* renamed from: b  reason: collision with root package name */
    public static final int f5048b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f5049c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f5050d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private static final int g = 8;
    private static final int h = 16;
    private static final int i = 7;
    private static final String j = "Requirements";
    private static final String[] k = null;

    /* renamed from: a  reason: collision with root package name */
    private final int f5051a;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NetworkType {
    }

    public Requirements(int i2, boolean z, boolean z2) {
        this(i2 | (z ? 16 : 0) | (z2 ? 8 : 0));
    }

    private static void a(String str) {
    }

    public int a() {
        return this.f5051a & 7;
    }

    public int b() {
        return this.f5051a;
    }

    public boolean c() {
        return (this.f5051a & 16) != 0;
    }

    public boolean d() {
        return (this.f5051a & 8) != 0;
    }

    public String toString() {
        return super.toString();
    }

    public Requirements(int i2) {
        this.f5051a = i2;
    }

    private boolean b(Context context) {
        if (!c()) {
            return true;
        }
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean c(Context context) {
        if (!d()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        int i2 = b0.f5637a;
        if (i2 >= 23) {
            if (!powerManager.isDeviceIdleMode()) {
                return true;
            }
        } else if (i2 >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    private boolean d(Context context) {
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

    public boolean a(Context context) {
        return d(context) && b(context) && c(context);
    }

    private static boolean a(ConnectivityManager connectivityManager) {
        if (b0.f5637a < 23) {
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
        if (b0.f5637a >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }
}
