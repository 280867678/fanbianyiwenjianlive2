package p448h;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p423f.AbstractC7103e;
import p423f.C7105g;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;

/* renamed from: h.u */
/* loaded from: classes2.dex */
public final class C7518u {

    /* renamed from: a */
    public static final C7519a f27317a = new C7519a(null);

    /* renamed from: b */
    private final AbstractC7103e f27318b;

    /* renamed from: c */
    private final EnumC7307h0 f27319c;

    /* renamed from: d */
    private final C7309i f27320d;

    /* renamed from: e */
    private final List<Certificate> f27321e;

    /* renamed from: h.u$a */
    /* loaded from: classes2.dex */
    public static final class C7519a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: h.u$a$a */
        /* loaded from: classes2.dex */
        public static final class C7520a extends AbstractC7236m implements AbstractC7198a<List<? extends Certificate>> {

            /* renamed from: b */
            final /* synthetic */ List f27322b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7520a(List list) {
                super(0);
                this.f27322b = list;
            }

            @Override // p423f.p437x.p438b.AbstractC7198a
            /* renamed from: d */
            public final List<Certificate> mo21221b() {
                return this.f27322b;
            }
        }

        /* renamed from: h.u$a$b */
        /* loaded from: classes2.dex */
        public static final class C7521b extends AbstractC7236m implements AbstractC7198a<List<? extends Certificate>> {

            /* renamed from: b */
            final /* synthetic */ List f27323b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7521b(List list) {
                super(0);
                this.f27323b = list;
            }

            @Override // p423f.p437x.p438b.AbstractC7198a
            /* renamed from: d */
            public final List<Certificate> mo21221b() {
                return this.f27323b;
            }
        }

        private C7519a() {
        }

        public /* synthetic */ C7519a(C7229g c7229g) {
            this();
        }

        /* renamed from: c */
        private final List<Certificate> m31863c(Certificate[] certificateArr) {
            List<Certificate> m30485f;
            if (certificateArr != null) {
                return C7313b.m31018t((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length));
            }
            m30485f = C7143l.m30485f();
            return m30485f;
        }

        /* renamed from: a */
        public final C7518u mo25859a(SSLSession sSLSession) {
            List<Certificate> m30485f;
            C7234l.m30617e(sSLSession, "$this$handshake");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                int hashCode = cipherSuite.hashCode();
                if (hashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : hashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                    throw new IOException("cipherSuite == " + cipherSuite);
                }
                C7309i mo25330b = C7309i.f26686r1.mo25330b(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol == null) {
                    throw new IllegalStateException("tlsVersion == null".toString());
                }
                if (C7234l.m30613a("NONE", protocol)) {
                    throw new IOException("tlsVersion == NONE");
                }
                EnumC7307h0 mo25325a = EnumC7307h0.Companion.mo25325a(protocol);
                try {
                    m30485f = m31863c(sSLSession.getPeerCertificates());
                } catch (SSLPeerUnverifiedException unused) {
                    m30485f = C7143l.m30485f();
                }
                return new C7518u(mo25325a, mo25330b, m31863c(sSLSession.getLocalCertificates()), new C7521b(m30485f));
            }
            throw new IllegalStateException("cipherSuite == null".toString());
        }

        /* renamed from: b */
        public final C7518u mo25860b(EnumC7307h0 enumC7307h0, C7309i c7309i, List<? extends Certificate> list, List<? extends Certificate> list2) {
            C7234l.m30617e(enumC7307h0, "tlsVersion");
            C7234l.m30617e(c7309i, "cipherSuite");
            C7234l.m30617e(list, "peerCertificates");
            C7234l.m30617e(list2, "localCertificates");
            return new C7518u(enumC7307h0, c7309i, C7313b.m30991O(list2), new C7520a(C7313b.m30991O(list)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.u$b */
    /* loaded from: classes2.dex */
    public static final class C7522b extends AbstractC7236m implements AbstractC7198a<List<? extends Certificate>> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7198a f27324b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7522b(AbstractC7198a abstractC7198a) {
            super(0);
            this.f27324b = abstractC7198a;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: d */
        public final List<Certificate> mo21221b() {
            List<Certificate> m30485f;
            try {
                return (List) this.f27324b.mo21221b();
            } catch (SSLPeerUnverifiedException unused) {
                m30485f = C7143l.m30485f();
                return m30485f;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7518u(EnumC7307h0 enumC7307h0, C7309i c7309i, List<? extends Certificate> list, AbstractC7198a<? extends List<? extends Certificate>> abstractC7198a) {
        AbstractC7103e m30382a;
        C7234l.m30617e(enumC7307h0, "tlsVersion");
        C7234l.m30617e(c7309i, "cipherSuite");
        C7234l.m30617e(list, "localCertificates");
        C7234l.m30617e(abstractC7198a, "peerCertificatesFn");
        this.f27319c = enumC7307h0;
        this.f27320d = c7309i;
        this.f27321e = list;
        m30382a = C7105g.m30382a(new C7522b(abstractC7198a));
        this.f27318b = m30382a;
    }

    /* renamed from: b */
    private final String m31858b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        C7234l.m30616d(type, "type");
        return type;
    }

    /* renamed from: a */
    public final C7309i mo25852a() {
        return this.f27320d;
    }

    /* renamed from: c */
    public final List<Certificate> mo25853c() {
        return this.f27321e;
    }

    /* renamed from: d */
    public final List<Certificate> mo25854d() {
        return (List) this.f27318b.getValue();
    }

    /* renamed from: e */
    public final EnumC7307h0 mo25855e() {
        return this.f27319c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7518u) {
            C7518u c7518u = (C7518u) obj;
            if (c7518u.f27319c == this.f27319c && C7234l.m30613a(c7518u.f27320d, this.f27320d) && C7234l.m30613a(c7518u.mo25854d(), mo25854d()) && C7234l.m30613a(c7518u.f27321e, this.f27321e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f27319c.hashCode()) * 31) + this.f27320d.hashCode()) * 31) + mo25854d().hashCode()) * 31) + this.f27321e.hashCode();
    }

    public String toString() {
        int m30495p;
        int m30495p2;
        List<Certificate> mo25854d = mo25854d();
        m30495p = C7144m.m30495p(mo25854d, 10);
        ArrayList arrayList = new ArrayList(m30495p);
        for (Certificate certificate : mo25854d) {
            arrayList.add(m31858b(certificate));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{");
        sb.append("tlsVersion=");
        sb.append(this.f27319c);
        sb.append(' ');
        sb.append("cipherSuite=");
        sb.append(this.f27320d);
        sb.append(' ');
        sb.append("peerCertificates=");
        sb.append(obj);
        sb.append(' ');
        sb.append("localCertificates=");
        List<Certificate> list = this.f27321e;
        m30495p2 = C7144m.m30495p(list, 10);
        ArrayList arrayList2 = new ArrayList(m30495p2);
        for (Certificate certificate2 : list) {
            arrayList2.add(m31858b(certificate2));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
