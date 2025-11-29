package org.apache.http.ssl;

import java.security.cert.X509Certificate;
import java.util.Arrays;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class PrivateKeyDetails {

    /* renamed from: a */
    public final String f44202a;

    /* renamed from: b */
    public final X509Certificate[] f44203b;

    public PrivateKeyDetails(String str, X509Certificate[] x509CertificateArr) {
        Args.m475a(str, "Private key type");
        this.f44202a = str;
        this.f44203b = x509CertificateArr;
    }

    public String toString() {
        return this.f44202a + ':' + Arrays.toString(this.f44203b);
    }
}
