package e.x.a.a.j;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import org.apache.http.HttpHost;
import org.apache.http.client.HttpClient;

/* loaded from: classes2.dex */
public class i {
    public static void a(HttpClient httpClient, HttpHost httpHost) {
        httpClient.getParams().setParameter("http.route.default-proxy", httpHost);
    }

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f14244a;

        /* renamed from: b  reason: collision with root package name */
        public final ConnectivityManager f14245b;

        public a(Context context) {
            this.f14244a = context;
            this.f14245b = (ConnectivityManager) context.getSystemService("connectivity");
        }

        public final HttpHost a() {
            String extraInfo;
            NetworkInfo activeNetworkInfo = this.f14245b.getActiveNetworkInfo();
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
                    Cursor query = this.f14244a.getContentResolver().query(Uri.parse("content://telephony/carriers/preferapn"), new String[]{"proxy", "port"}, null, null, null);
                    if (query.moveToFirst()) {
                        int i2 = 0;
                        String string = query.getString(0);
                        if (string.length() > 3) {
                            try {
                                i2 = Integer.parseInt(query.getString(1));
                            } catch (NumberFormatException unused) {
                            }
                            if (i2 <= 0) {
                                i2 = 80;
                            }
                            return new HttpHost(string, i2);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            return null;
        }

        public void a(HttpClient httpClient) {
            i.a(httpClient, a());
        }
    }
}
