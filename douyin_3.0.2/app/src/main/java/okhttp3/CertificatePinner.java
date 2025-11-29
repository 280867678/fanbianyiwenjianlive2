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
import okhttp3.internal.C6448c;
import okhttp3.internal.p327h.CertificateChainCleaner;
import okio.ByteString;

/* renamed from: okhttp3.g */
/* loaded from: classes2.dex */
public final class CertificatePinner {

    /* renamed from: a */
    public static final CertificatePinner f32994a = new C6434a().m1731a();

    /* renamed from: b */
    private final Set<C6435b> f32995b;
    @Nullable

    /* renamed from: c */
    private final CertificateChainCleaner f32996c;

    CertificatePinner(Set<C6435b> set, @Nullable CertificateChainCleaner cVar) {
        this.f32995b = set;
        this.f32996c = cVar;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CertificatePinner) {
            CertificatePinner gVar = (CertificatePinner) obj;
            if (C6448c.m1639a(this.f32996c, gVar.f32996c) && this.f32995b.equals(gVar.f32995b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        CertificateChainCleaner cVar = this.f32996c;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f32995b.hashCode();
    }

    /* renamed from: a */
    public void m1737a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<C6435b> a = m1738a(str);
        if (!a.isEmpty()) {
            CertificateChainCleaner cVar = this.f32996c;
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
                    C6435b bVar = a.get(i2);
                    if (bVar.f33001c.equals("sha256/")) {
                        if (byteString == null) {
                            byteString = m1732b(x509Certificate);
                        }
                        if (bVar.f33002d.equals(byteString)) {
                            return;
                        }
                    } else if (bVar.f33001c.equals("sha1/")) {
                        if (byteString2 == null) {
                            byteString2 = m1734a(x509Certificate);
                        }
                        if (bVar.f33002d.equals(byteString2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f33001c);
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
    List<C6435b> m1738a(String str) {
        List<C6435b> emptyList = Collections.emptyList();
        for (C6435b bVar : this.f32995b) {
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
        return C6448c.m1639a(this.f32996c, cVar) ? this : new CertificatePinner(this.f32995b, cVar);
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
    public static final class C6435b {

        /* renamed from: e */
        private static final String f32998e = "*.";

        /* renamed from: a */
        final String f32999a;

        /* renamed from: b */
        final String f33000b;

        /* renamed from: c */
        final String f33001c;

        /* renamed from: d */
        final ByteString f33002d;

        C6435b(String str, String str2) {
            String str3;
            this.f32999a = str;
            if (str.startsWith(f32998e)) {
                str3 = HttpUrl.m1008h("http://" + str.substring(2)).m1007i();
            } else {
                str3 = HttpUrl.m1008h("http://" + str).m1007i();
            }
            this.f33000b = str3;
            if (str2.startsWith("sha1/")) {
                this.f33001c = "sha1/";
                this.f33002d = ByteString.decodeBase64(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.f33001c = "sha256/";
                this.f33002d = ByteString.decodeBase64(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
            }
            if (this.f33002d == null) {
                throw new IllegalArgumentException("pins must be base64: " + str2);
            }
        }

        /* renamed from: a */
        boolean m1729a(String str) {
            if (!this.f32999a.startsWith(f32998e)) {
                return str.equals(this.f33000b);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.f33000b.length()) {
                String str2 = this.f33000b;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C6435b) {
                C6435b bVar = (C6435b) obj;
                if (this.f32999a.equals(bVar.f32999a) && this.f33001c.equals(bVar.f33001c) && this.f33002d.equals(bVar.f33002d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f32999a.hashCode()) * 31) + this.f33001c.hashCode()) * 31) + this.f33002d.hashCode();
        }

        public String toString() {
            return this.f33001c + this.f33002d.base64();
        }
    }

    /* compiled from: CertificatePinner.java */
    /* renamed from: okhttp3.g$a */
    /* loaded from: classes2.dex */
    public static final class C6434a {

        /* renamed from: a */
        private final List<C6435b> f32997a = new ArrayList();

        /* renamed from: a */
        public C6434a m1730a(String str, String... strArr) {
            if (str != null) {
                for (String str2 : strArr) {
                    this.f32997a.add(new C6435b(str, str2));
                }
                return this;
            }
            throw new NullPointerException("pattern == null");
        }

        /* renamed from: a */
        public CertificatePinner m1731a() {
            return new CertificatePinner(new LinkedHashSet(this.f32997a), null);
        }
    }
}
