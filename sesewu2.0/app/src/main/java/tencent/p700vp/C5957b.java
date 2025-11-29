package tencent.p700vp;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* compiled from: SSLIgnoreDefaultHttpDataSource.java */
/* renamed from: tencent.vp.b */
/* loaded from: classes.dex */
public class C5957b implements X509TrustManager {
    public C5957b(C5959d dVar) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }
}
