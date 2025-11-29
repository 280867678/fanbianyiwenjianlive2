package p446h;

import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p425s.C7178t;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7271u;
import p446h.p447i0.p459m.AbstractC7518c;
import p460i.C7589i;

/* renamed from: h.g */
/* loaded from: classes2.dex */
public final class C7327g {

    /* renamed from: c */
    private final Set<C7330c> f29416c;

    /* renamed from: d */
    private final AbstractC7518c f29417d;

    /* renamed from: b */
    public static final C7329b f29415b = new C7329b(null);

    /* renamed from: a */
    public static final C7327g f29414a = new C7328a().m1567a();

    /* renamed from: h.g$a */
    /* loaded from: classes2.dex */
    public static final class C7328a {

        /* renamed from: a */
        private final List<C7330c> f29418a = new ArrayList();

        /* renamed from: a */
        public final C7327g m1567a() {
            Set m1955M;
            m1955M = C7178t.m1955M(this.f29418a);
            return new C7327g(m1955M, null, 2, null);
        }
    }

    /* renamed from: h.g$b */
    /* loaded from: classes2.dex */
    public static final class C7329b {
        private C7329b() {
        }

        public /* synthetic */ C7329b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final String m1566a(Certificate certificate) {
            C7261l.m1863e(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return "sha256/" + m1564c((X509Certificate) certificate).mo498a();
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        /* renamed from: b */
        public final C7589i m1565b(X509Certificate x509Certificate) {
            C7261l.m1863e(x509Certificate, "$this$sha1Hash");
            C7589i.C7590a c7590a = C7589i.f30253b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            C7261l.m1864d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            C7261l.m1864d(encoded, "publicKey.encoded");
            return C7589i.C7590a.m589f(c7590a, encoded, 0, 0, 3, null).m599q();
        }

        /* renamed from: c */
        public final C7589i m1564c(X509Certificate x509Certificate) {
            C7261l.m1863e(x509Certificate, "$this$sha256Hash");
            C7589i.C7590a c7590a = C7589i.f30253b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            C7261l.m1864d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            C7261l.m1864d(encoded, "publicKey.encoded");
            return C7589i.C7590a.m589f(c7590a, encoded, 0, 0, 3, null).m598r();
        }
    }

    /* renamed from: h.g$c */
    /* loaded from: classes2.dex */
    public static final class C7330c {

        /* renamed from: a */
        private final String f29419a;

        /* renamed from: b */
        private final String f29420b;

        /* renamed from: c */
        private final C7589i f29421c;

        /* renamed from: a */
        public final C7589i m1563a() {
            return this.f29421c;
        }

        /* renamed from: b */
        public final String m1562b() {
            return this.f29420b;
        }

        /* renamed from: c */
        public final boolean m1561c(String str) {
            boolean m2132z;
            boolean m2132z2;
            boolean m2141q;
            int m2112T;
            boolean m2141q2;
            C7261l.m1863e(str, "hostname");
            m2132z = C7122p.m2132z(this.f29419a, "**.", false, 2, null);
            if (m2132z) {
                int length = this.f29419a.length() - 3;
                int length2 = str.length() - length;
                m2141q2 = C7122p.m2141q(str, str.length() - length, this.f29419a, 3, length, false, 16, null);
                if (!m2141q2) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                m2132z2 = C7122p.m2132z(this.f29419a, "*.", false, 2, null);
                if (!m2132z2) {
                    return C7261l.m1867a(str, this.f29419a);
                }
                int length3 = this.f29419a.length() - 1;
                int length4 = str.length() - length3;
                m2141q = C7122p.m2141q(str, str.length() - length3, this.f29419a, 1, length3, false, 16, null);
                if (!m2141q) {
                    return false;
                }
                m2112T = C7123q.m2112T(str, '.', length4 - 1, false, 4, null);
                if (m2112T != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C7330c)) {
                return false;
            }
            C7330c c7330c = (C7330c) obj;
            return !(C7261l.m1867a(this.f29419a, c7330c.f29419a) ^ true) && !(C7261l.m1867a(this.f29420b, c7330c.f29420b) ^ true) && !(C7261l.m1867a(this.f29421c, c7330c.f29421c) ^ true);
        }

        public int hashCode() {
            return (((this.f29419a.hashCode() * 31) + this.f29420b.hashCode()) * 31) + this.f29421c.hashCode();
        }

        public String toString() {
            return this.f29420b + '/' + this.f29421c.mo498a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.g$d */
    /* loaded from: classes2.dex */
    public static final class C7331d extends AbstractC7263m implements AbstractC7225a<List<? extends X509Certificate>> {

        /* renamed from: c */
        final /* synthetic */ List f29423c;

        /* renamed from: d */
        final /* synthetic */ String f29424d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7331d(List list, String str) {
            super(0);
            this.f29423c = list;
            this.f29424d = str;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: d */
        public final List<X509Certificate> mo803b() {
            List<Certificate> list;
            int m1971p;
            AbstractC7518c m1569d = C7327g.this.m1569d();
            if (m1569d == null || (list = m1569d.mo872a(this.f29423c, this.f29424d)) == null) {
                list = this.f29423c;
            }
            m1971p = C7171m.m1971p(list, 10);
            ArrayList arrayList = new ArrayList(m1971p);
            for (Certificate certificate : list) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C7327g(Set<C7330c> set, AbstractC7518c abstractC7518c) {
        C7261l.m1863e(set, "pins");
        this.f29416c = set;
        this.f29417d = abstractC7518c;
    }

    public /* synthetic */ C7327g(Set set, AbstractC7518c abstractC7518c, int i, C7256g c7256g) {
        this(set, (i & 2) != 0 ? null : abstractC7518c);
    }

    /* renamed from: a */
    public final void m1572a(String str, List<? extends Certificate> list) {
        C7261l.m1863e(str, "hostname");
        C7261l.m1863e(list, "peerCertificates");
        m1571b(str, new C7331d(list, str));
    }

    /* renamed from: b */
    public final void m1571b(String str, AbstractC7225a<? extends List<? extends X509Certificate>> abstractC7225a) {
        C7261l.m1863e(str, "hostname");
        C7261l.m1863e(abstractC7225a, "cleanedPeerCertificatesFn");
        List<C7330c> m1570c = m1570c(str);
        if (m1570c.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> mo803b = abstractC7225a.mo803b();
        for (X509Certificate x509Certificate : mo803b) {
            C7589i c7589i = null;
            C7589i c7589i2 = null;
            for (C7330c c7330c : m1570c) {
                String m1562b = c7330c.m1562b();
                int hashCode = m1562b.hashCode();
                if (hashCode != -903629273) {
                    if (hashCode == 3528965 && m1562b.equals("sha1")) {
                        if (c7589i2 == null) {
                            c7589i2 = f29415b.m1565b(x509Certificate);
                        }
                        if (C7261l.m1867a(c7330c.m1563a(), c7589i2)) {
                            return;
                        }
                    }
                    throw new AssertionError("unsupported hashAlgorithm: " + c7330c.m1562b());
                } else if (!m1562b.equals("sha256")) {
                    throw new AssertionError("unsupported hashAlgorithm: " + c7330c.m1562b());
                } else {
                    if (c7589i == null) {
                        c7589i = f29415b.m1564c(x509Certificate);
                    }
                    if (C7261l.m1867a(c7330c.m1563a(), c7589i)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : mo803b) {
            sb.append("\n    ");
            sb.append(f29415b.m1566a(x509Certificate2));
            sb.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            C7261l.m1864d(subjectDN, "element.subjectDN");
            sb.append(subjectDN.getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (C7330c c7330c2 : m1570c) {
            sb.append("\n    ");
            sb.append(c7330c2);
        }
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb2);
    }

    /* renamed from: c */
    public final List<C7330c> m1570c(String str) {
        List<C7330c> m1981f;
        C7261l.m1863e(str, "hostname");
        Set<C7330c> set = this.f29416c;
        m1981f = C7170l.m1981f();
        for (Object obj : set) {
            if (((C7330c) obj).m1561c(str)) {
                if (m1981f.isEmpty()) {
                    m1981f = new ArrayList<>();
                }
                C7271u.m1839b(m1981f).add(obj);
            }
        }
        return m1981f;
    }

    /* renamed from: d */
    public final AbstractC7518c m1569d() {
        return this.f29417d;
    }

    /* renamed from: e */
    public final C7327g m1568e(AbstractC7518c abstractC7518c) {
        C7261l.m1863e(abstractC7518c, "certificateChainCleaner");
        return C7261l.m1867a(this.f29417d, abstractC7518c) ? this : new C7327g(this.f29416c, abstractC7518c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7327g) {
            C7327g c7327g = (C7327g) obj;
            if (C7261l.m1867a(c7327g.f29416c, this.f29416c) && C7261l.m1867a(c7327g.f29417d, this.f29417d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (1517 + this.f29416c.hashCode()) * 41;
        AbstractC7518c abstractC7518c = this.f29417d;
        return hashCode + (abstractC7518c != null ? abstractC7518c.hashCode() : 0);
    }
}
