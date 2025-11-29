package p451h;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p426f.AbstractC7472e;
import p426f.C7474g;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;

/* renamed from: h.u */
/* loaded from: classes2.dex */
public final class C7909u {

    /* renamed from: a */
    public static final C7910a f31028a = new C7910a(null);

    /* renamed from: b */
    private final AbstractC7472e f31029b;

    /* renamed from: c */
    private final EnumC7677h0 f31030c;

    /* renamed from: d */
    private final C7679i f31031d;

    /* renamed from: e */
    private final List<Certificate> f31032e;

    /* renamed from: h.u$a */
    /* loaded from: classes2.dex */
    public static final class C7910a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: h.u$a$a */
        /* loaded from: classes2.dex */
        public static final class C7911a extends AbstractC7605m implements AbstractC7567a<List<? extends Certificate>> {

            /* renamed from: b */
            final /* synthetic */ List f31033b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7911a(List list) {
                super(0);
                this.f31033b = list;
            }

            @Override // p426f.p440x.p441b.AbstractC7567a
            /* renamed from: d */
            public final List<Certificate> mo851b() {
                return this.f31033b;
            }
        }

        /* renamed from: h.u$a$b */
        /* loaded from: classes2.dex */
        public static final class C7912b extends AbstractC7605m implements AbstractC7567a<List<? extends Certificate>> {

            /* renamed from: b */
            final /* synthetic */ List f31034b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7912b(List list) {
                super(0);
                this.f31034b = list;
            }

            @Override // p426f.p440x.p441b.AbstractC7567a
            /* renamed from: d */
            public final List<Certificate> mo851b() {
                return this.f31034b;
            }
        }

        private C7910a() {
        }

        public /* synthetic */ C7910a(C7598g c7598g) {
            this();
        }

        /* renamed from: c */
        private final List<Certificate> m854c(Certificate[] certificateArr) {
            List<Certificate> m2100g;
            if (certificateArr != null) {
                return C7687b.m1598t((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length));
            }
            m2100g = C7512l.m2100g();
            return m2100g;
        }

        /* renamed from: a */
        public final C7909u m856a(SSLSession sSLSession) {
            List<Certificate> m2100g;
            C7603l.m1980e(sSLSession, "$this$handshake");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                int hashCode = cipherSuite.hashCode();
                if (hashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : hashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                    throw new IOException("cipherSuite == " + cipherSuite);
                }
                C7679i m1657b = C7679i.f30294r1.m1657b(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol == null) {
                    throw new IllegalStateException("tlsVersion == null".toString());
                }
                if (C7603l.m1984a("NONE", protocol)) {
                    throw new IOException("tlsVersion == NONE");
                }
                EnumC7677h0 m1663a = EnumC7677h0.Companion.m1663a(protocol);
                try {
                    m2100g = m854c(sSLSession.getPeerCertificates());
                } catch (SSLPeerUnverifiedException unused) {
                    m2100g = C7512l.m2100g();
                }
                return new C7909u(m1663a, m1657b, m854c(sSLSession.getLocalCertificates()), new C7912b(m2100g));
            }
            throw new IllegalStateException("cipherSuite == null".toString());
        }

        /* renamed from: b */
        public final C7909u m855b(EnumC7677h0 enumC7677h0, C7679i c7679i, List<? extends Certificate> list, List<? extends Certificate> list2) {
            C7603l.m1980e(enumC7677h0, "tlsVersion");
            C7603l.m1980e(c7679i, "cipherSuite");
            C7603l.m1980e(list, "peerCertificates");
            C7603l.m1980e(list2, "localCertificates");
            return new C7909u(enumC7677h0, c7679i, C7687b.m1625Q(list2), new C7911a(C7687b.m1625Q(list)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.u$b */
    /* loaded from: classes2.dex */
    public static final class C7913b extends AbstractC7605m implements AbstractC7567a<List<? extends Certificate>> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7567a f31035b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7913b(AbstractC7567a abstractC7567a) {
            super(0);
            this.f31035b = abstractC7567a;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final List<Certificate> mo851b() {
            List<Certificate> m2100g;
            try {
                return (List) this.f31035b.mo851b();
            } catch (SSLPeerUnverifiedException unused) {
                m2100g = C7512l.m2100g();
                return m2100g;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7909u(EnumC7677h0 enumC7677h0, C7679i c7679i, List<? extends Certificate> list, AbstractC7567a<? extends List<? extends Certificate>> abstractC7567a) {
        AbstractC7472e m2205a;
        C7603l.m1980e(enumC7677h0, "tlsVersion");
        C7603l.m1980e(c7679i, "cipherSuite");
        C7603l.m1980e(list, "localCertificates");
        C7603l.m1980e(abstractC7567a, "peerCertificatesFn");
        this.f31030c = enumC7677h0;
        this.f31031d = c7679i;
        this.f31032e = list;
        m2205a = C7474g.m2205a(new C7913b(abstractC7567a));
        this.f31029b = m2205a;
    }

    /* renamed from: b */
    private final String m860b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        C7603l.m1981d(type, "type");
        return type;
    }

    /* renamed from: a */
    public final C7679i m861a() {
        return this.f31031d;
    }

    /* renamed from: c */
    public final List<Certificate> m859c() {
        return this.f31032e;
    }

    /* renamed from: d */
    public final List<Certificate> m858d() {
        return (List) this.f31029b.getValue();
    }

    /* renamed from: e */
    public final EnumC7677h0 m857e() {
        return this.f31030c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7909u) {
            C7909u c7909u = (C7909u) obj;
            if (c7909u.f31030c == this.f31030c && C7603l.m1984a(c7909u.f31031d, this.f31031d) && C7603l.m1984a(c7909u.m858d(), m858d()) && C7603l.m1984a(c7909u.f31032e, this.f31032e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f31030c.hashCode()) * 31) + this.f31031d.hashCode()) * 31) + m858d().hashCode()) * 31) + this.f31032e.hashCode();
    }

    public String toString() {
        int m2090q;
        int m2090q2;
        List<Certificate> m858d = m858d();
        m2090q = C7513m.m2090q(m858d, 10);
        ArrayList arrayList = new ArrayList(m2090q);
        for (Certificate certificate : m858d) {
            arrayList.add(m860b(certificate));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{");
        sb.append("tlsVersion=");
        sb.append(this.f31030c);
        sb.append(' ');
        sb.append("cipherSuite=");
        sb.append(this.f31031d);
        sb.append(' ');
        sb.append("peerCertificates=");
        sb.append(obj);
        sb.append(' ');
        sb.append("localCertificates=");
        List<Certificate> list = this.f31032e;
        m2090q2 = C7513m.m2090q(list, 10);
        ArrayList arrayList2 = new ArrayList(m2090q2);
        for (Certificate certificate2 : list) {
            arrayList2.add(m860b(certificate2));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
