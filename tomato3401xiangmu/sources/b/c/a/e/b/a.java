package b.c.a.e.b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.zzz.ipfssdk.util.net.NetworkType;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;

/* loaded from: classes2.dex */
public class a {
    static {
        new DecimalFormat("#.##");
    }

    public static int a(int i) {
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

    public static NetworkType a(Context context) {
        int b2 = b(context);
        NetworkType networkType = NetworkType.NETWORK_UNKNOWN;
        return b2 != -101 ? b2 != -1 ? b2 != 0 ? b2 != 1 ? b2 != 2 ? b2 != 3 ? networkType : NetworkType.NETWORK_4G : NetworkType.NETWORK_3G : NetworkType.NETWORK_2G : networkType : NetworkType.NETWORK_NO : NetworkType.NETWORK_WIFI;
    }

    public static int b(Context context) {
        int i;
        NetworkInfo activeNetworkInfo;
        Context context2 = (Context) new WeakReference(context).get();
        try {
            activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
            i = -1;
        } else {
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                i = -101;
            } else {
                if (type == 0) {
                    i = ((TelephonyManager) context2.getSystemService("phone")).getNetworkType();
                }
                i = 0;
            }
        }
        return a(i);
    }
}
