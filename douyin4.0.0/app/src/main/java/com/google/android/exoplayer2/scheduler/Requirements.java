package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.google.android.exoplayer2.util.C2855ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Requirements {

    /* renamed from: a */
    public static final int f17731a = 0;

    /* renamed from: b */
    public static final int f17732b = 1;

    /* renamed from: c */
    public static final int f17733c = 2;

    /* renamed from: d */
    public static final int f17734d = 3;

    /* renamed from: e */
    public static final int f17735e = 4;

    /* renamed from: f */
    private static final int f17736f = 8;

    /* renamed from: g */
    private static final int f17737g = 16;

    /* renamed from: h */
    private static final int f17738h = 7;

    /* renamed from: i */
    private static final String f17739i = "Requirements";

    /* renamed from: j */
    private static final String[] f17740j = null;

    /* renamed from: k */
    private final int f17741k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NetworkType {
    }

    /* renamed from: a */
    private static void m24826a(String str) {
    }

    public Requirements(int i, boolean z, boolean z2) {
        this(i | (z ? 16 : 0) | (z2 ? 8 : 0));
    }

    public Requirements(int i) {
        this.f17741k = i;
    }

    /* renamed from: a */
    public int m24830a() {
        return this.f17741k & 7;
    }

    /* renamed from: b */
    public boolean m24825b() {
        return (this.f17741k & 16) != 0;
    }

    /* renamed from: c */
    public boolean m24823c() {
        return (this.f17741k & 8) != 0;
    }

    /* renamed from: a */
    public boolean m24829a(Context context) {
        return m24824b(context) && m24822c(context) && m24820d(context);
    }

    /* renamed from: d */
    public int m24821d() {
        return this.f17741k;
    }

    /* renamed from: b */
    private boolean m24824b(Context context) {
        int a = m24830a();
        if (a == 0) {
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            m24826a("No network info or no connection.");
            return false;
        } else if (!m24828a(connectivityManager)) {
            return false;
        } else {
            if (a == 1) {
                return true;
            }
            if (a == 3) {
                boolean isRoaming = activeNetworkInfo.isRoaming();
                m24826a("Roaming: " + isRoaming);
                return !isRoaming;
            }
            boolean a2 = m24827a(connectivityManager, activeNetworkInfo);
            m24826a("Metered network: " + a2);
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
    private boolean m24822c(Context context) {
        if (!m24825b()) {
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
    private boolean m24820d(Context context) {
        if (!m24823c()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (C2855ab.f20360a >= 23) {
            return !powerManager.isDeviceIdleMode();
        }
        if (C2855ab.f20360a >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m24828a(ConnectivityManager connectivityManager) {
        if (C2855ab.f20360a < 23) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z = false;
        if (activeNetwork == null) {
            m24826a("No active network.");
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
            z = true;
        }
        m24826a("Network capability validated: " + z);
        return !z;
    }

    /* renamed from: a */
    private static boolean m24827a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (C2855ab.f20360a >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }

    public String toString() {
        return super.toString();
    }
}
