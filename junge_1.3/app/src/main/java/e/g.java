package e;

import d.g.e;
import d.g.j;
import d.j.b.d;
import e.j0.m.c;
import f.h;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: c  reason: collision with root package name */
    public static final g f3009c;

    /* renamed from: d  reason: collision with root package name */
    public static final a f3010d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public final Set<b> f3011a;

    /* renamed from: b  reason: collision with root package name */
    public final c f3012b;

    /* loaded from: classes.dex */
    public static final class a {
        public a(d.j.b.c cVar) {
        }

        public final String a(Certificate certificate) {
            d.d(certificate, "certificate");
            return "sha256/" + b((X509Certificate) certificate).a();
        }

        public final h b(X509Certificate x509Certificate) {
            d.d(x509Certificate, "$this$sha256Hash");
            h.a aVar = h.f3438f;
            PublicKey publicKey = x509Certificate.getPublicKey();
            d.c(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            d.c(encoded, "publicKey.encoded");
            return h.a.c(aVar, encoded, 0, 0, 3).b("SHA-256");
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            bVar.getClass();
            if (!d.a(null, null)) {
                return false;
            }
            bVar.getClass();
            if (!d.a(null, null)) {
                return false;
            }
            bVar.getClass();
            return !(d.a(null, null) ^ true);
        }

        public int hashCode() {
            throw null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append((String) null);
            sb.append('/');
            throw null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        Set set = j.f2899b;
        d.d(arrayList, "$this$toSet");
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                int size2 = arrayList.size();
                if (size2 >= 0) {
                    size2 = size2 < 3 ? size2 + 1 : size2 < 1073741824 ? (int) ((size2 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
                }
                set = new LinkedHashSet(size2);
                e.j(arrayList, set);
            } else {
                set = Collections.singleton(arrayList.get(0));
                d.c(set, "java.util.Collections.singleton(element)");
            }
        }
        f3009c = new g(set, null, 2);
    }

    public g(Set<b> set, c cVar) {
        d.d(set, "pins");
        this.f3011a = set;
        this.f3012b = cVar;
    }

    public g(Set set, c cVar, int i) {
        int i2 = i & 2;
        d.d(set, "pins");
        this.f3011a = set;
        this.f3012b = null;
    }

    public final void a(String str, d.j.a.a<? extends List<? extends X509Certificate>> aVar) {
        d.d(str, "hostname");
        d.d(aVar, "cleanedPeerCertificatesFn");
        d.d(str, "hostname");
        Set<b> set = this.f3011a;
        List<b> list = d.g.h.f2897b;
        for (Object obj : set) {
            ((b) obj).getClass();
            d.d(str, "hostname");
            if (d.m.e.v(null, "**.", false, 2)) {
                throw null;
            } else if (d.m.e.v(null, "*.", false, 2)) {
                throw null;
            } else if (d.a(str, null)) {
                if (list.isEmpty()) {
                    list = new ArrayList();
                }
                if (!(list instanceof d.j.b.k.a)) {
                    list.add(obj);
                } else {
                    ClassCastException classCastException = new ClassCastException(b.a.a.a.a.f(list.getClass().getName(), " cannot be cast to ", "kotlin.collections.MutableList"));
                    d.f(classCastException, d.j.b.j.class.getName());
                    throw classCastException;
                }
            }
        }
        if (!list.isEmpty()) {
            List<X509Certificate> list2 = (List) aVar.b();
            for (X509Certificate x509Certificate : list2) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    ((b) it.next()).getClass();
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Certificate pinning failure!");
            sb.append("\n  Peer certificate chain:");
            for (X509Certificate x509Certificate2 : list2) {
                sb.append("\n    ");
                d.d(x509Certificate2, "certificate");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("sha256/");
                d.d(x509Certificate2, "$this$sha256Hash");
                h.a aVar2 = h.f3438f;
                PublicKey publicKey = x509Certificate2.getPublicKey();
                d.c(publicKey, "publicKey");
                byte[] encoded = publicKey.getEncoded();
                d.c(encoded, "publicKey.encoded");
                sb2.append(h.a.c(aVar2, encoded, 0, 0, 3).b("SHA-256").a());
                sb.append(sb2.toString());
                sb.append(": ");
                Principal subjectDN = x509Certificate2.getSubjectDN();
                d.c(subjectDN, "element.subjectDN");
                sb.append(subjectDN.getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            for (b bVar : list) {
                sb.append("\n    ");
                sb.append(bVar);
            }
            String sb3 = sb.toString();
            d.c(sb3, "StringBuilder().apply(builderAction).toString()");
            throw new SSLPeerUnverifiedException(sb3);
        }
    }

    public final g b(c cVar) {
        d.d(cVar, "certificateChainCleaner");
        return d.a(this.f3012b, cVar) ? this : new g(this.f3011a, cVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (d.a(gVar.f3011a, this.f3011a) && d.a(gVar.f3012b, this.f3012b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f3011a.hashCode() + 1517) * 41;
        c cVar = this.f3012b;
        return hashCode + (cVar != null ? cVar.hashCode() : 0);
    }
}
