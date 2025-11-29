package tencent.p332jt;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import tencent.p583s1.outline;
import tencent.p642tt.CertificateChainCleaner;
import tencent.p704vt.ByteString;

/* renamed from: tencent.jt.k */
/* loaded from: classes.dex */
public final class CertificatePinner {

    /* renamed from: c */
    public static final CertificatePinner f12201c = new CertificatePinner(new LinkedHashSet(new ArrayList()), null);

    /* renamed from: a */
    public final Set<C2796a> f12202a;
    @Nullable

    /* renamed from: b */
    public final CertificateChainCleaner f12203b;

    /* compiled from: CertificatePinner.java */
    /* renamed from: tencent.jt.k$a */
    /* loaded from: classes.dex */
    public static final class C2796a {
        public boolean equals(Object obj) {
            if (!(obj instanceof C2796a)) {
                return false;
            }
            Objects.requireNonNull((C2796a) obj);
            throw null;
        }

        public int hashCode() {
            throw null;
        }

        public String toString() {
            new StringBuilder().append((String) null);
            throw null;
        }
    }

    public CertificatePinner(Set<C2796a> set, @Nullable CertificateChainCleaner cVar) {
        this.f12202a = set;
        this.f12203b = cVar;
    }

    /* renamed from: b */
    public static String m7636b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            StringBuilder T = outline.m3646T("sha256/");
            T.append(ByteString.m2105l(((X509Certificate) certificate).getPublicKey().getEncoded()).m2107h("SHA-256").mo2056a());
            return T.toString();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    /* renamed from: a */
    public void m7637a(String str, List<Certificate> list) {
        List emptyList = Collections.emptyList();
        Iterator<C2796a> it = this.f12202a.iterator();
        if (it.hasNext()) {
            Objects.requireNonNull(it.next());
            throw null;
        } else if (!emptyList.isEmpty()) {
            CertificateChainCleaner cVar = this.f12203b;
            if (cVar != null) {
                list = cVar.mo3283a(list, str);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i);
                if (emptyList.size() > 0) {
                    Objects.requireNonNull((C2796a) emptyList.get(0));
                    throw null;
                }
            }
            StringBuilder V = outline.m3644V("Certificate pinning failure!", "\n  Peer certificate chain:");
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i2);
                V.append("\n    ");
                V.append(m7636b(x509Certificate2));
                V.append(": ");
                V.append(x509Certificate2.getSubjectDN().getName());
            }
            V.append("\n  Pinned certificates for ");
            V.append(str);
            V.append(":");
            int size3 = emptyList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                V.append("\n    ");
                V.append((C2796a) emptyList.get(i3));
            }
            throw new SSLPeerUnverifiedException(V.toString());
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CertificatePinner) {
            CertificatePinner kVar = (CertificatePinner) obj;
            if (Objects.equals(this.f12203b, kVar.f12203b) && this.f12202a.equals(kVar.f12202a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f12202a.hashCode() + (Objects.hashCode(this.f12203b) * 31);
    }
}
