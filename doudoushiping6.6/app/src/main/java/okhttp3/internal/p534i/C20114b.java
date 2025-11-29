package okhttp3.internal.p534i;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* renamed from: okhttp3.internal.i.b */
/* loaded from: classes3.dex */
public final class C20114b implements AbstractC20118f {

    /* renamed from: a */
    private final Map<X500Principal, Set<X509Certificate>> f62079a = new LinkedHashMap();

    public C20114b(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> set = this.f62079a.get(subjectX500Principal);
            if (set == null) {
                set = new LinkedHashSet<>(1);
                this.f62079a.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    @Override // okhttp3.internal.p534i.AbstractC20118f
    /* renamed from: a */
    public X509Certificate mo7927a(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.f62079a.get(x509Certificate.getIssuerX500Principal());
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
        return (obj instanceof C20114b) && ((C20114b) obj).f62079a.equals(this.f62079a);
    }

    public int hashCode() {
        return this.f62079a.hashCode();
    }
}
