package p451h.p452k0.p464m;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.m.b */
/* loaded from: classes2.dex */
public final class C7865b implements AbstractC7869e {

    /* renamed from: a */
    private final Map<X500Principal, Set<X509Certificate>> f30877a;

    public C7865b(X509Certificate... x509CertificateArr) {
        C7603l.m1980e(x509CertificateArr, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            C7603l.m1981d(subjectX500Principal, "caCert.subjectX500Principal");
            Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((Set) obj).add(x509Certificate);
        }
        this.f30877a = linkedHashMap;
    }

    @Override // p451h.p452k0.p464m.AbstractC7869e
    /* renamed from: a */
    public X509Certificate mo964a(X509Certificate x509Certificate) {
        boolean z;
        C7603l.m1980e(x509Certificate, "cert");
        Set<X509Certificate> set = this.f30877a.get(x509Certificate.getIssuerX500Principal());
        Object obj = null;
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                try {
                    x509Certificate.verify(((X509Certificate) next).getPublicKey());
                    z = true;
                    continue;
                } catch (Exception unused) {
                    z = false;
                    continue;
                }
                if (z) {
                    obj = next;
                    break;
                }
            }
            return (X509Certificate) obj;
        }
        return null;
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C7865b) && C7603l.m1984a(((C7865b) obj).f30877a, this.f30877a));
    }

    public int hashCode() {
        return this.f30877a.hashCode();
    }
}
