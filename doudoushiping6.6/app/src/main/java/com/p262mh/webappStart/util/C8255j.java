package com.p262mh.webappStart.util;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.p262mh.webappStart.util.bean.NetworkType;
import java.text.DecimalFormat;

/* renamed from: com.mh.webappStart.util.j */
/* loaded from: classes4.dex */
public class C8255j {

    /* renamed from: a */
    private static DecimalFormat f26506a = new DecimalFormat("#.##");

    /* renamed from: a */
    private static int m43330a(int i) {
        int i2 = -101;
        if (i != -101) {
            i2 = -1;
            if (i != -1) {
                switch (i) {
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
                        return 3;
                    default:
                        return 0;
                }
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static NetworkType m43331a() {
        int b = m43329b();
        NetworkType networkType = NetworkType.NETWORK_UNKNOWN;
        if (b == -101) {
            return NetworkType.NETWORK_WIFI;
        }
        if (b == -1) {
            return NetworkType.NETWORK_NO;
        }
        if (b == 0) {
            return NetworkType.NETWORK_UNKNOWN;
        }
        if (b == 1) {
            return NetworkType.NETWORK_2G;
        }
        if (b != 2) {
            return b != 3 ? networkType : NetworkType.NETWORK_4G;
        }
        return NetworkType.NETWORK_3G;
    }

    /* renamed from: b */
    private static int m43329b() {
        int i = 0;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) WebApplication.getInstance().getApplication().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                i = -1;
            } else {
                int type = activeNetworkInfo.getType();
                if (type == 1) {
                    i = -101;
                } else if (type == 0) {
                    i = ((TelephonyManager) WebApplication.getInstance().getApplication().getSystemService("phone")).getNetworkType();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return m43330a(i);
    }
}
