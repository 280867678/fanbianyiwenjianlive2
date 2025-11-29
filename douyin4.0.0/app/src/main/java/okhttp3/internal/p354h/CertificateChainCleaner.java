package okhttp3.internal.p354h;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.p352f.Platform;

/* renamed from: okhttp3.internal.h.c */
/* loaded from: classes2.dex */
public abstract class CertificateChainCleaner {
    /* renamed from: a */
    public abstract List<Certificate> mo1441a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    /* renamed from: a */
    public static CertificateChainCleaner m1440a(X509TrustManager x509TrustManager) {
        return Platform.m1446c().mo1453a(x509TrustManager);
    }

    /* renamed from: a */
    public static CertificateChainCleaner m1439a(X509Certificate... x509CertificateArr) {
        return new BasicCertificateChainCleaner(new BasicTrustRootIndex(x509CertificateArr));
    }
}
