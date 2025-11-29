package com.google.android.exoplayer2.util;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes6.dex */
public final class l80 implements o80 {
    public final Map<X500Principal, Set<X509Certificate>> OooO00o = new LinkedHashMap();

    public l80(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> set = this.OooO00o.get(subjectX500Principal);
            if (set == null) {
                set = new LinkedHashSet<>(1);
                this.OooO00o.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    @Override // com.google.android.exoplayer2.util.o80
    public X509Certificate OooO00o(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.OooO00o.get(x509Certificate.getIssuerX500Principal());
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
        return (obj instanceof l80) && ((l80) obj).OooO00o.equals(this.OooO00o);
    }

    public int hashCode() {
        return this.OooO00o.hashCode();
    }
}
