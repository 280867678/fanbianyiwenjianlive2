package p067e.slzhibo.library.p306d.p310x;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.slzhibo.library.analytics.util.SensorsDataUtils;

/* renamed from: e.t.a.d.x.c */
/* loaded from: classes2.dex */
public class NetworkUtils {
    /* renamed from: a */
    public static boolean m4446a(Context context) {
        NetworkCapabilities networkCapabilities;
        if (!SensorsDataUtils.m18432a(context, DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    return false;
                }
                return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
        if (r1.hasTransport(4) == false) goto L_0x0046;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m4443b(android.content.Context r6) {
        /*
            java.lang.String r0 = "NULL"
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = com.slzhibo.library.analytics.util.SensorsDataUtils.m18432a(r6, r1)     // Catch: Exception -> 0x007e
            if (r1 != 0) goto L_0x000b
            return r0
        L_0x000b:
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r6.getSystemService(r1)     // Catch: Exception -> 0x007e
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: Exception -> 0x007e
            if (r1 == 0) goto L_0x0062
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x007e
            r3 = 23
            java.lang.String r4 = "WIFI"
            r5 = 1
            if (r2 < r3) goto L_0x0047
            android.net.Network r2 = r1.getActiveNetwork()     // Catch: Exception -> 0x007e
            if (r2 == 0) goto L_0x0046
            android.net.NetworkCapabilities r1 = r1.getNetworkCapabilities(r2)     // Catch: Exception -> 0x007e
            if (r1 == 0) goto L_0x0062
            boolean r2 = r1.hasTransport(r5)     // Catch: Exception -> 0x007e
            if (r2 == 0) goto L_0x0031
            return r4
        L_0x0031:
            r2 = 0
            boolean r2 = r1.hasTransport(r2)     // Catch: Exception -> 0x007e
            if (r2 != 0) goto L_0x0062
            r2 = 3
            boolean r2 = r1.hasTransport(r2)     // Catch: Exception -> 0x007e
            if (r2 != 0) goto L_0x0062
            r2 = 4
            boolean r1 = r1.hasTransport(r2)     // Catch: Exception -> 0x007e
            if (r1 != 0) goto L_0x0062
        L_0x0046:
            return r0
        L_0x0047:
            android.net.NetworkInfo r2 = r1.getActiveNetworkInfo()     // Catch: Exception -> 0x007e
            if (r2 == 0) goto L_0x0061
            boolean r2 = r2.isConnected()     // Catch: Exception -> 0x007e
            if (r2 != 0) goto L_0x0054
            goto L_0x0061
        L_0x0054:
            android.net.NetworkInfo r1 = r1.getNetworkInfo(r5)     // Catch: Exception -> 0x007e
            if (r1 == 0) goto L_0x0062
            boolean r1 = r1.isConnectedOrConnecting()     // Catch: Exception -> 0x007e
            if (r1 == 0) goto L_0x0062
            return r4
        L_0x0061:
            return r0
        L_0x0062:
            java.lang.String r1 = "phone"
            java.lang.Object r6 = r6.getSystemService(r1)     // Catch: Exception -> 0x007e
            android.telephony.TelephonyManager r6 = (android.telephony.TelephonyManager) r6     // Catch: Exception -> 0x007e
            if (r6 != 0) goto L_0x006d
            return r0
        L_0x006d:
            int r6 = r6.getNetworkType()     // Catch: Exception -> 0x007e
            switch(r6) {
                case 1: goto L_0x007b;
                case 2: goto L_0x007b;
                case 3: goto L_0x0078;
                case 4: goto L_0x007b;
                case 5: goto L_0x0078;
                case 6: goto L_0x0078;
                case 7: goto L_0x007b;
                case 8: goto L_0x0078;
                case 9: goto L_0x0078;
                case 10: goto L_0x0078;
                case 11: goto L_0x007b;
                case 12: goto L_0x0078;
                case 13: goto L_0x0075;
                case 14: goto L_0x0078;
                case 15: goto L_0x0078;
                default: goto L_0x0074;
            }     // Catch: Exception -> 0x007e
        L_0x0074:
            goto L_0x007e
        L_0x0075:
            java.lang.String r6 = "4G"
            return r6
        L_0x0078:
            java.lang.String r6 = "3G"
            return r6
        L_0x007b:
            java.lang.String r6 = "2G"
            return r6
        L_0x007e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p306d.p310x.NetworkUtils.m4443b(android.content.Context):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m4444a(String str, int i) {
        return (m4445a(str) & i) != 0;
    }

    /* renamed from: a */
    public static int m4445a(String str) {
        if ("NULL".equals(str)) {
            return 255;
        }
        if ("WIFI".equals(str)) {
            return 8;
        }
        if ("2G".equals(str)) {
            return 1;
        }
        if ("3G".equals(str)) {
            return 2;
        }
        if ("4G".equals(str)) {
            return 4;
        }
        return "5G".equals(str) ? 16 : 255;
    }
}
