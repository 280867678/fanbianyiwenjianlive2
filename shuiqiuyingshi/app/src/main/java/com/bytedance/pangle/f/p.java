package com.bytedance.pangle.f;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* loaded from: classes7.dex */
final class p extends r {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f946a;

    /* renamed from: b  reason: collision with root package name */
    private int f947b = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f946a = bArr;
    }

    @Override // com.bytedance.pangle.f.r, java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.f946a;
    }

    @Override // java.security.cert.Certificate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        try {
            return Arrays.equals(getEncoded(), ((p) obj).getEncoded());
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    @Override // java.security.cert.Certificate
    public final int hashCode() {
        if (this.f947b == -1) {
            try {
                this.f947b = Arrays.hashCode(getEncoded());
            } catch (CertificateEncodingException unused) {
                this.f947b = 0;
            }
        }
        return this.f947b;
    }
}
