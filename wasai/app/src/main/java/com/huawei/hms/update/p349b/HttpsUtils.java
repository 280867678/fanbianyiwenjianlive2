package com.huawei.hms.update.p349b;

import android.content.Context;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.huawei.hms.update.b.c */
/* loaded from: classes.dex */
public final class HttpsUtils {
    /* renamed from: a */
    public static void m7932a(HttpsURLConnection httpsURLConnection, Context context) {
        SocketFactory a = C3452f.m7928a(context);
        if (a instanceof SSLSocketFactory) {
            httpsURLConnection.setSSLSocketFactory((SSLSocketFactory) a);
        }
    }
}
