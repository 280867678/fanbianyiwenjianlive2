package com.tencent.smtt.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.slzhibo.library.analytics.AopConstants;

public class Apn {
    public static final int APN_2G = 1;
    public static final int APN_3G = 2;
    public static final int APN_4G = 4;
    public static final int APN_UNKNOWN = 0;
    public static final int APN_WIFI = 3;

    public static java.lang.String getApnInfo(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "unknown";
        r1 = "connectivity";	 Catch:{ Exception -> 0x0028 }
        r2 = r2.getSystemService(r1);	 Catch:{ Exception -> 0x0028 }
        r2 = (android.net.ConnectivityManager) r2;	 Catch:{ Exception -> 0x0028 }
        r2 = r2.getActiveNetworkInfo();	 Catch:{ Exception -> 0x0028 }
        if (r2 == 0) goto L_0x0028;	 Catch:{ Exception -> 0x0028 }
    L_0x0010:
        r1 = r2.isConnectedOrConnecting();	 Catch:{ Exception -> 0x0028 }
        if (r1 == 0) goto L_0x0028;	 Catch:{ Exception -> 0x0028 }
    L_0x0016:
        r1 = r2.getType();	 Catch:{ Exception -> 0x0028 }
        if (r1 == 0) goto L_0x0023;	 Catch:{ Exception -> 0x0028 }
    L_0x001c:
        r2 = 1;	 Catch:{ Exception -> 0x0028 }
        if (r1 == r2) goto L_0x0020;	 Catch:{ Exception -> 0x0028 }
    L_0x001f:
        goto L_0x0028;	 Catch:{ Exception -> 0x0028 }
    L_0x0020:
        r2 = "wifi";	 Catch:{ Exception -> 0x0028 }
        goto L_0x0027;	 Catch:{ Exception -> 0x0028 }
    L_0x0023:
        r2 = r2.getExtraInfo();	 Catch:{ Exception -> 0x0028 }
    L_0x0027:
        r0 = r2;
    L_0x0028:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Apn.getApnInfo(android.content.Context):java.lang.String");
    }

    public static int getApnType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 1;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 2;
                    case 13:
                        return 4;
                    default:
                        break;
                }
            } else if (type == 1) {
                return 3;
            }
        }
        return 0;
    }

    public static String getWifiSSID(Context context) {
        String str = null;
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo();
            if (connectionInfo != null) {
                str = connectionInfo.getBSSID();
            }
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        if (!activeNetworkInfo.isConnected()) {
            if (!activeNetworkInfo.isAvailable()) {
                return false;
            }
        }
        return true;
    }
}
