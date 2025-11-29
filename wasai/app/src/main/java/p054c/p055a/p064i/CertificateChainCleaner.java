package p054c.p055a.p064i;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p054c.p055a.p062g.Platform;

/* renamed from: c.a.i.b */
/* loaded from: classes.dex */
public abstract class CertificateChainCleaner {
    /* renamed from: a */
    public abstract List<Certificate> mo21215a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    /* renamed from: a */
    public static CertificateChainCleaner m21214a(X509TrustManager x509TrustManager) {
        return Platform.m21225b().mo21226a(x509TrustManager);
    }
}
