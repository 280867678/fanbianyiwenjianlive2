package d.c.b.a.d;

import android.util.Log;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: HTTPSTrustManager.java */
@Deprecated
/* loaded from: classes.dex */
public class a {

    /* compiled from: HTTPSTrustManager.java */
    /* renamed from: d.c.b.a.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0189a implements HostnameVerifier {
        C0189a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    @Deprecated
    public static void a() {
        try {
            HttpsURLConnection.setDefaultHostnameVerifier(new C0189a());
            HttpsURLConnection.setDefaultSSLSocketFactory(new c());
        } catch (Throwable th) {
            Log.e("HTTPSTrustManager", "allowAllSSL error: ", th);
        }
    }
}
