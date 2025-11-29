package org.apache.http.conn.ssl;

import java.security.cert.X509Certificate;
import java.util.Arrays;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class PrivateKeyDetails {

    /* renamed from: a */
    public final String f42885a;

    /* renamed from: b */
    public final X509Certificate[] f42886b;

    public PrivateKeyDetails(String str, X509Certificate[] x509CertificateArr) {
        Args.m475a(str, "Private key type");
        this.f42885a = str;
        this.f42886b = x509CertificateArr;
    }

    public String toString() {
        return this.f42885a + ':' + Arrays.toString(this.f42886b);
    }
}
