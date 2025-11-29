package cc.shinichi.library.p074b.p075a.p076a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: cc.shinichi.library.b.a.a.b */
/* loaded from: classes.dex */
public class NetworkUtil {
    /* renamed from: a */
    public static boolean m34230a(Context context) {
        NetworkInfo b = m34229b(context);
        return b != null && b.isAvailable() && b.getType() == 1;
    }

    /* renamed from: b */
    private static NetworkInfo m34229b(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }
}
