package okhttp3;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.C7516c;

/* renamed from: okhttp3.t */
/* loaded from: classes2.dex */
public final class Handshake {

    /* renamed from: a */
    private final TlsVersion f37303a;

    /* renamed from: b */
    private final CipherSuite f37304b;

    /* renamed from: c */
    private final List<Certificate> f37305c;

    /* renamed from: d */
    private final List<Certificate> f37306d;

    private Handshake(TlsVersion tlsVersion, CipherSuite iVar, List<Certificate> list, List<Certificate> list2) {
        this.f37303a = tlsVersion;
        this.f37304b = iVar;
        this.f37305c = list;
        this.f37306d = list2;
    }

    /* renamed from: a */
    public static Handshake m1072a(SSLSession sSLSession) throws IOException {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            CipherSuite a = CipherSuite.m1722a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!"NONE".equals(protocol)) {
                TlsVersion forJavaName = TlsVersion.forJavaName(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                if (certificateArr != null) {
                    list = C7516c.m1618a(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = C7516c.m1618a(localCertificates);
                } else {
                    list2 = Collections.emptyList();
                }
                return new Handshake(forJavaName, a, list, list2);
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    /* renamed from: a */
    public static Handshake m1071a(TlsVersion tlsVersion, CipherSuite iVar, List<Certificate> list, List<Certificate> list2) {
        if (tlsVersion == null) {
            throw new NullPointerException("tlsVersion == null");
        } else if (iVar != null) {
            return new Handshake(tlsVersion, iVar, C7516c.m1624a(list), C7516c.m1624a(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    /* renamed from: a */
    public TlsVersion m1073a() {
        return this.f37303a;
    }

    /* renamed from: b */
    public CipherSuite m1070b() {
        return this.f37304b;
    }

    /* renamed from: c */
    public List<Certificate> m1069c() {
        return this.f37305c;
    }

    @Nullable
    /* renamed from: d */
    public Principal m1068d() {
        if (!this.f37305c.isEmpty()) {
            return ((X509Certificate) this.f37305c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    /* renamed from: e */
    public List<Certificate> m1067e() {
        return this.f37306d;
    }

    @Nullable
    /* renamed from: f */
    public Principal m1066f() {
        if (!this.f37306d.isEmpty()) {
            return ((X509Certificate) this.f37306d.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake tVar = (Handshake) obj;
        return this.f37303a.equals(tVar.f37303a) && this.f37304b.equals(tVar.f37304b) && this.f37305c.equals(tVar.f37305c) && this.f37306d.equals(tVar.f37306d);
    }

    public int hashCode() {
        return ((((((527 + this.f37303a.hashCode()) * 31) + this.f37304b.hashCode()) * 31) + this.f37305c.hashCode()) * 31) + this.f37306d.hashCode();
    }
}
