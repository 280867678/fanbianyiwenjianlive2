package com.bytedance.embedapplog.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class d {
    public static boolean a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(m703("黰뾰ະﾑ黶뾼ສﾖ黥뾶ສﾆ").intern())).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isAvailable();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String b(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(m703("黤뾶ຸﾖ").intern());
        if (wifiManager == null) {
            return null;
        }
        try {
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo != null) {
                return connectionInfo.getBSSID();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String c(Context context) {
        NetworkInfo networkInfo;
        try {
            networkInfo = ((ConnectivityManager) context.getSystemService(m703("黰뾰ະﾑ黶뾼ສﾖ黥뾶ສﾆ").intern())).getActiveNetworkInfo();
        } catch (SecurityException e2) {
            h.a(e2);
            networkInfo = null;
        }
        if (networkInfo == null || !networkInfo.isAvailable()) {
            return null;
        }
        int type = networkInfo.getType();
        if (1 == type) {
            return m703("黤뾶ຸﾖ").intern();
        }
        if (type != 0) {
            return null;
        }
        switch (((TelephonyManager) context.getSystemService(m703("黣뾷ັﾑ黶").intern())).getNetworkType()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return m703("麡뾸").intern();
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
                return m703("麠뾸").intern();
            case 13:
            case 18:
            case 19:
                return m703("麧뾸").intern();
            default:
                return m703("黾뾰ຼﾖ黿뾺").intern();
        }
    }

    /* renamed from: ًًٌٌٍٍٍٍََُُِّّْٕٜٖٖٖٕٚٝ٘ٗٔٗٓٔٗٗٛٓٚٓٗٚٛٗ  reason: not valid java name and contains not printable characters */
    private static String m703(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40595));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49119));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3806));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍَُُِِِِِّّْْْٕٜٜٜٜٖٝٛٔٓ٘ٗٛٛ٘ٚٛٛٛٛٗٔٔٔ  reason: not valid java name and contains not printable characters */
    private static int m704(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-193740);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
