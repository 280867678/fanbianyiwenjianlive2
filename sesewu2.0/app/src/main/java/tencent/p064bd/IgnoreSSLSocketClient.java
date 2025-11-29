package tencent.p064bd;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* renamed from: tencent.bd.b */
/* loaded from: classes.dex */
public class IgnoreSSLSocketClient implements X509TrustManager {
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
}
