package g;

import g.k0.o.c;
import h.f;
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

/* compiled from: CertificatePinner.java */
/* loaded from: classes.dex */
public final class g {
    public static final g DEFAULT = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f11850a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c f11851b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificatePinner.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: e  reason: collision with root package name */
        private static final String f11853e = "*.";

        /* renamed from: a  reason: collision with root package name */
        final String f11854a;

        /* renamed from: b  reason: collision with root package name */
        final String f11855b;

        /* renamed from: c  reason: collision with root package name */
        final String f11856c;

        /* renamed from: d  reason: collision with root package name */
        final f f11857d;

        b(String str, String str2) {
            String str3;
            this.f11854a = str;
            if (str.startsWith(f11853e)) {
                str3 = v.f("http://" + str.substring(2)).h();
            } else {
                str3 = v.f("http://" + str).h();
            }
            this.f11855b = str3;
            if (str2.startsWith("sha1/")) {
                this.f11856c = "sha1/";
                this.f11857d = f.a(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.f11856c = "sha256/";
                this.f11857d = f.a(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
            }
            if (this.f11857d == null) {
                throw new IllegalArgumentException("pins must be base64: " + str2);
            }
        }

        boolean a(String str) {
            if (!this.f11854a.startsWith(f11853e)) {
                return str.equals(this.f11855b);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.f11855b.length()) {
                String str2 = this.f11855b;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f11854a.equals(bVar.f11854a) && this.f11856c.equals(bVar.f11856c) && this.f11857d.equals(bVar.f11857d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f11854a.hashCode()) * 31) + this.f11856c.hashCode()) * 31) + this.f11857d.hashCode();
        }

        public String toString() {
            return this.f11856c + this.f11857d.b();
        }
    }

    g(Set<b> set, @Nullable c cVar) {
        this.f11850a = set;
        this.f11851b = cVar;
    }

    static f b(X509Certificate x509Certificate) {
        return f.e(x509Certificate.getPublicKey().getEncoded()).h();
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<b> a2 = a(str);
        if (!a2.isEmpty()) {
            c cVar = this.f11851b;
            if (cVar != null) {
                list = cVar.a(list, str);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i2);
                int size2 = a2.size();
                f fVar = null;
                f fVar2 = null;
                for (int i3 = 0; i3 < size2; i3++) {
                    b bVar = a2.get(i3);
                    if (bVar.f11856c.equals("sha256/")) {
                        if (fVar == null) {
                            fVar = b(x509Certificate);
                        }
                        if (bVar.f11857d.equals(fVar)) {
                            return;
                        }
                    } else if (bVar.f11856c.equals("sha1/")) {
                        if (fVar2 == null) {
                            fVar2 = a(x509Certificate);
                        }
                        if (bVar.f11857d.equals(fVar2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f11856c);
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Certificate pinning failure!");
            sb.append("\n  Peer certificate chain:");
            int size3 = list.size();
            for (int i4 = 0; i4 < size3; i4++) {
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i4);
                sb.append("\n    ");
                sb.append(a((Certificate) x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            int size4 = a2.size();
            for (int i5 = 0; i5 < size4; i5++) {
                sb.append("\n    ");
                sb.append(a2.get(i5));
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
            if (g.k0.c.a(this.f11851b, gVar.f11851b) && this.f11850a.equals(gVar.f11850a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        c cVar = this.f11851b;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f11850a.hashCode();
    }

    /* compiled from: CertificatePinner.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<b> f11852a = new ArrayList();

        public a a(String str, String... strArr) {
            if (str != null) {
                for (String str2 : strArr) {
                    this.f11852a.add(new b(str, str2));
                }
                return this;
            }
            throw new NullPointerException("pattern == null");
        }

        public g a() {
            return new g(new LinkedHashSet(this.f11852a), null);
        }
    }

    public void a(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        a(str, Arrays.asList(certificateArr));
    }

    List<b> a(String str) {
        List<b> emptyList = Collections.emptyList();
        for (b bVar : this.f11850a) {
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
        return g.k0.c.a(this.f11851b, cVar) ? this : new g(this.f11850a, cVar);
    }

    public static String a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + b((X509Certificate) certificate).b();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    static f a(X509Certificate x509Certificate) {
        return f.e(x509Certificate.getPublicKey().getEncoded()).g();
    }
}
