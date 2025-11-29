package p451h.p452k0.p464m;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.m.a */
/* loaded from: classes2.dex */
public final class C7863a extends AbstractC7866c {

    /* renamed from: b */
    public static final C7864a f30875b = new C7864a(null);

    /* renamed from: c */
    private final AbstractC7869e f30876c;

    /* renamed from: h.k0.m.a$a */
    /* loaded from: classes2.dex */
    public static final class C7864a {
        private C7864a() {
        }

        public /* synthetic */ C7864a(C7598g c7598g) {
            this();
        }
    }

    public C7863a(AbstractC7869e abstractC7869e) {
        C7603l.m1980e(abstractC7869e, "trustRootIndex");
        this.f30876c = abstractC7869e;
    }

    /* renamed from: b */
    private final boolean m973b(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!C7603l.m1984a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p451h.p452k0.p464m.AbstractC7866c
    /* renamed from: a */
    public List<Certificate> mo972a(List<? extends Certificate> list, String str) {
        C7603l.m1980e(list, "chain");
        C7603l.m1980e(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        C7603l.m1981d(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            Objects.requireNonNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate mo964a = this.f30876c.mo964a(x509Certificate);
            if (mo964a == null) {
                Iterator it = arrayDeque.iterator();
                C7603l.m1981d(it, "queue.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    Objects.requireNonNull(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (m973b(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
            if (arrayList.size() > 1 || (!C7603l.m1984a(x509Certificate, mo964a))) {
                arrayList.add(mo964a);
            }
            if (m973b(mo964a, mo964a)) {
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
        return (obj instanceof C7863a) && C7603l.m1984a(((C7863a) obj).f30876c, this.f30876c);
    }

    public int hashCode() {
        return this.f30876c.hashCode();
    }
}
