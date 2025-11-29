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
import okhttp3.i0.c;

/* compiled from: Handshake.java */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private final TlsVersion f10544a;

    /* renamed from: b  reason: collision with root package name */
    private final i f10545b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Certificate> f10546c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Certificate> f10547d;

    private t(TlsVersion tlsVersion, i iVar, List<Certificate> list, List<Certificate> list2) {
        this.f10544a = tlsVersion;
        this.f10545b = iVar;
        this.f10546c = list;
        this.f10547d = list2;
    }

    public static t a(SSLSession sSLSession) throws IOException {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            i a2 = i.a(cipherSuite);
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
                    list = c.a(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = c.a(localCertificates);
                } else {
                    list2 = Collections.emptyList();
                }
                return new t(forJavaName, a2, list, list2);
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    public List<Certificate> b() {
        return this.f10547d;
    }

    @Nullable
    public Principal c() {
        if (!this.f10547d.isEmpty()) {
            return ((X509Certificate) this.f10547d.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public List<Certificate> d() {
        return this.f10546c;
    }

    @Nullable
    public Principal e() {
        if (!this.f10546c.isEmpty()) {
            return ((X509Certificate) this.f10546c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f10544a.equals(tVar.f10544a) && this.f10545b.equals(tVar.f10545b) && this.f10546c.equals(tVar.f10546c) && this.f10547d.equals(tVar.f10547d);
    }

    public TlsVersion f() {
        return this.f10544a;
    }

    public int hashCode() {
        return ((((((527 + this.f10544a.hashCode()) * 31) + this.f10545b.hashCode()) * 31) + this.f10546c.hashCode()) * 31) + this.f10547d.hashCode();
    }

    public static t a(TlsVersion tlsVersion, i iVar, List<Certificate> list, List<Certificate> list2) {
        if (tlsVersion == null) {
            throw new NullPointerException("tlsVersion == null");
        } else if (iVar != null) {
            return new t(tlsVersion, iVar, c.a(list), c.a(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    public i a() {
        return this.f10545b;
    }
}
