package com.shuyu.gsyvideoplayer.p296f;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;

/* renamed from: com.shuyu.gsyvideoplayer.f.l */
/* loaded from: classes2.dex */
public class NetworkUtils {

    /* renamed from: a */
    public static final int f30273a = 1;

    /* renamed from: b */
    public static final int f30274b = 4;

    /* renamed from: c */
    public static final int f30275c = 3;

    /* renamed from: d */
    public static final int f30276d = 2;

    /* renamed from: e */
    public static final int f30277e = 5;

    /* renamed from: f */
    public static final int f30278f = -1;

    /* renamed from: g */
    private static final int f30279g = 16;

    /* renamed from: h */
    private static final int f30280h = 17;

    /* renamed from: i */
    private static final int f30281i = 18;

    private NetworkUtils() {
    }

    /* renamed from: a */
    public static void m5347a(Context context) {
        if (Build.VERSION.SDK_INT > 10) {
            context.startActivity(new Intent("android.settings.SETTINGS"));
        } else {
            context.startActivity(new Intent("android.settings.WIRELESS_SETTINGS"));
        }
    }

    /* renamed from: j */
    private static NetworkInfo m5338j(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    /* renamed from: b */
    public static boolean m5346b(Context context) {
        NetworkInfo j = m5338j(context);
        return j != null && j.isAvailable();
    }

    /* renamed from: c */
    public static boolean m5345c(Context context) {
        NetworkInfo j = m5338j(context);
        return j != null && j.isConnected();
    }

    /* renamed from: d */
    public static boolean m5344d(Context context) {
        NetworkInfo j = m5338j(context);
        return j != null && j.isAvailable() && j.getSubtype() == 13;
    }

    /* renamed from: e */
    public static boolean m5343e(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && connectivityManager.getActiveNetworkInfo().getType() == 1;
    }

    /* renamed from: f */
    public static String m5342f(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getNetworkOperatorName();
        }
        return null;
    }

    /* renamed from: g */
    public static int m5341g(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getPhoneType();
        }
        return -1;
    }

    /* renamed from: h */
    public static int m5340h(Context context) {
        NetworkInfo j = m5338j(context);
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
                return 3;
            case 13:
            case 18:
                return 4;
            default:
                String subtypeName = j.getSubtypeName();
                return (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) ? 3 : 5;
        }
    }

    /* renamed from: i */
    public static String m5339i(Context context) {
        int h = m5340h(context);
        if (h == -1) {
            return "NETWORK_NO";
        }
        switch (h) {
            case 1:
                return "NETWORK_WIFI";
            case 2:
                return "NETWORK_2G";
            case 3:
                return "NETWORK_3G";
            case 4:
                return "NETWORK_4G";
            default:
                return "NETWORK_UNKNOWN";
        }
    }
}
