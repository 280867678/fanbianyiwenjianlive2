package com.vivo.push.p424g;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: com.vivo.push.g.u */
/* loaded from: classes2.dex */
public final class NetUtils {
    /* renamed from: a */
    public static NetworkInfo m5118a(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            C4598s.m5131a("NetUtils", e);
            return null;
        }
    }
}
