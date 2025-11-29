package p067e.p475x.p476a.p477a.p478j;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import org.apache.http.HttpHost;
import org.apache.http.client.HttpClient;

/* renamed from: e.x.a.a.j.i */
/* loaded from: classes2.dex */
public class C6123i {
    /* renamed from: a */
    public static void m767a(HttpClient httpClient, HttpHost httpHost) {
        httpClient.getParams().setParameter("http.route.default-proxy", httpHost);
    }

    /* renamed from: e.x.a.a.j.i$a */
    /* loaded from: classes2.dex */
    public static class C6124a {

        /* renamed from: a */
        public final Context f20507a;

        /* renamed from: b */
        public final ConnectivityManager f20508b;

        public C6124a(Context context) {
            this.f20507a = context;
            this.f20508b = (ConnectivityManager) context.getSystemService("connectivity");
        }

        /* renamed from: a */
        public final HttpHost m766a() {
            String extraInfo;
            NetworkInfo activeNetworkInfo = this.f20508b.getActiveNetworkInfo();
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
                    Cursor query = this.f20507a.getContentResolver().query(Uri.parse("content://telephony/carriers/preferapn"), new String[]{"proxy", "port"}, null, null, null);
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
        public void m765a(HttpClient httpClient) {
            C6123i.m767a(httpClient, m766a());
        }
    }
}
