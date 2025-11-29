package g;

import g.k0.c;
import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: Handshake.java */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private final h0 f12383a;

    /* renamed from: b  reason: collision with root package name */
    private final i f12384b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Certificate> f12385c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Certificate> f12386d;

    private t(h0 h0Var, i iVar, List<Certificate> list, List<Certificate> list2) {
        this.f12383a = h0Var;
        this.f12384b = iVar;
        this.f12385c = list;
        this.f12386d = list2;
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
                h0 a3 = h0.a(protocol);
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
                return new t(a3, a2, list, list2);
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    public List<Certificate> b() {
        return this.f12386d;
    }

    @Nullable
    public Principal c() {
        if (!this.f12386d.isEmpty()) {
            return ((X509Certificate) this.f12386d.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public List<Certificate> d() {
        return this.f12385c;
    }

    @Nullable
    public Principal e() {
        if (!this.f12385c.isEmpty()) {
            return ((X509Certificate) this.f12385c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f12383a.equals(tVar.f12383a) && this.f12384b.equals(tVar.f12384b) && this.f12385c.equals(tVar.f12385c) && this.f12386d.equals(tVar.f12386d);
    }

    public h0 f() {
        return this.f12383a;
    }

    public int hashCode() {
        return ((((((527 + this.f12383a.hashCode()) * 31) + this.f12384b.hashCode()) * 31) + this.f12385c.hashCode()) * 31) + this.f12386d.hashCode();
    }

    public static t a(h0 h0Var, i iVar, List<Certificate> list, List<Certificate> list2) {
        if (h0Var == null) {
            throw new NullPointerException("tlsVersion == null");
        } else if (iVar != null) {
            return new t(h0Var, iVar, c.a(list), c.a(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    public i a() {
        return this.f12384b;
    }
}
