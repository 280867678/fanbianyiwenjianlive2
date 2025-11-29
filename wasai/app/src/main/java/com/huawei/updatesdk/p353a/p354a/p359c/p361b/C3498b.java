package com.huawei.updatesdk.p353a.p354a.p359c.p361b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* renamed from: com.huawei.updatesdk.a.a.c.b.b */
/* loaded from: classes.dex */
public class C3498b {

    /* renamed from: a */
    private static String f16440a = "NetworkUtil";

    /* renamed from: b */
    private static int f16441b = -1;

    /* renamed from: c */
    private static int f16442c = -1;

    /* renamed from: d */
    private static Proxy f16443d;

    /* renamed from: a */
    private static int m7717a(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isConnected()) {
            int type = networkInfo.getType();
            if (1 == type || 13 == type) {
                return 1;
            }
            if (type == 0) {
                switch (networkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 4;
                }
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static Proxy m7720a() {
        return f16443d;
    }

    /* renamed from: a */
    private static void m7719a(int i) {
        f16442c = i;
    }

    /* renamed from: a */
    private static void m7715a(Proxy proxy) {
        f16443d = proxy;
    }

    /* renamed from: a */
    public static boolean m7718a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        return (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    /* renamed from: a */
    private static boolean m7716a(NetworkInfo networkInfo, Context context) {
        int type = networkInfo.getType();
        boolean b = C3491a.m7739b(context);
        if (type != 0 || !b) {
            return false;
        }
        String host = android.net.Proxy.getHost(context);
        int port = android.net.Proxy.getPort(context);
        Proxy proxy = null;
        if (!(host == null || host.length() <= 0 || port == -1)) {
            proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(host, port));
        }
        m7715a(proxy);
        return true;
    }

    /* renamed from: b */
    public static boolean m7714b(Context context) {
        if (-1 == f16442c) {
            m7713c(context);
        }
        return f16442c == -3;
    }

    /* renamed from: c */
    public static int m7713c(Context context) {
        if (-1 == f16441b) {
            C3484a.m7781a(f16440a, "getPsType() need init");
            if (context != null) {
                m7711e(context);
            }
        }
        return f16441b;
    }

    /* renamed from: d */
    public static Proxy m7712d(Context context) {
        if (m7714b(context)) {
            return m7720a();
        }
        return null;
    }

    /* renamed from: e */
    private static void m7711e(Context context) {
        m7719a(0);
        NetworkInfo f = m7710f(context);
        if (f == null) {
            C3484a.m7781a(f16440a, "setPsType() info = null");
            return;
        }
        f16441b = m7717a(f);
        if (1 != f16441b) {
            m7719a(m7716a(f, context) ? -3 : -2);
        }
    }

    /* renamed from: f */
    private static NetworkInfo m7710f(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }
}
