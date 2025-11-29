package p448h.p449i0.p461m;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.m.b */
/* loaded from: classes2.dex */
public final class C7490b implements AbstractC7494e {

    /* renamed from: a */
    private final Map<X500Principal, Set<X509Certificate>> f27265a;

    public C7490b(X509Certificate... x509CertificateArr) {
        C7234l.m30617e(x509CertificateArr, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            C7234l.m30616d(subjectX500Principal, "caCert.subjectX500Principal");
            Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((Set) obj).add(x509Certificate);
        }
        this.f27265a = linkedHashMap;
    }

    @Override // p448h.p449i0.p461m.AbstractC7494e
    /* renamed from: a */
    public X509Certificate mo25740a(X509Certificate x509Certificate) {
        boolean z;
        C7234l.m30617e(x509Certificate, "cert");
        Set<X509Certificate> set = this.f27265a.get(x509Certificate.getIssuerX500Principal());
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
        return obj == this || ((obj instanceof C7490b) && C7234l.m30613a(((C7490b) obj).f27265a, this.f27265a));
    }

    public int hashCode() {
        return this.f27265a.hashCode();
    }
}
