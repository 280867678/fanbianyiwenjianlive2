package com.youdao.sdk.app.other;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import org.apache.http.HttpHost;
import org.apache.http.client.HttpClient;

/* renamed from: com.youdao.sdk.app.other.p */
/* loaded from: classes14.dex */
public class C8931p {

    /* renamed from: a */
    private static HttpClient f4213a;

    /* renamed from: com.youdao.sdk.app.other.p$a */
    /* loaded from: classes14.dex */
    public static class C8932a {

        /* renamed from: a */
        private final Context f4214a;

        /* renamed from: b */
        private final ConnectivityManager f4215b;

        public C8932a(Context context) {
            this.f4214a = context;
            this.f4215b = (ConnectivityManager) context.getSystemService("connectivity");
        }

        /* renamed from: a */
        private HttpHost m311a() {
            String extraInfo;
            NetworkInfo activeNetworkInfo = this.f4215b.getActiveNetworkInfo();
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 0 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null) {
                return null;
            }
            String lowerCase = extraInfo.toLowerCase();
            if (lowerCase.contains("cmnet")) {
                return null;
            }
            if (lowerCase.contains("cmwap")) {
                return new HttpHost("10.0.0.172");
            }
            if (lowerCase.contains("3gnet")) {
                return null;
            }
            if (lowerCase.contains("3gwap")) {
                return new HttpHost("10.0.0.172");
            }
            if (lowerCase.contains("uninet")) {
                return null;
            }
            if (lowerCase.contains("uniwap")) {
                return new HttpHost("10.0.0.172");
            }
            if (lowerCase.contains("ctnet")) {
                return null;
            }
            if (lowerCase.contains("ctwap")) {
                return new HttpHost("10.0.0.200");
            }
            if (lowerCase.contains("#777")) {
                try {
                    Cursor query = this.f4214a.getContentResolver().query(Uri.parse("content://telephony/carriers/preferapn"), new String[]{"proxy", "port"}, null, null, null);
                    if (query.moveToFirst()) {
                        int i = 0;
                        String string = query.getString(0);
                        if (string.length() > 3) {
                            try {
                                i = Integer.parseInt(query.getString(1));
                            } catch (NumberFormatException unused) {
                            }
                            if (i <= 0) {
                                i = 80;
                            }
                            return new HttpHost(string, i);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m310a(HttpClient httpClient) {
            C8931p.m312a(httpClient, m311a());
        }
    }

    /* renamed from: a */
    public static void m312a(HttpClient httpClient, HttpHost httpHost) {
        httpClient.getParams().setParameter("http.route.default-proxy", httpHost);
    }
}
