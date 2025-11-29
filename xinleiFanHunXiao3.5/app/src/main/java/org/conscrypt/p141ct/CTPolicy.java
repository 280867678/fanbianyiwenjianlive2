package org.conscrypt.p141ct;

import java.security.cert.X509Certificate;

/* renamed from: org.conscrypt.ct.CTPolicy */
/* loaded from: classes12.dex */
public interface CTPolicy {
    boolean doesResultConformToPolicy(CTVerificationResult cTVerificationResult, String str, X509Certificate[] x509CertificateArr);
}
