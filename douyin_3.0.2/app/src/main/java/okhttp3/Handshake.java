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
import okhttp3.internal.C6448c;

/* renamed from: okhttp3.t */
/* loaded from: classes2.dex */
public final class Handshake {

    /* renamed from: a */
    private final TlsVersion f33785a;

    /* renamed from: b */
    private final CipherSuite f33786b;

    /* renamed from: c */
    private final List<Certificate> f33787c;

    /* renamed from: d */
    private final List<Certificate> f33788d;

    private Handshake(TlsVersion tlsVersion, CipherSuite iVar, List<Certificate> list, List<Certificate> list2) {
        this.f33785a = tlsVersion;
        this.f33786b = iVar;
        this.f33787c = list;
        this.f33788d = list2;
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
                    list = C6448c.m1618a(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = C6448c.m1618a(localCertificates);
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
            return new Handshake(tlsVersion, iVar, C6448c.m1624a(list), C6448c.m1624a(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    /* renamed from: a */
    public TlsVersion m1073a() {
        return this.f33785a;
    }

    /* renamed from: b */
    public CipherSuite m1070b() {
        return this.f33786b;
    }

    /* renamed from: c */
    public List<Certificate> m1069c() {
        return this.f33787c;
    }

    @Nullable
    /* renamed from: d */
    public Principal m1068d() {
        if (!this.f33787c.isEmpty()) {
            return ((X509Certificate) this.f33787c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    /* renamed from: e */
    public List<Certificate> m1067e() {
        return this.f33788d;
    }

    @Nullable
    /* renamed from: f */
    public Principal m1066f() {
        if (!this.f33788d.isEmpty()) {
            return ((X509Certificate) this.f33788d.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake tVar = (Handshake) obj;
        return this.f33785a.equals(tVar.f33785a) && this.f33786b.equals(tVar.f33786b) && this.f33787c.equals(tVar.f33787c) && this.f33788d.equals(tVar.f33788d);
    }

    public int hashCode() {
        return ((((((527 + this.f33785a.hashCode()) * 31) + this.f33786b.hashCode()) * 31) + this.f33787c.hashCode()) * 31) + this.f33788d.hashCode();
    }
}
