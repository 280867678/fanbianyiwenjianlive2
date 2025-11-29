package com.tencent.qmsp.sdk.p045f;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: com.tencent.qmsp.sdk.f.f */
/* loaded from: classes2.dex */
public class C3568f {
    /* renamed from: a */
    public static NetworkInfo m12125a(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            C3569g.m12121b("Qp.NU", 0, th.toString());
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m12124b(Context context) {
        NetworkInfo a;
        return (context == null || (a = m12125a(context)) == null || a.getType() != 1) ? false : true;
    }
}
