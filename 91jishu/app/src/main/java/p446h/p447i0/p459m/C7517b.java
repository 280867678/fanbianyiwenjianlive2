package p446h.p447i0.p459m;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.m.b */
/* loaded from: classes2.dex */
public final class C7517b implements AbstractC7521e {

    /* renamed from: a */
    private final Map<X500Principal, Set<X509Certificate>> f30114a;

    public C7517b(X509Certificate... x509CertificateArr) {
        C7261l.m1863e(x509CertificateArr, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            C7261l.m1864d(subjectX500Principal, "caCert.subjectX500Principal");
            Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((Set) obj).add(x509Certificate);
        }
        this.f30114a = linkedHashMap;
    }

    @Override // p446h.p447i0.p459m.AbstractC7521e
    /* renamed from: a */
    public X509Certificate mo864a(X509Certificate x509Certificate) {
        boolean z;
        C7261l.m1863e(x509Certificate, "cert");
        Set<X509Certificate> set = this.f30114a.get(x509Certificate.getIssuerX500Principal());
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
        return obj == this || ((obj instanceof C7517b) && C7261l.m1867a(((C7517b) obj).f30114a, this.f30114a));
    }

    public int hashCode() {
        return this.f30114a.hashCode();
    }
}
