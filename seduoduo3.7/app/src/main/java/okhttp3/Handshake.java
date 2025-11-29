package okhttp3;

import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public final class Handshake {

    /* renamed from: a */
    public final TlsVersion f41505a;

    /* renamed from: b */
    public final CipherSuite f41506b;

    /* renamed from: c */
    public final List<Certificate> f41507c;

    /* renamed from: d */
    public final List<Certificate> f41508d;

    public Handshake(TlsVersion tlsVersion, CipherSuite cipherSuite, List<Certificate> list, List<Certificate> list2) {
        this.f41505a = tlsVersion;
        this.f41506b = cipherSuite;
        this.f41507c = list;
        this.f41508d = list2;
    }

    /* renamed from: a */
    public static Handshake m3311a(SSLSession sSLSession) throws IOException {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            CipherSuite a = CipherSuite.m3385a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!NetInfoModule.CONNECTION_TYPE_NONE.equals(protocol)) {
                TlsVersion a2 = TlsVersion.m3091a(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                if (certificateArr != null) {
                    list = Util.m3047a(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = Util.m3047a(localCertificates);
                } else {
                    list2 = Collections.emptyList();
                }
                return new Handshake(a2, a, list, list2);
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    /* renamed from: b */
    public List<Certificate> m3309b() {
        return this.f41508d;
    }

    /* renamed from: c */
    public List<Certificate> m3308c() {
        return this.f41507c;
    }

    /* renamed from: d */
    public TlsVersion m3307d() {
        return this.f41505a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake handshake = (Handshake) obj;
        return this.f41505a.equals(handshake.f41505a) && this.f41506b.equals(handshake.f41506b) && this.f41507c.equals(handshake.f41507c) && this.f41508d.equals(handshake.f41508d);
    }

    public int hashCode() {
        return ((((((527 + this.f41505a.hashCode()) * 31) + this.f41506b.hashCode()) * 31) + this.f41507c.hashCode()) * 31) + this.f41508d.hashCode();
    }

    public String toString() {
        return "Handshake{tlsVersion=" + this.f41505a + " cipherSuite=" + this.f41506b + " peerCertificates=" + m3312a(this.f41507c) + " localCertificates=" + m3312a(this.f41508d) + '}';
    }

    /* renamed from: a */
    public static Handshake m3310a(TlsVersion tlsVersion, CipherSuite cipherSuite, List<Certificate> list, List<Certificate> list2) {
        if (tlsVersion == null) {
            throw new NullPointerException("tlsVersion == null");
        } else if (cipherSuite != null) {
            return new Handshake(tlsVersion, cipherSuite, Util.m3055a(list), Util.m3055a(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    /* renamed from: a */
    public CipherSuite m3313a() {
        return this.f41506b;
    }

    /* renamed from: a */
    public final List<String> m3312a(List<Certificate> list) {
        ArrayList arrayList = new ArrayList();
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }
}
