package com.danikula.videocache.p155g;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;

/* renamed from: com.danikula.videocache.g.b */
/* loaded from: classes2.dex */
public class C4450b {

    /* renamed from: a */
    public static final int f12974a = 1;

    /* renamed from: b */
    public static final int f12975b = 4;

    /* renamed from: c */
    public static final int f12976c = 3;

    /* renamed from: d */
    public static final int f12977d = 2;

    /* renamed from: e */
    public static final int f12978e = 5;

    /* renamed from: f */
    public static final int f12979f = -1;

    /* renamed from: g */
    private static final int f12980g = 16;

    /* renamed from: h */
    private static final int f12981h = 17;

    /* renamed from: i */
    private static final int f12982i = 18;

    private C4450b() {
    }

    /* renamed from: a */
    public static void m55744a(Context context) {
        if (Build.VERSION.SDK_INT > 10) {
            context.startActivity(new Intent("android.settings.SETTINGS"));
        } else {
            context.startActivity(new Intent("android.settings.WIRELESS_SETTINGS"));
        }
    }

    /* renamed from: j */
    private static NetworkInfo m55735j(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    /* renamed from: b */
    public static boolean m55743b(Context context) {
        NetworkInfo j = m55735j(context);
        return j != null && j.isAvailable();
    }

    /* renamed from: c */
    public static boolean m55742c(Context context) {
        NetworkInfo j = m55735j(context);
        return j != null && j.isConnected();
    }

    /* renamed from: d */
    public static boolean m55741d(Context context) {
        NetworkInfo j = m55735j(context);
        return j != null && j.isAvailable() && j.getSubtype() == 13;
    }

    /* renamed from: e */
    public static boolean m55740e(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && connectivityManager.getActiveNetworkInfo().getType() == 1;
    }

    /* renamed from: f */
    public static String m55739f(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getNetworkOperatorName();
        }
        return null;
    }

    /* renamed from: g */
    public static int m55738g(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getPhoneType();
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: h */
    public static int m55737h(Context context) {
        NetworkInfo j = m55735j(context);
        if (j == null || !j.isAvailable()) {
            return -1;
        }
        if (j.getType() == 1) {
            return 1;
        }
        if (j.getType() != 0) {
            return 5;
        }
        switch (j.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                break;
            case 13:
            case 18:
                return 4;
            default:
                String subtypeName = j.getSubtypeName();
                if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA") && !subtypeName.equalsIgnoreCase("CDMA2000")) {
                    return 5;
                }
                break;
        }
        return 3;
    }

    /* renamed from: i */
    public static String m55736i(Context context) {
        int h = m55737h(context);
        return h != -1 ? h != 1 ? h != 2 ? h != 3 ? h != 4 ? "NETWORK_UNKNOWN" : "NETWORK_4G" : "NETWORK_3G" : "NETWORK_2G" : "NETWORK_WIFI" : "NETWORK_NO";
    }
}
