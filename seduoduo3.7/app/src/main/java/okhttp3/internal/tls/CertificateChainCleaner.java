package okhttp3.internal.tls;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.platform.Platform;

/* loaded from: classes3.dex */
public abstract class CertificateChainCleaner {
    /* renamed from: a */
    public static CertificateChainCleaner m2601a(X509TrustManager x509TrustManager) {
        return Platform.m2614d().mo2623a(x509TrustManager);
    }

    /* renamed from: a */
    public abstract List<Certificate> mo2602a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;
}
