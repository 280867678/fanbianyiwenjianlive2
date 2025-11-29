package okhttp3;

import com.xiaomi.mipush.sdk.C16737c;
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
import okhttp3.internal.C20026c;
import okhttp3.internal.p534i.AbstractC20115c;
import okio.ByteString;

/* renamed from: okhttp3.g */
/* loaded from: classes3.dex */
public final class C20002g {

    /* renamed from: a */
    public static final C20002g f61461a = new C20003a().m8416a();

    /* renamed from: b */
    private final Set<C20004b> f61462b;
    @Nullable

    /* renamed from: c */
    private final AbstractC20115c f61463c;

    C20002g(Set<C20004b> set, @Nullable AbstractC20115c cVar) {
        this.f61462b = set;
        this.f61463c = cVar;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C20002g) {
            C20002g gVar = (C20002g) obj;
            if (C20026c.m8334a(this.f61463c, gVar.f61463c) && this.f61462b.equals(gVar.f61462b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC20115c cVar = this.f61463c;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f61462b.hashCode();
    }

    /* renamed from: a */
    public void m8422a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<C20004b> a = m8423a(str);
        if (!a.isEmpty()) {
            AbstractC20115c cVar = this.f61463c;
            if (cVar != null) {
                list = cVar.mo7944a(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                int size2 = a.size();
                ByteString byteString = null;
                ByteString byteString2 = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    C20004b bVar = a.get(i2);
                    if (bVar.f61468c.equals("sha256/")) {
                        if (byteString == null) {
                            byteString = m8417b(x509Certificate);
                        }
                        if (bVar.f61469d.equals(byteString)) {
                            return;
                        }
                    } else if (bVar.f61468c.equals("sha1/")) {
                        if (byteString2 == null) {
                            byteString2 = m8419a(x509Certificate);
                        }
                        if (bVar.f61469d.equals(byteString2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f61468c);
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
                sb.append(m8420a((Certificate) x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(C16737c.f52579I);
            int size4 = a.size();
            for (int i4 = 0; i4 < size4; i4++) {
                sb.append("\n    ");
                sb.append(a.get(i4));
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
    }

    /* renamed from: a */
    public void m8421a(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        m8422a(str, Arrays.asList(certificateArr));
    }

    /* renamed from: a */
    List<C20004b> m8423a(String str) {
        List<C20004b> emptyList = Collections.emptyList();
        for (C20004b bVar : this.f61462b) {
            if (bVar.m8414a(str)) {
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
    public C20002g m8418a(@Nullable AbstractC20115c cVar) {
        return C20026c.m8334a(this.f61463c, cVar) ? this : new C20002g(this.f61462b, cVar);
    }

    /* renamed from: a */
    public static String m8420a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + m8417b((X509Certificate) certificate).base64();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    /* renamed from: a */
    static ByteString m8419a(X509Certificate x509Certificate) {
        return ByteString.m7513of(x509Certificate.getPublicKey().getEncoded()).sha1();
    }

    /* renamed from: b */
    static ByteString m8417b(X509Certificate x509Certificate) {
        return ByteString.m7513of(x509Certificate.getPublicKey().getEncoded()).sha256();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.g$b */
    /* loaded from: classes3.dex */
    public static final class C20004b {

        /* renamed from: e */
        private static final String f61465e = "*.";

        /* renamed from: a */
        final String f61466a;

        /* renamed from: b */
        final String f61467b;

        /* renamed from: c */
        final String f61468c;

        /* renamed from: d */
        final ByteString f61469d;

        C20004b(String str, String str2) {
            String str3;
            this.f61466a = str;
            if (str.startsWith(f61465e)) {
                str3 = C20156v.m7693h("http://" + str.substring(2)).m7692i();
            } else {
                str3 = C20156v.m7693h("http://" + str).m7692i();
            }
            this.f61467b = str3;
            if (str2.startsWith("sha1/")) {
                this.f61468c = "sha1/";
                this.f61469d = ByteString.decodeBase64(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.f61468c = "sha256/";
                this.f61469d = ByteString.decodeBase64(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
            }
            if (this.f61469d == null) {
                throw new IllegalArgumentException("pins must be base64: " + str2);
            }
        }

        /* renamed from: a */
        boolean m8414a(String str) {
            if (!this.f61466a.startsWith(f61465e)) {
                return str.equals(this.f61467b);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.f61467b.length()) {
                String str2 = this.f61467b;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C20004b) {
                C20004b bVar = (C20004b) obj;
                if (this.f61466a.equals(bVar.f61466a) && this.f61468c.equals(bVar.f61468c) && this.f61469d.equals(bVar.f61469d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f61466a.hashCode()) * 31) + this.f61468c.hashCode()) * 31) + this.f61469d.hashCode();
        }

        public String toString() {
            return this.f61468c + this.f61469d.base64();
        }
    }

    /* renamed from: okhttp3.g$a */
    /* loaded from: classes3.dex */
    public static final class C20003a {

        /* renamed from: a */
        private final List<C20004b> f61464a = new ArrayList();

        /* renamed from: a */
        public C20003a m8415a(String str, String... strArr) {
            if (str != null) {
                for (String str2 : strArr) {
                    this.f61464a.add(new C20004b(str, str2));
                }
                return this;
            }
            throw new NullPointerException("pattern == null");
        }

        /* renamed from: a */
        public C20002g m8416a() {
            return new C20002g(new LinkedHashSet(this.f61464a), null);
        }
    }
}
