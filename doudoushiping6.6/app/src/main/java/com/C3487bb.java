package com;

import arm.pk;
import arm.sj;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: ۢۖۢۖۖۢۢۖۖۖۢۖۖۢۖۢۢۖۖۖۢۢۢۖۢۢۖۢۢۖ */
/* renamed from: com.bb */
/* loaded from: classes6.dex */
public final class C3487bb {

    /* renamed from: a */
    public final EnumC8050lT f10391a;

    /* renamed from: b */
    public final C8597oe f10392b;

    /* renamed from: c */
    public final List<Certificate> f10393c;

    /* renamed from: d */
    public final List<Certificate> f10394d;

    public C3487bb(pk pkVar, sj sjVar, List<Certificate> list, List<Certificate> list2) {
        this.f10391a = pkVar;
        this.f10392b = sjVar;
        this.f10393c = list;
        this.f10394d = list2;
    }

    /* renamed from: a */
    public static C3487bb m60329a(SSLSession sSLSession) {
        Certificate[] certificateArr;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite != null) {
            C8597oe a = C8597oe.m42084a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol != null) {
                EnumC8050lT forJavaName = EnumC8050lT.forJavaName(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                List a2 = certificateArr != null ? C8600oh.m42067a(certificateArr) : Collections.emptyList();
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                return new C3487bb(forJavaName, a, a2, localCertificates != null ? C8600oh.m42067a(localCertificates) : Collections.emptyList());
            }
            throw new IllegalStateException("tlsVersion == null");
        }
        throw new IllegalStateException("cipherSuite == null");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3487bb)) {
            return false;
        }
        C3487bb bbVar = (C3487bb) obj;
        return C8600oh.m42078a(this.f10392b, bbVar.f10392b) && this.f10392b.equals(bbVar.f10392b) && this.f10393c.equals(bbVar.f10393c) && this.f10394d.equals(bbVar.f10394d);
    }

    public int hashCode() {
        EnumC8050lT lTVar = this.f10391a;
        int hashCode = lTVar != null ? lTVar.hashCode() : 0;
        int hashCode2 = this.f10392b.hashCode();
        return this.f10394d.hashCode() + ((this.f10393c.hashCode() + ((hashCode2 + ((527 + hashCode) * 31)) * 31)) * 31);
    }
}
