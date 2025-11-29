package com.huawei.hms.framework.network.grs.p326c.p327a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.p326c.C3303a;
import com.huawei.hms.framework.network.grs.p326c.p328b.C3306a;
import com.huawei.hms.framework.network.grs.p326c.p328b.C3308c;
import com.tencent.qcloud.core.http.HttpConstants;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.huawei.hms.framework.network.grs.c.a.a */
/* loaded from: classes.dex */
public class C3304a {
    /* renamed from: a */
    public static HttpsURLConnection m8823a(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        URLConnection openConnection = new URL(str).openConnection();
        if (openConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
            try {
                httpsURLConnection.setSSLSocketFactory(C3306a.m8818a(context));
                httpsURLConnection.setHostnameVerifier(C3308c.f15761b);
            } catch (IllegalArgumentException unused) {
                Logger.m8952w("URLConnectionHelper", "init https ssl socket failed.");
            }
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setReadTimeout(10000);
            String b = C3303a.m8824b(context, "NetworkKit-grs", str2);
            Logger.m8961d("URLConnectionHelper", "request to grs server with a User-Agent header is:" + b);
            httpsURLConnection.setRequestProperty(HttpConstants.Header.USER_AGENT, b);
            return httpsURLConnection;
        }
        Logger.m8952w("URLConnectionHelper", "urlConnection is not an instance of HttpsURLConnection");
        return null;
    }
}
