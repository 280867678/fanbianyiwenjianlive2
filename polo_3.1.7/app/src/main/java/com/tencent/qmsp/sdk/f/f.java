package com.tencent.qmsp.sdk.f;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* loaded from: classes2.dex */
public class f {
    public static NetworkInfo a(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            g.b("Qp.NU", 0, th.toString());
            return null;
        }
    }

    public static boolean b(Context context) {
        NetworkInfo a2;
        return (context == null || (a2 = a(context)) == null || a2.getType() != 1) ? false : true;
    }
}
