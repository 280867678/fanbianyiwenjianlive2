package p054c.p055a.p064i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* renamed from: c.a.i.e */
/* loaded from: classes.dex */
public abstract class TrustRootIndex {
    /* renamed from: a */
    public abstract X509Certificate mo21197a(X509Certificate x509Certificate);

    /* renamed from: a */
    public static TrustRootIndex m21199a(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C0870a(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return m21198a(x509TrustManager.getAcceptedIssuers());
        }
    }

    /* renamed from: a */
    public static TrustRootIndex m21198a(X509Certificate... x509CertificateArr) {
        return new C0871b(x509CertificateArr);
    }

    /* compiled from: TrustRootIndex.java */
    /* renamed from: c.a.i.e$a */
    /* loaded from: classes.dex */
    static final class C0870a extends TrustRootIndex {

        /* renamed from: a */
        private final X509TrustManager f4802a;

        /* renamed from: b */
        private final Method f4803b;

        C0870a(X509TrustManager x509TrustManager, Method method) {
            this.f4803b = method;
            this.f4802a = x509TrustManager;
        }

        @Override // p054c.p055a.p064i.TrustRootIndex
        /* renamed from: a */
        public X509Certificate mo21197a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f4803b.invoke(this.f4802a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException unused2) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0870a)) {
                return false;
            }
            C0870a aVar = (C0870a) obj;
            return this.f4802a.equals(aVar.f4802a) && this.f4803b.equals(aVar.f4803b);
        }

        public int hashCode() {
            return this.f4802a.hashCode() + (this.f4803b.hashCode() * 31);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TrustRootIndex.java */
    /* renamed from: c.a.i.e$b */
    /* loaded from: classes.dex */
    public static final class C0871b extends TrustRootIndex {

        /* renamed from: a */
        private final Map<X500Principal, Set<X509Certificate>> f4804a = new LinkedHashMap();

        C0871b(X509Certificate... x509CertificateArr) {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                Set<X509Certificate> set = this.f4804a.get(subjectX500Principal);
                if (set == null) {
                    set = new LinkedHashSet<>(1);
                    this.f4804a.put(subjectX500Principal, set);
                }
                set.add(x509Certificate);
            }
        }

        @Override // p054c.p055a.p064i.TrustRootIndex
        /* renamed from: a */
        public X509Certificate mo21197a(X509Certificate x509Certificate) {
            Set<X509Certificate> set = this.f4804a.get(x509Certificate.getIssuerX500Principal());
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
            return (obj instanceof C0871b) && ((C0871b) obj).f4804a.equals(this.f4804a);
        }

        public int hashCode() {
            return this.f4804a.hashCode();
        }
    }
}
