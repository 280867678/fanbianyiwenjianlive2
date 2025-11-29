package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.gen.mh.webapp_extensions.WebApplication;
import java.text.DecimalFormat;

/* renamed from: u8  reason: default package */
/* loaded from: classes.dex */
public class u8 {
    static {
        new DecimalFormat("#.##");
    }

    private static int a(int i) {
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

    public static String a() {
        int b = b();
        return b != -101 ? b != -1 ? b != 0 ? b != 1 ? b != 2 ? b != 3 ? "未知" : "4g" : "3g" : "2g" : "unknown" : "none" : "wifi";
    }

    private static int b() {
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
        return a(i);
    }
}
