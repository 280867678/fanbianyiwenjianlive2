package com;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* compiled from: ۢۖۖۢۢۖۖۢۖۖۖۢۢۢۢۖۖۖۖۢۢۢۢۢۖۢۢۖۖۢ */
/* renamed from: com.oY */
/* loaded from: classes6.dex */
public final class C8591oY extends AbstractC8589oW {

    /* renamed from: a */
    public final Map<X500Principal, Set<X509Certificate>> f27691a = new LinkedHashMap();

    public C8591oY(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> set = this.f27691a.get(subjectX500Principal);
            if (set == null) {
                set = new LinkedHashSet<>(1);
                this.f27691a.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    @Override // com.AbstractC8589oW
    /* renamed from: a */
    public X509Certificate mo42089a(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.f27691a.get(x509Certificate.getIssuerX500Principal());
        if (set == null) {
            return null;
        }
        for (X509Certificate x509Certificate2 : set) {
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                return x509Certificate2;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C8591oY) && ((C8591oY) obj).f27691a.equals(this.f27691a);
    }

    public int hashCode() {
        return this.f27691a.hashCode();
    }
}
