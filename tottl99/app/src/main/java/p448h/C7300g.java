package p448h;

import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p427s.C7151t;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7244u;
import p448h.p449i0.p461m.AbstractC7491c;
import p462i.C7562i;

/* renamed from: h.g */
/* loaded from: classes2.dex */
public final class C7300g {

    /* renamed from: c */
    private final Set<C7303c> f26567c;

    /* renamed from: d */
    private final AbstractC7491c f26568d;

    /* renamed from: b */
    public static final C7302b f26566b = new C7302b(null);

    /* renamed from: a */
    public static final C7300g f26565a = new C7301a().mo25299a();

    /* renamed from: h.g$a */
    /* loaded from: classes2.dex */
    public static final class C7301a {

        /* renamed from: a */
        private final List<C7303c> f26569a = new ArrayList();

        /* renamed from: a */
        public final C7300g mo25299a() {
            Set m30511M;
            m30511M = C7151t.m30511M(this.f26569a);
            return new C7300g(m30511M, null, 2, null);
        }
    }

    /* renamed from: h.g$b */
    /* loaded from: classes2.dex */
    public static final class C7302b {
        private C7302b() {
        }

        public /* synthetic */ C7302b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final String mo25300a(Certificate certificate) {
            C7234l.m30617e(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return "sha256/" + mo25302c((X509Certificate) certificate).mo26052a();
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        /* renamed from: b */
        public final C7562i mo25301b(X509Certificate x509Certificate) {
            C7234l.m30617e(x509Certificate, "$this$sha1Hash");
            C7562i.C7563a c7563a = C7562i.f27404b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            C7234l.m30616d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            C7234l.m30616d(encoded, "publicKey.encoded");
            return C7562i.C7563a.m32158f(c7563a, encoded, 0, 0, 3, null).mo26071q();
        }

        /* renamed from: c */
        public final C7562i mo25302c(X509Certificate x509Certificate) {
            C7234l.m30617e(x509Certificate, "$this$sha256Hash");
            C7562i.C7563a c7563a = C7562i.f27404b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            C7234l.m30616d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            C7234l.m30616d(encoded, "publicKey.encoded");
            return C7562i.C7563a.m32158f(c7563a, encoded, 0, 0, 3, null).mo26072r();
        }
    }

    /* renamed from: h.g$c */
    /* loaded from: classes2.dex */
    public static final class C7303c {

        /* renamed from: a */
        private final String f26570a;

        /* renamed from: b */
        private final String f26571b;

        /* renamed from: c */
        private final C7562i f26572c;

        /* renamed from: a */
        public final C7562i mo25303a() {
            return this.f26572c;
        }

        /* renamed from: b */
        public final String mo25304b() {
            return this.f26571b;
        }

        /* renamed from: c */
        public final boolean mo25305c(String str) {
            boolean m30328z;
            boolean m30328z2;
            boolean m30319q;
            int m30348T;
            boolean m30319q2;
            C7234l.m30617e(str, "hostname");
            m30328z = C7095p.m30328z(this.f26570a, "**.", false, 2, null);
            if (m30328z) {
                int length = this.f26570a.length() - 3;
                int length2 = str.length() - length;
                m30319q2 = C7095p.m30319q(str, str.length() - length, this.f26570a, 3, length, false, 16, null);
                if (!m30319q2) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                m30328z2 = C7095p.m30328z(this.f26570a, "*.", false, 2, null);
                if (!m30328z2) {
                    return C7234l.m30613a(str, this.f26570a);
                }
                int length3 = this.f26570a.length() - 1;
                int length4 = str.length() - length3;
                m30319q = C7095p.m30319q(str, str.length() - length3, this.f26570a, 1, length3, false, 16, null);
                if (!m30319q) {
                    return false;
                }
                m30348T = C7096q.m30348T(str, '.', length4 - 1, false, 4, null);
                if (m30348T != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C7303c)) {
                return false;
            }
            C7303c c7303c = (C7303c) obj;
            return !(C7234l.m30613a(this.f26570a, c7303c.f26570a) ^ true) && !(C7234l.m30613a(this.f26571b, c7303c.f26571b) ^ true) && !(C7234l.m30613a(this.f26572c, c7303c.f26572c) ^ true);
        }

        public int hashCode() {
            return (((this.f26570a.hashCode() * 31) + this.f26571b.hashCode()) * 31) + this.f26572c.hashCode();
        }

        public String toString() {
            return this.f26571b + '/' + this.f26572c.mo26052a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.g$d */
    /* loaded from: classes2.dex */
    public static final class C7304d extends AbstractC7236m implements AbstractC7198a<List<? extends X509Certificate>> {

        /* renamed from: c */
        final /* synthetic */ List f26574c;

        /* renamed from: d */
        final /* synthetic */ String f26575d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7304d(List list, String str) {
            super(0);
            this.f26574c = list;
            this.f26575d = str;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: d */
        public final List<X509Certificate> mo21221b() {
            List<Certificate> list;
            int m30495p;
            AbstractC7491c mo25295d = C7300g.this.mo25295d();
            if (mo25295d == null || (list = mo25295d.mo25774a(this.f26574c, this.f26575d)) == null) {
                list = this.f26574c;
            }
            m30495p = C7144m.m30495p(list, 10);
            ArrayList arrayList = new ArrayList(m30495p);
            for (Certificate certificate : list) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C7300g(Set<C7303c> set, AbstractC7491c abstractC7491c) {
        C7234l.m30617e(set, "pins");
        this.f26567c = set;
        this.f26568d = abstractC7491c;
    }

    public /* synthetic */ C7300g(Set set, AbstractC7491c abstractC7491c, int i, C7229g c7229g) {
        this(set, (i & 2) != 0 ? null : abstractC7491c);
    }

    /* renamed from: a */
    public final void mo25292a(String str, List<? extends Certificate> list) {
        C7234l.m30617e(str, "hostname");
        C7234l.m30617e(list, "peerCertificates");
        mo25293b(str, new C7304d(list, str));
    }

    /* renamed from: b */
    public final void mo25293b(String str, AbstractC7198a<? extends List<? extends X509Certificate>> abstractC7198a) {
        C7234l.m30617e(str, "hostname");
        C7234l.m30617e(abstractC7198a, "cleanedPeerCertificatesFn");
        List<C7303c> mo25294c = mo25294c(str);
        if (mo25294c.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> mo21221b = abstractC7198a.mo21221b();
        for (X509Certificate x509Certificate : mo21221b) {
            C7562i c7562i = null;
            C7562i c7562i2 = null;
            for (C7303c c7303c : mo25294c) {
                String mo25304b = c7303c.mo25304b();
                int hashCode = mo25304b.hashCode();
                if (hashCode != -903629273) {
                    if (hashCode == 3528965 && mo25304b.equals("sha1")) {
                        if (c7562i2 == null) {
                            c7562i2 = f26566b.mo25301b(x509Certificate);
                        }
                        if (C7234l.m30613a(c7303c.mo25303a(), c7562i2)) {
                            return;
                        }
                    }
                    throw new AssertionError("unsupported hashAlgorithm: " + c7303c.mo25304b());
                } else if (!mo25304b.equals("sha256")) {
                    throw new AssertionError("unsupported hashAlgorithm: " + c7303c.mo25304b());
                } else {
                    if (c7562i == null) {
                        c7562i = f26566b.mo25302c(x509Certificate);
                    }
                    if (C7234l.m30613a(c7303c.mo25303a(), c7562i)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : mo21221b) {
            sb.append("\n    ");
            sb.append(f26566b.mo25300a(x509Certificate2));
            sb.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            C7234l.m30616d(subjectDN, "element.subjectDN");
            sb.append(subjectDN.getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (C7303c c7303c2 : mo25294c) {
            sb.append("\n    ");
            sb.append(c7303c2);
        }
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb2);
    }

    /* renamed from: c */
    public final List<C7303c> mo25294c(String str) {
        List<C7303c> m30485f;
        C7234l.m30617e(str, "hostname");
        Set<C7303c> set = this.f26567c;
        m30485f = C7143l.m30485f();
        for (Object obj : set) {
            if (((C7303c) obj).mo25305c(str)) {
                if (m30485f.isEmpty()) {
                    m30485f = new ArrayList<>();
                }
                C7244u.m30641b(m30485f).add(obj);
            }
        }
        return m30485f;
    }

    /* renamed from: d */
    public final AbstractC7491c mo25295d() {
        return this.f26568d;
    }

    /* renamed from: e */
    public final C7300g mo25296e(AbstractC7491c abstractC7491c) {
        C7234l.m30617e(abstractC7491c, "certificateChainCleaner");
        return C7234l.m30613a(this.f26568d, abstractC7491c) ? this : new C7300g(this.f26567c, abstractC7491c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7300g) {
            C7300g c7300g = (C7300g) obj;
            if (C7234l.m30613a(c7300g.f26567c, this.f26567c) && C7234l.m30613a(c7300g.f26568d, this.f26568d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (1517 + this.f26567c.hashCode()) * 41;
        AbstractC7491c abstractC7491c = this.f26568d;
        return hashCode + (abstractC7491c != null ? abstractC7491c.hashCode() : 0);
    }
}
