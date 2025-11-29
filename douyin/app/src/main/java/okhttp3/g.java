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
import okhttp3.i0.l.c;
import okio.ByteString;

/* compiled from: CertificatePinner.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: c  reason: collision with root package name */
    public static final g f10333c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f10334a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c f10335b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificatePinner.java */
    /* loaded from: classes2.dex */
    public static final class b {
        private static final String e = "*.";

        /* renamed from: a  reason: collision with root package name */
        final String f10337a;

        /* renamed from: b  reason: collision with root package name */
        final String f10338b;

        /* renamed from: c  reason: collision with root package name */
        final String f10339c;

        /* renamed from: d  reason: collision with root package name */
        final ByteString f10340d;

        b(String str, String str2) {
            String str3;
            this.f10337a = str;
            if (str.startsWith(e)) {
                str3 = v.f("http://" + str.substring(2)).h();
            } else {
                str3 = v.f("http://" + str).h();
            }
            this.f10338b = str3;
            if (str2.startsWith("sha1/")) {
                this.f10339c = "sha1/";
                this.f10340d = ByteString.decodeBase64(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.f10339c = "sha256/";
                this.f10340d = ByteString.decodeBase64(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
            }
            if (this.f10340d == null) {
                throw new IllegalArgumentException("pins must be base64: " + str2);
            }
        }

        boolean a(String str) {
            if (!this.f10337a.startsWith(e)) {
                return str.equals(this.f10338b);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.f10338b.length()) {
                String str2 = this.f10338b;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f10337a.equals(bVar.f10337a) && this.f10339c.equals(bVar.f10339c) && this.f10340d.equals(bVar.f10340d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f10337a.hashCode()) * 31) + this.f10339c.hashCode()) * 31) + this.f10340d.hashCode();
        }

        public String toString() {
            return this.f10339c + this.f10340d.base64();
        }
    }

    g(Set<b> set, @Nullable c cVar) {
        this.f10334a = set;
        this.f10335b = cVar;
    }

    static ByteString b(X509Certificate x509Certificate) {
        return ByteString.of(x509Certificate.getPublicKey().getEncoded()).sha256();
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<b> a2 = a(str);
        if (!a2.isEmpty()) {
            c cVar = this.f10335b;
            if (cVar != null) {
                list = cVar.a(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                int size2 = a2.size();
                ByteString byteString = null;
                ByteString byteString2 = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    b bVar = a2.get(i2);
                    if (bVar.f10339c.equals("sha256/")) {
                        if (byteString == null) {
                            byteString = b(x509Certificate);
                        }
                        if (bVar.f10340d.equals(byteString)) {
                            return;
                        }
                    } else if (bVar.f10339c.equals("sha1/")) {
                        if (byteString2 == null) {
                            byteString2 = a(x509Certificate);
                        }
                        if (bVar.f10340d.equals(byteString2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f10339c);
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
                sb.append(a((Certificate) x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            int size4 = a2.size();
            for (int i4 = 0; i4 < size4; i4++) {
                sb.append("\n    ");
                sb.append(a2.get(i4));
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (okhttp3.i0.c.a(this.f10335b, gVar.f10335b) && this.f10334a.equals(gVar.f10334a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        c cVar = this.f10335b;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f10334a.hashCode();
    }

    /* compiled from: CertificatePinner.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<b> f10336a = new ArrayList();

        public a a(String str, String... strArr) {
            if (str != null) {
                for (String str2 : strArr) {
                    this.f10336a.add(new b(str, str2));
                }
                return this;
            }
            throw new NullPointerException("pattern == null");
        }

        public g a() {
            return new g(new LinkedHashSet(this.f10336a), null);
        }
    }

    public void a(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        a(str, Arrays.asList(certificateArr));
    }

    List<b> a(String str) {
        List<b> emptyList = Collections.emptyList();
        for (b bVar : this.f10334a) {
            if (bVar.a(str)) {
                if (emptyList.isEmpty()) {
                    emptyList = new ArrayList<>();
                }
                emptyList.add(bVar);
            }
        }
        return emptyList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g a(@Nullable c cVar) {
        return okhttp3.i0.c.a(this.f10335b, cVar) ? this : new g(this.f10334a, cVar);
    }

    public static String a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + b((X509Certificate) certificate).base64();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    static ByteString a(X509Certificate x509Certificate) {
        return ByteString.of(x509Certificate.getPublicKey().getEncoded()).sha1();
    }
}
