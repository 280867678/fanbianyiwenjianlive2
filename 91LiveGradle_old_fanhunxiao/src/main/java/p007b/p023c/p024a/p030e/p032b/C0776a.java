package p007b.p023c.p024a.p030e.p032b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.zzz.ipfssdk.util.net.NetworkType;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;

/* renamed from: b.c.a.e.b.a */
public class C0776a {
    static {
        new DecimalFormat("#.##");
    }

    /* renamed from: a */
    public static int m693a(int i) {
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
    public static NetworkType m694a(Context context) {
        int b = m695b(context);
        NetworkType networkType = NetworkType.NETWORK_UNKNOWN;
        return b != -101 ? b != -1 ? b != 0 ? b != 1 ? b != 2 ? b != 3 ? networkType : NetworkType.NETWORK_4G : NetworkType.NETWORK_3G : NetworkType.NETWORK_2G : networkType : NetworkType.NETWORK_NO : NetworkType.NETWORK_WIFI;
    }

    /* renamed from: b */
    public static int m695b(Context context) {
        int i;
        Context context2 = (Context) new WeakReference(context).get();
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                i = -1;
                return m693a(i);
            }
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                i = -101;
            } else {
                if (type == 0) {
                    i = ((TelephonyManager) context2.getSystemService("phone")).getNetworkType();
                }
                i = 0;
            }
            return m693a(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
