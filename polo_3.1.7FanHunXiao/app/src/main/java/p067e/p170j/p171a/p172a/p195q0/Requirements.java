package p067e.p170j.p171a.p172a.p195q0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.q0.a */
/* loaded from: classes.dex */
public final class Requirements {

    /* renamed from: a */
    public final int f14862a;

    public Requirements(int i, boolean z, boolean z2) {
        this(i | (z ? 16 : 0) | (z2 ? 8 : 0));
    }

    /* renamed from: a */
    public static void m7684a(String str) {
    }

    /* renamed from: a */
    public int m7688a() {
        return this.f14862a & 7;
    }

    /* renamed from: b */
    public boolean m7683b() {
        return (this.f14862a & 16) != 0;
    }

    /* renamed from: c */
    public boolean m7681c() {
        return (this.f14862a & 8) != 0;
    }

    /* renamed from: d */
    public boolean m7679d(Context context) {
        return m7680c(context) && m7687a(context) && m7682b(context);
    }

    public String toString() {
        return super.toString();
    }

    public Requirements(int i) {
        this.f14862a = i;
    }

    /* renamed from: a */
    public final boolean m7687a(Context context) {
        if (!m7683b()) {
            return true;
        }
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: b */
    public final boolean m7682b(Context context) {
        if (!m7681c()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        int i = C4643i0.f16423a;
        if (i >= 23) {
            return powerManager.isDeviceIdleMode();
        }
        if (i >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m7680c(Context context) {
        int a = m7688a();
        if (a == 0) {
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            m7684a("No network info or no connection.");
            return false;
        } else if (!m7686a(connectivityManager)) {
            return false;
        } else {
            if (a == 1) {
                return true;
            }
            if (a == 3) {
                boolean isRoaming = activeNetworkInfo.isRoaming();
                m7684a("Roaming: " + isRoaming);
                return !isRoaming;
            }
            boolean a2 = m7685a(connectivityManager, activeNetworkInfo);
            m7684a("Metered network: " + a2);
            if (a == 2) {
                return !a2;
            }
            if (a == 4) {
                return a2;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public static boolean m7686a(ConnectivityManager connectivityManager) {
        if (C4643i0.f16423a < 23) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z = false;
        if (activeNetwork == null) {
            m7684a("No active network.");
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
            z = true;
        }
        m7684a("Network capability validated: " + z);
        return !z;
    }

    /* renamed from: a */
    public static boolean m7685a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (C4643i0.f16423a >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }
}
