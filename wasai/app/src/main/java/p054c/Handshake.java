package p054c;

import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p054c.p055a.Util;

/* renamed from: c.r */
/* loaded from: classes.dex */
public final class Handshake {

    /* renamed from: a */
    private final TlsVersion f5061a;

    /* renamed from: b */
    private final CipherSuite f5062b;

    /* renamed from: c */
    private final List<Certificate> f5063c;

    /* renamed from: d */
    private final List<Certificate> f5064d;

    private Handshake(TlsVersion afVar, CipherSuite hVar, List<Certificate> list, List<Certificate> list2) {
        this.f5061a = afVar;
        this.f5062b = hVar;
        this.f5063c = list;
        this.f5064d = list2;
    }

    /* renamed from: a */
    public static Handshake m21050a(SSLSession sSLSession) {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite != null) {
            CipherSuite a = CipherSuite.m21107a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol != null) {
                TlsVersion a2 = TlsVersion.m21133a(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                if (certificateArr != null) {
                    list = Util.m21466a(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = Util.m21466a(localCertificates);
                } else {
                    list2 = Collections.emptyList();
                }
                return new Handshake(a2, a, list, list2);
            }
            throw new IllegalStateException("tlsVersion == null");
        }
        throw new IllegalStateException("cipherSuite == null");
    }

    /* renamed from: a */
    public CipherSuite m21051a() {
        return this.f5062b;
    }

    /* renamed from: b */
    public List<Certificate> m21049b() {
        return this.f5063c;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake rVar = (Handshake) obj;
        return this.f5061a.equals(rVar.f5061a) && this.f5062b.equals(rVar.f5062b) && this.f5063c.equals(rVar.f5063c) && this.f5064d.equals(rVar.f5064d);
    }

    public int hashCode() {
        return ((((((527 + this.f5061a.hashCode()) * 31) + this.f5062b.hashCode()) * 31) + this.f5063c.hashCode()) * 31) + this.f5064d.hashCode();
    }
}
