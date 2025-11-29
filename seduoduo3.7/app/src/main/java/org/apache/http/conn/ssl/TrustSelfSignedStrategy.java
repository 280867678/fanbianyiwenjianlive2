package org.apache.http.conn.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* loaded from: classes3.dex */
public class TrustSelfSignedStrategy implements TrustStrategy {

    /* renamed from: a */
    public static final TrustSelfSignedStrategy f42908a = new TrustSelfSignedStrategy();

    @Override // org.apache.http.ssl.TrustStrategy
    /* renamed from: a */
    public boolean mo479a(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        return x509CertificateArr.length == 1;
    }
}
