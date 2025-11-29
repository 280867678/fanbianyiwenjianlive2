package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.C7516c;
import okhttp3.internal.p354h.CertificateChainCleaner;
import okio.ByteString;

/* renamed from: okhttp3.g */
/* loaded from: classes2.dex */
public final class CertificatePinner {

    /* renamed from: a */
    public static final CertificatePinner f36512a = new C7502a().m1731a();

    /* renamed from: b */
    private final Set<C7503b> f36513b;
    @Nullable

    /* renamed from: c */
    private final CertificateChainCleaner f36514c;

    CertificatePinner(Set<C7503b> set, @Nullable CertificateChainCleaner cVar) {
        this.f36513b = set;
        this.f36514c = cVar;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CertificatePinner) {
            CertificatePinner gVar = (CertificatePinner) obj;
            if (C7516c.m1639a(this.f36514c, gVar.f36514c) && this.f36513b.equals(gVar.f36513b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        CertificateChainCleaner cVar = this.f36514c;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f36513b.hashCode();
    }

    /* renamed from: a */
    public void m1737a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<C7503b> a = m1738a(str);
        if (!a.isEmpty()) {
            CertificateChainCleaner cVar = this.f36514c;
            if (cVar != null) {
                list = cVar.mo1441a(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                int size2 = a.size();
                ByteString byteString = null;
                ByteString byteString2 = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    C7503b bVar = a.get(i2);
                    if (bVar.f36519c.equals("sha256/")) {
                        if (byteString == null) {
                            byteString = m1732b(x509Certificate);
                        }
                        if (bVar.f36520d.equals(byteString)) {
                            return;
                        }
                    } else if (bVar.f36519c.equals("sha1/")) {
                        if (byteString2 == null) {
                            byteString2 = m1734a(x509Certificate);
                        }
                        if (bVar.f36520d.equals(byteString2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f36519c);
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Certificate pinning failure!");
            sb.append("\n  Peer certificate chain:");
            int size3 = list.size();
            for (int i3 = 0; i3 < size3; i3++) {
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
                sb.append("\n    ");
                sb.append(m1735a((Certificate) x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            int size4 = a.size();
            for (int i4 = 0; i4 < size4; i4++) {
                sb.append("\n    ");
                sb.append(a.get(i4));
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
    }

    /* renamed from: a */
    public void m1736a(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        m1737a(str, Arrays.asList(certificateArr));
    }

    /* renamed from: a */
    List<C7503b> m1738a(String str) {
        List<C7503b> emptyList = Collections.emptyList();
        for (C7503b bVar : this.f36513b) {
            if (bVar.m1729a(str)) {
                if (emptyList.isEmpty()) {
                    emptyList = new ArrayList<>();
                }
                emptyList.add(bVar);
            }
        }
        return emptyList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CertificatePinner m1733a(@Nullable CertificateChainCleaner cVar) {
        return C7516c.m1639a(this.f36514c, cVar) ? this : new CertificatePinner(this.f36513b, cVar);
    }

    /* renamed from: a */
    public static String m1735a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + m1732b((X509Certificate) certificate).base64();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    /* renamed from: a */
    static ByteString m1734a(X509Certificate x509Certificate) {
        return ByteString.m824of(x509Certificate.getPublicKey().getEncoded()).sha1();
    }

    /* renamed from: b */
    static ByteString m1732b(X509Certificate x509Certificate) {
        return ByteString.m824of(x509Certificate.getPublicKey().getEncoded()).sha256();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificatePinner.java */
    /* renamed from: okhttp3.g$b */
    /* loaded from: classes2.dex */
    public static final class C7503b {

        /* renamed from: e */
        private static final String f36516e = "*.";

        /* renamed from: a */
        final String f36517a;

        /* renamed from: b */
        final String f36518b;

        /* renamed from: c */
        final String f36519c;

        /* renamed from: d */
        final ByteString f36520d;

        C7503b(String str, String str2) {
            String str3;
            this.f36517a = str;
            if (str.startsWith(f36516e)) {
                str3 = HttpUrl.m1008h("http://" + str.substring(2)).m1007i();
            } else {
                str3 = HttpUrl.m1008h("http://" + str).m1007i();
            }
            this.f36518b = str3;
            if (str2.startsWith("sha1/")) {
                this.f36519c = "sha1/";
                this.f36520d = ByteString.decodeBase64(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.f36519c = "sha256/";
                this.f36520d = ByteString.decodeBase64(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
            }
            if (this.f36520d == null) {
                throw new IllegalArgumentException("pins must be base64: " + str2);
            }
        }

        /* renamed from: a */
        boolean m1729a(String str) {
            if (!this.f36517a.startsWith(f36516e)) {
                return str.equals(this.f36518b);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.f36518b.length()) {
                String str2 = this.f36518b;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C7503b) {
                C7503b bVar = (C7503b) obj;
                if (this.f36517a.equals(bVar.f36517a) && this.f36519c.equals(bVar.f36519c) && this.f36520d.equals(bVar.f36520d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f36517a.hashCode()) * 31) + this.f36519c.hashCode()) * 31) + this.f36520d.hashCode();
        }

        public String toString() {
            return this.f36519c + this.f36520d.base64();
        }
    }

    /* compiled from: CertificatePinner.java */
    /* renamed from: okhttp3.g$a */
    /* loaded from: classes2.dex */
    public static final class C7502a {

        /* renamed from: a */
        private final List<C7503b> f36515a = new ArrayList();

        /* renamed from: a */
        public C7502a m1730a(String str, String... strArr) {
            if (str != null) {
                for (String str2 : strArr) {
                    this.f36515a.add(new C7503b(str, str2));
                }
                return this;
            }
            throw new NullPointerException("pattern == null");
        }

        /* renamed from: a */
        public CertificatePinner m1731a() {
            return new CertificatePinner(new LinkedHashSet(this.f36515a), null);
        }
    }
}
