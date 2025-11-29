package p451h;

import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p430s.C7520t;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7614v;
import p451h.p452k0.p464m.AbstractC7866c;
import p466i.C7955i;

/* renamed from: h.g */
/* loaded from: classes2.dex */
public final class C7670g {

    /* renamed from: c */
    private final Set<C7673c> f30175c;

    /* renamed from: d */
    private final AbstractC7866c f30176d;

    /* renamed from: b */
    public static final C7672b f30174b = new C7672b(null);

    /* renamed from: a */
    public static final C7670g f30173a = new C7671a().m1678a();

    /* renamed from: h.g$a */
    /* loaded from: classes2.dex */
    public static final class C7671a {

        /* renamed from: a */
        private final List<C7673c> f30177a = new ArrayList();

        /* renamed from: a */
        public final C7670g m1678a() {
            Set m2070P;
            m2070P = C7520t.m2070P(this.f30177a);
            return new C7670g(m2070P, null, 2, null);
        }
    }

    /* renamed from: h.g$b */
    /* loaded from: classes2.dex */
    public static final class C7672b {
        private C7672b() {
        }

        public /* synthetic */ C7672b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final String m1677a(Certificate certificate) {
            C7603l.m1980e(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return "sha256/" + m1675c((X509Certificate) certificate).mo528a();
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        /* renamed from: b */
        public final C7955i m1676b(X509Certificate x509Certificate) {
            C7603l.m1980e(x509Certificate, "$this$sha1Hash");
            C7955i.C7956a c7956a = C7955i.f31122b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            C7603l.m1981d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            C7603l.m1981d(encoded, "publicKey.encoded");
            return C7955i.C7956a.m627f(c7956a, encoded, 0, 0, 3, null).m637q();
        }

        /* renamed from: c */
        public final C7955i m1675c(X509Certificate x509Certificate) {
            C7603l.m1980e(x509Certificate, "$this$sha256Hash");
            C7955i.C7956a c7956a = C7955i.f31122b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            C7603l.m1981d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            C7603l.m1981d(encoded, "publicKey.encoded");
            return C7955i.C7956a.m627f(c7956a, encoded, 0, 0, 3, null).m636r();
        }
    }

    /* renamed from: h.g$c */
    /* loaded from: classes2.dex */
    public static final class C7673c {

        /* renamed from: a */
        private final String f30178a;

        /* renamed from: b */
        private final String f30179b;

        /* renamed from: c */
        private final C7955i f30180c;

        /* renamed from: a */
        public final C7955i m1674a() {
            return this.f30180c;
        }

        /* renamed from: b */
        public final String m1673b() {
            return this.f30179b;
        }

        /* renamed from: c */
        public final boolean m1672c(String str) {
            boolean m2274A;
            boolean m2274A2;
            boolean m2266r;
            int m2238U;
            boolean m2266r2;
            C7603l.m1980e(str, "hostname");
            m2274A = C7464p.m2274A(this.f30178a, "**.", false, 2, null);
            if (m2274A) {
                int length = this.f30178a.length() - 3;
                int length2 = str.length() - length;
                m2266r2 = C7464p.m2266r(str, str.length() - length, this.f30178a, 3, length, false, 16, null);
                if (!m2266r2) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                m2274A2 = C7464p.m2274A(this.f30178a, "*.", false, 2, null);
                if (!m2274A2) {
                    return C7603l.m1984a(str, this.f30178a);
                }
                int length3 = this.f30178a.length() - 1;
                int length4 = str.length() - length3;
                m2266r = C7464p.m2266r(str, str.length() - length3, this.f30178a, 1, length3, false, 16, null);
                if (!m2266r) {
                    return false;
                }
                m2238U = C7465q.m2238U(str, '.', length4 - 1, false, 4, null);
                if (m2238U != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C7673c)) {
                return false;
            }
            C7673c c7673c = (C7673c) obj;
            return !(C7603l.m1984a(this.f30178a, c7673c.f30178a) ^ true) && !(C7603l.m1984a(this.f30179b, c7673c.f30179b) ^ true) && !(C7603l.m1984a(this.f30180c, c7673c.f30180c) ^ true);
        }

        public int hashCode() {
            return (((this.f30178a.hashCode() * 31) + this.f30179b.hashCode()) * 31) + this.f30180c.hashCode();
        }

        public String toString() {
            return this.f30179b + '/' + this.f30180c.mo528a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.g$d */
    /* loaded from: classes2.dex */
    public static final class C7674d extends AbstractC7605m implements AbstractC7567a<List<? extends X509Certificate>> {

        /* renamed from: c */
        final /* synthetic */ List f30182c;

        /* renamed from: d */
        final /* synthetic */ String f30183d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7674d(List list, String str) {
            super(0);
            this.f30182c = list;
            this.f30183d = str;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final List<X509Certificate> mo851b() {
            List<Certificate> list;
            int m2090q;
            AbstractC7866c m1680d = C7670g.this.m1680d();
            if (m1680d == null || (list = m1680d.mo972a(this.f30182c, this.f30183d)) == null) {
                list = this.f30182c;
            }
            m2090q = C7513m.m2090q(list, 10);
            ArrayList arrayList = new ArrayList(m2090q);
            for (Certificate certificate : list) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C7670g(Set<C7673c> set, AbstractC7866c abstractC7866c) {
        C7603l.m1980e(set, "pins");
        this.f30175c = set;
        this.f30176d = abstractC7866c;
    }

    public /* synthetic */ C7670g(Set set, AbstractC7866c abstractC7866c, int i, C7598g c7598g) {
        this(set, (i & 2) != 0 ? null : abstractC7866c);
    }

    /* renamed from: a */
    public final void m1683a(String str, List<? extends Certificate> list) {
        C7603l.m1980e(str, "hostname");
        C7603l.m1980e(list, "peerCertificates");
        m1682b(str, new C7674d(list, str));
    }

    /* renamed from: b */
    public final void m1682b(String str, AbstractC7567a<? extends List<? extends X509Certificate>> abstractC7567a) {
        C7603l.m1980e(str, "hostname");
        C7603l.m1980e(abstractC7567a, "cleanedPeerCertificatesFn");
        List<C7673c> m1681c = m1681c(str);
        if (m1681c.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> mo851b = abstractC7567a.mo851b();
        for (X509Certificate x509Certificate : mo851b) {
            C7955i c7955i = null;
            C7955i c7955i2 = null;
            for (C7673c c7673c : m1681c) {
                String m1673b = c7673c.m1673b();
                int hashCode = m1673b.hashCode();
                if (hashCode != -903629273) {
                    if (hashCode == 3528965 && m1673b.equals("sha1")) {
                        if (c7955i2 == null) {
                            c7955i2 = f30174b.m1676b(x509Certificate);
                        }
                        if (C7603l.m1984a(c7673c.m1674a(), c7955i2)) {
                            return;
                        }
                    }
                    throw new AssertionError("unsupported hashAlgorithm: " + c7673c.m1673b());
                } else if (!m1673b.equals("sha256")) {
                    throw new AssertionError("unsupported hashAlgorithm: " + c7673c.m1673b());
                } else {
                    if (c7955i == null) {
                        c7955i = f30174b.m1675c(x509Certificate);
                    }
                    if (C7603l.m1984a(c7673c.m1674a(), c7955i)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : mo851b) {
            sb.append("\n    ");
            sb.append(f30174b.m1677a(x509Certificate2));
            sb.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            C7603l.m1981d(subjectDN, "element.subjectDN");
            sb.append(subjectDN.getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (C7673c c7673c2 : m1681c) {
            sb.append("\n    ");
            sb.append(c7673c2);
        }
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb2);
    }

    /* renamed from: c */
    public final List<C7673c> m1681c(String str) {
        List<C7673c> m2100g;
        C7603l.m1980e(str, "hostname");
        Set<C7673c> set = this.f30175c;
        m2100g = C7512l.m2100g();
        for (Object obj : set) {
            if (((C7673c) obj).m1672c(str)) {
                if (m2100g.isEmpty()) {
                    m2100g = new ArrayList<>();
                }
                C7614v.m1956b(m2100g).add(obj);
            }
        }
        return m2100g;
    }

    /* renamed from: d */
    public final AbstractC7866c m1680d() {
        return this.f30176d;
    }

    /* renamed from: e */
    public final C7670g m1679e(AbstractC7866c abstractC7866c) {
        C7603l.m1980e(abstractC7866c, "certificateChainCleaner");
        return C7603l.m1984a(this.f30176d, abstractC7866c) ? this : new C7670g(this.f30175c, abstractC7866c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7670g) {
            C7670g c7670g = (C7670g) obj;
            if (C7603l.m1984a(c7670g.f30175c, this.f30175c) && C7603l.m1984a(c7670g.f30176d, this.f30176d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (1517 + this.f30175c.hashCode()) * 41;
        AbstractC7866c abstractC7866c = this.f30176d;
        return hashCode + (abstractC7866c != null ? abstractC7866c.hashCode() : 0);
    }
}
