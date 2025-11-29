package tencent.p332jt;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import tencent.p363kt.C3002e;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.u */
/* loaded from: classes.dex */
public final class Handshake {

    /* renamed from: a */
    public final TlsVersion f12283a;

    /* renamed from: b */
    public final CipherSuite f12284b;

    /* renamed from: c */
    public final List<Certificate> f12285c;

    /* renamed from: d */
    public final List<Certificate> f12286d;

    public Handshake(TlsVersion m0Var, CipherSuite lVar, List<Certificate> list, List<Certificate> list2) {
        this.f12283a = m0Var;
        this.f12284b = lVar;
        this.f12285c = list;
        this.f12286d = list2;
    }

    /* renamed from: a */
    public static Handshake m7609a(SSLSession sSLSession) {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            CipherSuite a = CipherSuite.m7631a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!"NONE".equals(protocol)) {
                TlsVersion a2 = TlsVersion.m7628a(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                if (certificateArr != null) {
                    list = C3002e.m7293o(certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = C3002e.m7293o(localCertificates);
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
    public final List<String> m7608b(List<Certificate> list) {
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

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake uVar = (Handshake) obj;
        return this.f12283a.equals(uVar.f12283a) && this.f12284b.equals(uVar.f12284b) && this.f12285c.equals(uVar.f12285c) && this.f12286d.equals(uVar.f12286d);
    }

    public int hashCode() {
        int hashCode = this.f12284b.hashCode();
        int hashCode2 = this.f12285c.hashCode();
        return this.f12286d.hashCode() + ((hashCode2 + ((hashCode + ((this.f12283a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Handshake{tlsVersion=");
        T.append(this.f12283a);
        T.append(" cipherSuite=");
        T.append(this.f12284b);
        T.append(" peerCertificates=");
        T.append(m7608b(this.f12285c));
        T.append(" localCertificates=");
        T.append(m7608b(this.f12286d));
        T.append('}');
        return T.toString();
    }
}
