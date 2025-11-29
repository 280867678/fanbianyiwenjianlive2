package p446h.p447i0.p459m;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.m.a */
/* loaded from: classes2.dex */
public final class C7515a extends AbstractC7518c {

    /* renamed from: b */
    public static final C7516a f30112b = new C7516a(null);

    /* renamed from: c */
    private final AbstractC7521e f30113c;

    /* renamed from: h.i0.m.a$a */
    /* loaded from: classes2.dex */
    public static final class C7516a {
        private C7516a() {
        }

        public /* synthetic */ C7516a(C7256g c7256g) {
            this();
        }
    }

    public C7515a(AbstractC7521e abstractC7521e) {
        C7261l.m1863e(abstractC7521e, "trustRootIndex");
        this.f30113c = abstractC7521e;
    }

    /* renamed from: b */
    private final boolean m873b(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!C7261l.m1867a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p446h.p447i0.p459m.AbstractC7518c
    /* renamed from: a */
    public List<Certificate> mo872a(List<? extends Certificate> list, String str) {
        C7261l.m1863e(list, "chain");
        C7261l.m1863e(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        C7261l.m1864d(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            Objects.requireNonNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate mo864a = this.f30113c.mo864a(x509Certificate);
            if (mo864a == null) {
                Iterator it = arrayDeque.iterator();
                C7261l.m1864d(it, "queue.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    Objects.requireNonNull(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (m873b(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
            if (arrayList.size() > 1 || (!C7261l.m1867a(x509Certificate, mo864a))) {
                arrayList.add(mo864a);
            }
            if (m873b(mo864a, mo864a)) {
                return arrayList;
            }
            z = true;
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C7515a) && C7261l.m1867a(((C7515a) obj).f30113c, this.f30113c);
    }

    public int hashCode() {
        return this.f30113c.hashCode();
    }
}
