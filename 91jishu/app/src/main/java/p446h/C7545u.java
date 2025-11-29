package p446h;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p421f.AbstractC7130e;
import p421f.C7132g;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;

/* renamed from: h.u */
/* loaded from: classes2.dex */
public final class C7545u {

    /* renamed from: a */
    public static final C7546a f30166a = new C7546a(null);

    /* renamed from: b */
    private final AbstractC7130e f30167b;

    /* renamed from: c */
    private final EnumC7334h0 f30168c;

    /* renamed from: d */
    private final C7336i f30169d;

    /* renamed from: e */
    private final List<Certificate> f30170e;

    /* renamed from: h.u$a */
    /* loaded from: classes2.dex */
    public static final class C7546a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: h.u$a$a */
        /* loaded from: classes2.dex */
        public static final class C7547a extends AbstractC7263m implements AbstractC7225a<List<? extends Certificate>> {

            /* renamed from: b */
            final /* synthetic */ List f30171b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7547a(List list) {
                super(0);
                this.f30171b = list;
            }

            @Override // p421f.p435x.p436b.AbstractC7225a
            /* renamed from: d */
            public final List<Certificate> mo803b() {
                return this.f30171b;
            }
        }

        /* renamed from: h.u$a$b */
        /* loaded from: classes2.dex */
        public static final class C7548b extends AbstractC7263m implements AbstractC7225a<List<? extends Certificate>> {

            /* renamed from: b */
            final /* synthetic */ List f30172b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7548b(List list) {
                super(0);
                this.f30172b = list;
            }

            @Override // p421f.p435x.p436b.AbstractC7225a
            /* renamed from: d */
            public final List<Certificate> mo803b() {
                return this.f30172b;
            }
        }

        private C7546a() {
        }

        public /* synthetic */ C7546a(C7256g c7256g) {
            this();
        }

        /* renamed from: c */
        private final List<Certificate> m806c(Certificate[] certificateArr) {
            List<Certificate> m1981f;
            if (certificateArr != null) {
                return C7340b.m1496t((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length));
            }
            m1981f = C7170l.m1981f();
            return m1981f;
        }

        /* renamed from: a */
        public final C7545u m808a(SSLSession sSLSession) {
            List<Certificate> m1981f;
            C7261l.m1863e(sSLSession, "$this$handshake");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                int hashCode = cipherSuite.hashCode();
                if (hashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : hashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                    throw new IOException("cipherSuite == " + cipherSuite);
                }
                C7336i m1546b = C7336i.f29535r1.m1546b(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol == null) {
                    throw new IllegalStateException("tlsVersion == null".toString());
                }
                if (C7261l.m1867a("NONE", protocol)) {
                    throw new IOException("tlsVersion == NONE");
                }
                EnumC7334h0 m1552a = EnumC7334h0.Companion.m1552a(protocol);
                try {
                    m1981f = m806c(sSLSession.getPeerCertificates());
                } catch (SSLPeerUnverifiedException unused) {
                    m1981f = C7170l.m1981f();
                }
                return new C7545u(m1552a, m1546b, m806c(sSLSession.getLocalCertificates()), new C7548b(m1981f));
            }
            throw new IllegalStateException("cipherSuite == null".toString());
        }

        /* renamed from: b */
        public final C7545u m807b(EnumC7334h0 enumC7334h0, C7336i c7336i, List<? extends Certificate> list, List<? extends Certificate> list2) {
            C7261l.m1863e(enumC7334h0, "tlsVersion");
            C7261l.m1863e(c7336i, "cipherSuite");
            C7261l.m1863e(list, "peerCertificates");
            C7261l.m1863e(list2, "localCertificates");
            return new C7545u(enumC7334h0, c7336i, C7340b.m1523O(list2), new C7547a(C7340b.m1523O(list)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.u$b */
    /* loaded from: classes2.dex */
    public static final class C7549b extends AbstractC7263m implements AbstractC7225a<List<? extends Certificate>> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7225a f30173b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7549b(AbstractC7225a abstractC7225a) {
            super(0);
            this.f30173b = abstractC7225a;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: d */
        public final List<Certificate> mo803b() {
            List<Certificate> m1981f;
            try {
                return (List) this.f30173b.mo803b();
            } catch (SSLPeerUnverifiedException unused) {
                m1981f = C7170l.m1981f();
                return m1981f;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7545u(EnumC7334h0 enumC7334h0, C7336i c7336i, List<? extends Certificate> list, AbstractC7225a<? extends List<? extends Certificate>> abstractC7225a) {
        AbstractC7130e m2081a;
        C7261l.m1863e(enumC7334h0, "tlsVersion");
        C7261l.m1863e(c7336i, "cipherSuite");
        C7261l.m1863e(list, "localCertificates");
        C7261l.m1863e(abstractC7225a, "peerCertificatesFn");
        this.f30168c = enumC7334h0;
        this.f30169d = c7336i;
        this.f30170e = list;
        m2081a = C7132g.m2081a(new C7549b(abstractC7225a));
        this.f30167b = m2081a;
    }

    /* renamed from: b */
    private final String m812b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        C7261l.m1864d(type, "type");
        return type;
    }

    /* renamed from: a */
    public final C7336i m813a() {
        return this.f30169d;
    }

    /* renamed from: c */
    public final List<Certificate> m811c() {
        return this.f30170e;
    }

    /* renamed from: d */
    public final List<Certificate> m810d() {
        return (List) this.f30167b.getValue();
    }

    /* renamed from: e */
    public final EnumC7334h0 m809e() {
        return this.f30168c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7545u) {
            C7545u c7545u = (C7545u) obj;
            if (c7545u.f30168c == this.f30168c && C7261l.m1867a(c7545u.f30169d, this.f30169d) && C7261l.m1867a(c7545u.m810d(), m810d()) && C7261l.m1867a(c7545u.f30170e, this.f30170e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f30168c.hashCode()) * 31) + this.f30169d.hashCode()) * 31) + m810d().hashCode()) * 31) + this.f30170e.hashCode();
    }

    public String toString() {
        int m1971p;
        int m1971p2;
        List<Certificate> m810d = m810d();
        m1971p = C7171m.m1971p(m810d, 10);
        ArrayList arrayList = new ArrayList(m1971p);
        for (Certificate certificate : m810d) {
            arrayList.add(m812b(certificate));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{");
        sb.append("tlsVersion=");
        sb.append(this.f30168c);
        sb.append(' ');
        sb.append("cipherSuite=");
        sb.append(this.f30169d);
        sb.append(' ');
        sb.append("peerCertificates=");
        sb.append(obj);
        sb.append(' ');
        sb.append("localCertificates=");
        List<Certificate> list = this.f30170e;
        m1971p2 = C7171m.m1971p(list, 10);
        ArrayList arrayList2 = new ArrayList(m1971p2);
        for (Certificate certificate2 : list) {
            arrayList2.add(m812b(certificate2));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
