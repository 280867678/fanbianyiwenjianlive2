package p448h.p449i0.p461m;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.m.a */
/* loaded from: classes2.dex */
public final class C7488a extends AbstractC7491c {

    /* renamed from: b */
    public static final C7489a f27263b = new C7489a(null);

    /* renamed from: c */
    private final AbstractC7494e f27264c;

    /* renamed from: h.i0.m.a$a */
    /* loaded from: classes2.dex */
    public static final class C7489a {
        private C7489a() {
        }

        public /* synthetic */ C7489a(C7229g c7229g) {
            this();
        }
    }

    public C7488a(AbstractC7494e abstractC7494e) {
        C7234l.m30617e(abstractC7494e, "trustRootIndex");
        this.f27264c = abstractC7494e;
    }

    /* renamed from: b */
    private final boolean m31790b(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!C7234l.m30613a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p448h.p449i0.p461m.AbstractC7491c
    /* renamed from: a */
    public List<Certificate> mo25774a(List<? extends Certificate> list, String str) {
        C7234l.m30617e(list, "chain");
        C7234l.m30617e(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        C7234l.m30616d(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            Objects.requireNonNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate mo25740a = this.f27264c.mo25740a(x509Certificate);
            if (mo25740a == null) {
                Iterator it = arrayDeque.iterator();
                C7234l.m30616d(it, "queue.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    Objects.requireNonNull(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (m31790b(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
            if (arrayList.size() > 1 || (!C7234l.m30613a(x509Certificate, mo25740a))) {
                arrayList.add(mo25740a);
            }
            if (m31790b(mo25740a, mo25740a)) {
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
        return (obj instanceof C7488a) && C7234l.m30613a(((C7488a) obj).f27264c, this.f27264c);
    }

    public int hashCode() {
        return this.f27264c.hashCode();
    }
}
