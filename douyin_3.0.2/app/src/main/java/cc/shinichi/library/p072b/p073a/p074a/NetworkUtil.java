package cc.shinichi.library.p072b.p073a.p074a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: cc.shinichi.library.b.a.a.b */
/* loaded from: classes.dex */
public class NetworkUtil {
    /* renamed from: a */
    public static boolean m30373a(Context context) {
        NetworkInfo b = m30372b(context);
        return b != null && b.isAvailable() && b.getType() == 1;
    }

    /* renamed from: b */
    private static NetworkInfo m30372b(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }
}
