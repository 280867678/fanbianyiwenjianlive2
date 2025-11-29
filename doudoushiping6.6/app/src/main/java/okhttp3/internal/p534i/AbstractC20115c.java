package okhttp3.internal.p534i;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.p532g.C20075f;

/* renamed from: okhttp3.internal.i.c */
/* loaded from: classes3.dex */
public abstract class AbstractC20115c {
    /* renamed from: a */
    public abstract List<Certificate> mo7944a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    /* renamed from: a */
    public static AbstractC20115c m7943a(X509TrustManager x509TrustManager) {
        return C20075f.m8134c().mo8141a(x509TrustManager);
    }

    /* renamed from: a */
    public static AbstractC20115c m7942a(X509Certificate... x509CertificateArr) {
        return new C20113a(new C20114b(x509CertificateArr));
    }
}
