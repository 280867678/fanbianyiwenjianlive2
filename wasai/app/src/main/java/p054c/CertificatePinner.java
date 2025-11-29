package p054c;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import p054c.p055a.Util;
import p054c.p055a.p064i.CertificateChainCleaner;
import p462d.ByteString;

/* renamed from: c.g */
/* loaded from: classes.dex */
public final class CertificatePinner {

    /* renamed from: a */
    public static final CertificatePinner f4888a = new C0881a().m21109a();

    /* renamed from: b */
    private final Set<C0882b> f4889b;
    @Nullable

    /* renamed from: c */
    private final CertificateChainCleaner f4890c;

    CertificatePinner(Set<C0882b> set, @Nullable CertificateChainCleaner bVar) {
        this.f4889b = set;
        this.f4890c = bVar;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CertificatePinner) {
            CertificatePinner gVar = (CertificatePinner) obj;
            if (Util.m21477a(this.f4890c, gVar.f4890c) && this.f4889b.equals(gVar.f4889b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        CertificateChainCleaner bVar = this.f4890c;
        return ((bVar != null ? bVar.hashCode() : 0) * 31) + this.f4889b.hashCode();
    }

    /* renamed from: a */
    public void m21113a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<C0882b> a = m21114a(str);
        if (!a.isEmpty()) {
            CertificateChainCleaner bVar = this.f4890c;
            if (bVar != null) {
                list = bVar.mo21215a(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                int size2 = a.size();
                ByteString fVar = null;
                ByteString fVar2 = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    C0882b bVar2 = a.get(i2);
                    if (bVar2.f4894c.equals("sha256/")) {
                        if (fVar == null) {
                            fVar = m21110b(x509Certificate);
                        }
                        if (bVar2.f4895d.equals(fVar)) {
                            return;
                        }
                    } else if (bVar2.f4894c.equals("sha1/")) {
                        if (fVar2 == null) {
                            fVar2 = m21111a(x509Certificate);
                        }
                        if (bVar2.f4895d.equals(fVar2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError();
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
                sb.append(m21112a((Certificate) x509Certificate2));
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
    List<C0882b> m21114a(String str) {
        List<C0882b> emptyList = Collections.emptyList();
        for (C0882b bVar : this.f4889b) {
            if (bVar.m21108a(str)) {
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
    public CertificatePinner m21115a(CertificateChainCleaner bVar) {
        return Util.m21477a(this.f4890c, bVar) ? this : new CertificatePinner(this.f4889b, bVar);
    }

    /* renamed from: a */
    public static String m21112a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + m21110b((X509Certificate) certificate).mo193b();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    /* renamed from: a */
    static ByteString m21111a(X509Certificate x509Certificate) {
        return ByteString.m272a(x509Certificate.getPublicKey().getEncoded()).mo191c();
    }

    /* renamed from: b */
    static ByteString m21110b(X509Certificate x509Certificate) {
        return ByteString.m272a(x509Certificate.getPublicKey().getEncoded()).mo190d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificatePinner.java */
    /* renamed from: c.g$b */
    /* loaded from: classes.dex */
    public static final class C0882b {

        /* renamed from: a */
        final String f4892a;

        /* renamed from: b */
        final String f4893b;

        /* renamed from: c */
        final String f4894c;

        /* renamed from: d */
        final ByteString f4895d;

        /* renamed from: a */
        boolean m21108a(String str) {
            if (!this.f4892a.startsWith("*.")) {
                return str.equals(this.f4893b);
            }
            String str2 = this.f4893b;
            return str.regionMatches(false, str.indexOf(46) + 1, str2, 0, str2.length());
        }

        public boolean equals(Object obj) {
            if (obj instanceof C0882b) {
                C0882b bVar = (C0882b) obj;
                if (this.f4892a.equals(bVar.f4892a) && this.f4894c.equals(bVar.f4894c) && this.f4895d.equals(bVar.f4895d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f4892a.hashCode()) * 31) + this.f4894c.hashCode()) * 31) + this.f4895d.hashCode();
        }

        public String toString() {
            return this.f4894c + this.f4895d.mo193b();
        }
    }

    /* compiled from: CertificatePinner.java */
    /* renamed from: c.g$a */
    /* loaded from: classes.dex */
    public static final class C0881a {

        /* renamed from: a */
        private final List<C0882b> f4891a = new ArrayList();

        /* renamed from: a */
        public CertificatePinner m21109a() {
            return new CertificatePinner(new LinkedHashSet(this.f4891a), null);
        }
    }
}
