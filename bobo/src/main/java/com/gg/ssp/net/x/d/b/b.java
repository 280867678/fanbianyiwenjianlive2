package com.gg.ssp.net.x.d.b;

import com.gg.ssp.net.x.a.b.f;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* compiled from: DefaultParamsBuilder */
final class b implements X509TrustManager {
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }

    b() {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        f.a("checkClientTrusted:" + str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        f.a("checkServerTrusted:" + str);
    }
}
