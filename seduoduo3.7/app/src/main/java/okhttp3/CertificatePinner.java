package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class CertificatePinner {

    /* renamed from: a */
    public static final CertificatePinner f41327a = new Builder().m3388a();

    /* renamed from: b */
    public final Set<Pin> f41328b;

    /* renamed from: c */
    public final CertificateChainCleaner f41329c;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public final List<Pin> f41330a = new ArrayList();

        /* renamed from: a */
        public CertificatePinner m3388a() {
            return new CertificatePinner(new LinkedHashSet(this.f41330a), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class Pin {

        /* renamed from: a */
        public final String f41331a;

        /* renamed from: b */
        public final String f41332b;

        /* renamed from: c */
        public final String f41333c;

        /* renamed from: d */
        public final ByteString f41334d;

        /* renamed from: a */
        public boolean m3387a(String str) {
            if (!this.f41331a.startsWith("*.")) {
                return str.equals(this.f41332b);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.f41332b.length()) {
                String str2 = this.f41332b;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof Pin) {
                Pin pin = (Pin) obj;
                if (this.f41331a.equals(pin.f41331a) && this.f41333c.equals(pin.f41333c) && this.f41334d.equals(pin.f41334d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f41331a.hashCode()) * 31) + this.f41333c.hashCode()) * 31) + this.f41334d.hashCode();
        }

        public String toString() {
            return this.f41333c + this.f41334d.mo2440c();
        }
    }

    public CertificatePinner(Set<Pin> set, CertificateChainCleaner certificateChainCleaner) {
        this.f41328b = set;
        this.f41329c = certificateChainCleaner;
    }

    /* renamed from: b */
    public static ByteString m3389b(X509Certificate x509Certificate) {
        return ByteString.m2525a(x509Certificate.getPublicKey().getEncoded()).mo2436g();
    }

    /* renamed from: a */
    public void m3393a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<Pin> a = m3394a(str);
        if (!a.isEmpty()) {
            CertificateChainCleaner certificateChainCleaner = this.f41329c;
            if (certificateChainCleaner != null) {
                list = certificateChainCleaner.mo2602a(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                int size2 = a.size();
                ByteString byteString = null;
                ByteString byteString2 = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    Pin pin = a.get(i2);
                    if (pin.f41333c.equals("sha256/")) {
                        if (byteString == null) {
                            byteString = m3389b(x509Certificate);
                        }
                        if (pin.f41334d.equals(byteString)) {
                            return;
                        }
                    } else if (pin.f41333c.equals("sha1/")) {
                        if (byteString2 == null) {
                            byteString2 = m3391a(x509Certificate);
                        }
                        if (pin.f41334d.equals(byteString2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + pin.f41333c);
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
                sb.append(m3392a((Certificate) x509Certificate2));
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

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (Objects.equals(this.f41329c, certificatePinner.f41329c) && this.f41328b.equals(certificatePinner.f41328b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Objects.hashCode(this.f41329c) * 31) + this.f41328b.hashCode();
    }

    /* renamed from: a */
    public List<Pin> m3394a(String str) {
        List<Pin> emptyList = Collections.emptyList();
        for (Pin pin : this.f41328b) {
            if (pin.m3387a(str)) {
                if (emptyList.isEmpty()) {
                    emptyList = new ArrayList<>();
                }
                emptyList.add(pin);
            }
        }
        return emptyList;
    }

    /* renamed from: a */
    public CertificatePinner m3390a(CertificateChainCleaner certificateChainCleaner) {
        return Objects.equals(this.f41329c, certificateChainCleaner) ? this : new CertificatePinner(this.f41328b, certificateChainCleaner);
    }

    /* renamed from: a */
    public static String m3392a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + m3389b((X509Certificate) certificate).mo2440c();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    /* renamed from: a */
    public static ByteString m3391a(X509Certificate x509Certificate) {
        return ByteString.m2525a(x509Certificate.getPublicKey().getEncoded()).mo2437f();
    }
}
