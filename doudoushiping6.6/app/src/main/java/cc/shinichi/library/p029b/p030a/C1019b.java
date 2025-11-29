package cc.shinichi.library.p029b.p030a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: cc.shinichi.library.b.a.b */
/* loaded from: classes2.dex */
public class C1019b {
    /* renamed from: a */
    public static boolean m70279a(Context context) {
        NetworkInfo b = m70278b(context);
        return b != null && b.isAvailable() && b.getType() == 1;
    }

    /* renamed from: b */
    private static NetworkInfo m70278b(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }
}
