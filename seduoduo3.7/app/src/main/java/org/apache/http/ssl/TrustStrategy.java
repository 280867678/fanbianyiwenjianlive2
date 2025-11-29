package org.apache.http.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* loaded from: classes3.dex */
public interface TrustStrategy {
    /* renamed from: a */
    boolean mo479a(X509Certificate[] x509CertificateArr, String str) throws CertificateException;
}
