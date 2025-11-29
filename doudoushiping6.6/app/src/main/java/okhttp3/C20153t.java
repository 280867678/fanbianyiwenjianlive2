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
import okhttp3.internal.C20026c;
import org.eclipse.jetty.util.security.Constraint;

/* renamed from: okhttp3.t */
/* loaded from: classes3.dex */
public final class C20153t {

    /* renamed from: a */
    private final TlsVersion f62257a;

    /* renamed from: b */
    private final C20006i f62258b;

    /* renamed from: c */
    private final List<Certificate> f62259c;

    /* renamed from: d */
    private final List<Certificate> f62260d;

    private C20153t(TlsVersion tlsVersion, C20006i iVar, List<Certificate> list, List<Certificate> list2) {
        this.f62257a = tlsVersion;
        this.f62258b = iVar;
        this.f62259c = list;
        this.f62260d = list2;
    }

    /* renamed from: a */
    public static C20153t m7757a(SSLSession sSLSession) throws IOException {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            C20006i a = C20006i.m8407a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!Constraint.NONE.equals(protocol)) {
                TlsVersion forJavaName = TlsVersion.forJavaName(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                if (certificateArr != null) {
                    list = C20026c.m8313a(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = C20026c.m8313a(localCertificates);
                } else {
                    list2 = Collections.emptyList();
                }
                return new C20153t(forJavaName, a, list, list2);
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    /* renamed from: a */
    public static C20153t m7756a(TlsVersion tlsVersion, C20006i iVar, List<Certificate> list, List<Certificate> list2) {
        if (tlsVersion == null) {
            throw new NullPointerException("tlsVersion == null");
        } else if (iVar != null) {
            return new C20153t(tlsVersion, iVar, C20026c.m8319a(list), C20026c.m8319a(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    /* renamed from: a */
    public TlsVersion m7758a() {
        return this.f62257a;
    }

    /* renamed from: b */
    public C20006i m7755b() {
        return this.f62258b;
    }

    /* renamed from: c */
    public List<Certificate> m7754c() {
        return this.f62259c;
    }

    @Nullable
    /* renamed from: d */
    public Principal m7753d() {
        if (!this.f62259c.isEmpty()) {
            return ((X509Certificate) this.f62259c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    /* renamed from: e */
    public List<Certificate> m7752e() {
        return this.f62260d;
    }

    @Nullable
    /* renamed from: f */
    public Principal m7751f() {
        if (!this.f62260d.isEmpty()) {
            return ((X509Certificate) this.f62260d.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C20153t)) {
            return false;
        }
        C20153t tVar = (C20153t) obj;
        return this.f62257a.equals(tVar.f62257a) && this.f62258b.equals(tVar.f62258b) && this.f62259c.equals(tVar.f62259c) && this.f62260d.equals(tVar.f62260d);
    }

    public int hashCode() {
        return ((((((527 + this.f62257a.hashCode()) * 31) + this.f62258b.hashCode()) * 31) + this.f62259c.hashCode()) * 31) + this.f62260d.hashCode();
    }
}
