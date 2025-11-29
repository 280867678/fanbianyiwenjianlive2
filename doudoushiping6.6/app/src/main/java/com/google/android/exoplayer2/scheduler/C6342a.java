package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.google.android.exoplayer2.util.C6812ad;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.scheduler.a */
/* loaded from: classes4.dex */
public final class C6342a {

    /* renamed from: a */
    public static final int f19854a = 0;

    /* renamed from: b */
    public static final int f19855b = 1;

    /* renamed from: c */
    public static final int f19856c = 2;

    /* renamed from: d */
    public static final int f19857d = 3;

    /* renamed from: e */
    public static final int f19858e = 4;

    /* renamed from: f */
    private static final int f19859f = 8;

    /* renamed from: g */
    private static final int f19860g = 16;

    /* renamed from: h */
    private static final int f19861h = 7;

    /* renamed from: i */
    private static final String f19862i = "Requirements";

    /* renamed from: j */
    private static final String[] f19863j = null;

    /* renamed from: k */
    private final int f19864k;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.scheduler.a$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6343a {
    }

    /* renamed from: a */
    private static void m49665a(String str) {
    }

    public C6342a(int i, boolean z, boolean z2) {
        this(i | (z ? 16 : 0) | (z2 ? 8 : 0));
    }

    public C6342a(int i) {
        this.f19864k = i;
    }

    /* renamed from: a */
    public int m49669a() {
        return this.f19864k & 7;
    }

    /* renamed from: b */
    public boolean m49664b() {
        return (this.f19864k & 16) != 0;
    }

    /* renamed from: c */
    public boolean m49662c() {
        return (this.f19864k & 8) != 0;
    }

    /* renamed from: a */
    public boolean m49668a(Context context) {
        return m49663b(context) && m49661c(context) && m49659d(context);
    }

    /* renamed from: d */
    public int m49660d() {
        return this.f19864k;
    }

    /* renamed from: b */
    private boolean m49663b(Context context) {
        int a = m49669a();
        if (a == 0) {
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            m49665a("No network info or no connection.");
            return false;
        } else if (!m49667a(connectivityManager)) {
            return false;
        } else {
            if (a == 1) {
                return true;
            }
            if (a == 3) {
                boolean isRoaming = activeNetworkInfo.isRoaming();
                m49665a("Roaming: " + isRoaming);
                return !isRoaming;
            }
            boolean a2 = m49666a(connectivityManager, activeNetworkInfo);
            m49665a("Metered network: " + a2);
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
    private boolean m49661c(Context context) {
        if (!m49664b()) {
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
    private boolean m49659d(Context context) {
        if (!m49662c()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (C6812ad.f22479a >= 23) {
            if (!powerManager.isDeviceIdleMode()) {
                return true;
            }
        } else if (C6812ad.f22479a >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m49667a(ConnectivityManager connectivityManager) {
        if (C6812ad.f22479a < 23) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z = false;
        if (activeNetwork == null) {
            m49665a("No active network.");
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
            z = true;
        }
        m49665a("Network capability validated: " + z);
        return !z;
    }

    /* renamed from: a */
    private static boolean m49666a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (C6812ad.f22479a >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }

    public String toString() {
        return super.toString();
    }
}
