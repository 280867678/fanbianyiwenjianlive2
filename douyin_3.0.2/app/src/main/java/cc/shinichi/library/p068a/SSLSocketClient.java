package cc.shinichi.library.p068a;

import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* renamed from: cc.shinichi.library.a.c */
/* loaded from: classes.dex */
public class SSLSocketClient {
    /* renamed from: a */
    public static SSLSocketFactory m30376a() {
        try {
            SSLContext instance = SSLContext.getInstance("SSL");
            instance.init(null, m30374c(), new SecureRandom());
            return instance.getSocketFactory();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    private static TrustManager[] m30374c() {
        return new TrustManager[]{new X509TrustManager() { // from class: cc.shinichi.library.a.c.1
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
    }

    /* renamed from: b */
    public static HostnameVerifier m30375b() {
        return new HostnameVerifier() { // from class: cc.shinichi.library.a.c.2
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        };
    }
}
