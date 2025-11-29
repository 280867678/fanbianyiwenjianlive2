package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.google.android.exoplayer2.util.C2493ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Requirements {

    /* renamed from: a */
    public static final int f15705a = 0;

    /* renamed from: b */
    public static final int f15706b = 1;

    /* renamed from: c */
    public static final int f15707c = 2;

    /* renamed from: d */
    public static final int f15708d = 3;

    /* renamed from: e */
    public static final int f15709e = 4;

    /* renamed from: f */
    private static final int f15710f = 8;

    /* renamed from: g */
    private static final int f15711g = 16;

    /* renamed from: h */
    private static final int f15712h = 7;

    /* renamed from: i */
    private static final String f15713i = "Requirements";

    /* renamed from: j */
    private static final String[] f15714j = null;

    /* renamed from: k */
    private final int f15715k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NetworkType {
    }

    /* renamed from: a */
    private static void m22241a(String str) {
    }

    public Requirements(int i, boolean z, boolean z2) {
        this(i | (z ? 16 : 0) | (z2 ? 8 : 0));
    }

    public Requirements(int i) {
        this.f15715k = i;
    }

    /* renamed from: a */
    public int m22245a() {
        return this.f15715k & 7;
    }

    /* renamed from: b */
    public boolean m22240b() {
        return (this.f15715k & 16) != 0;
    }

    /* renamed from: c */
    public boolean m22238c() {
        return (this.f15715k & 8) != 0;
    }

    /* renamed from: a */
    public boolean m22244a(Context context) {
        return m22239b(context) && m22237c(context) && m22235d(context);
    }

    /* renamed from: d */
    public int m22236d() {
        return this.f15715k;
    }

    /* renamed from: b */
    private boolean m22239b(Context context) {
        int a = m22245a();
        if (a == 0) {
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            m22241a("No network info or no connection.");
            return false;
        } else if (!m22243a(connectivityManager)) {
            return false;
        } else {
            if (a == 1) {
                return true;
            }
            if (a == 3) {
                boolean isRoaming = activeNetworkInfo.isRoaming();
                m22241a("Roaming: " + isRoaming);
                return !isRoaming;
            }
            boolean a2 = m22242a(connectivityManager, activeNetworkInfo);
            m22241a("Metered network: " + a2);
            if (a == 2) {
                return !a2;
            }
            if (a == 4) {
                return a2;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: c */
    private boolean m22237c(Context context) {
        if (!m22240b()) {
            return true;
        }
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: d */
    private boolean m22235d(Context context) {
        if (!m22238c()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (C2493ab.f18334a >= 23) {
            return !powerManager.isDeviceIdleMode();
        }
        if (C2493ab.f18334a >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m22243a(ConnectivityManager connectivityManager) {
        if (C2493ab.f18334a < 23) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z = false;
        if (activeNetwork == null) {
            m22241a("No active network.");
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
            z = true;
        }
        m22241a("Network capability validated: " + z);
        return !z;
    }

    /* renamed from: a */
    private static boolean m22242a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (C2493ab.f18334a >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }

    public String toString() {
        return super.toString();
    }
}
