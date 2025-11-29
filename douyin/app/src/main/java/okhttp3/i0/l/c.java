package okhttp3.i0.l;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.i0.j.f;

/* compiled from: CertificateChainCleaner.java */
/* loaded from: classes2.dex */
public abstract class c {
    public static c a(X509TrustManager x509TrustManager) {
        return f.d().a(x509TrustManager);
    }

    public abstract List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    public static c a(X509Certificate... x509CertificateArr) {
        return new a(new b(x509CertificateArr));
    }
}
