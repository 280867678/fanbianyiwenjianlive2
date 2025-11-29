package tencent.p642tt;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* renamed from: tencent.tt.b */
/* loaded from: classes.dex */
public final class BasicTrustRootIndex implements TrustRootIndex {

    /* renamed from: a */
    public final Map<X500Principal, Set<X509Certificate>> f20888a = new LinkedHashMap();

    public BasicTrustRootIndex(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> set = this.f20888a.get(subjectX500Principal);
            if (set == null) {
                set = new LinkedHashSet<>(1);
                this.f20888a.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    @Override // tencent.p642tt.TrustRootIndex
    /* renamed from: a */
    public X509Certificate mo3279a(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.f20888a.get(x509Certificate.getIssuerX500Principal());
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
        return (obj instanceof BasicTrustRootIndex) && ((BasicTrustRootIndex) obj).f20888a.equals(this.f20888a);
    }

    public int hashCode() {
        return this.f20888a.hashCode();
    }
}
