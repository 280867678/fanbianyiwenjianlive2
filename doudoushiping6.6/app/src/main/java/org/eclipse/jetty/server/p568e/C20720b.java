package org.eclipse.jetty.server.p568e;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.e.b */
/* loaded from: classes.dex */
public class C20720b {

    /* renamed from: b */
    private static final AbstractC20904e f64457b = C20902d.m3444a(C20720b.class);

    /* renamed from: a */
    static final String f64456a = C20721a.class.getName();

    /* renamed from: a */
    public static X509Certificate[] m4691a(SSLSession sSLSession) {
        try {
            javax.security.cert.X509Certificate[] peerCertificateChain = sSLSession.getPeerCertificateChain();
            if (!(peerCertificateChain == null || peerCertificateChain.length == 0)) {
                int length = peerCertificateChain.length;
                X509Certificate[] x509CertificateArr = new X509Certificate[length];
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                for (int i = 0; i < length; i++) {
                    x509CertificateArr[i] = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(peerCertificateChain[i].getEncoded()));
                }
                return x509CertificateArr;
            }
            return null;
        } catch (SSLPeerUnverifiedException unused) {
            return null;
        } catch (Exception e) {
            f64457b.mo3415a(C20902d.f65082a, e);
            return null;
        }
    }

    /* renamed from: a */
    public static void m4690a(SSLSession sSLSession, AbstractC20604n nVar, C20801s sVar) throws IOException {
        Object obj;
        X509Certificate[] x509CertificateArr;
        Object obj2;
        sVar.m4098z("https");
        try {
            String cipherSuite = sSLSession.getCipherSuite();
            C20721a aVar = (C20721a) sSLSession.getValue(f64456a);
            if (aVar != null) {
                obj = aVar.m4688b();
                x509CertificateArr = aVar.m4689a();
                obj2 = aVar.m4687c();
            } else {
                Integer num = new Integer(C20719a.m4692a(cipherSuite));
                x509CertificateArr = m4691a(sSLSession);
                String a = C20976v.m2938a(sSLSession.getId());
                sSLSession.putValue(f64456a, new C20721a(num, x509CertificateArr, a));
                obj = num;
                obj2 = a;
            }
            if (x509CertificateArr != null) {
                sVar.mo4182a("javax.servlet.request.X509Certificate", x509CertificateArr);
            }
            sVar.mo4182a("javax.servlet.request.cipher_suite", (Object) cipherSuite);
            sVar.mo4182a("javax.servlet.request.key_size", obj);
            sVar.mo4182a("javax.servlet.request.ssl_session_id", obj2);
        } catch (Exception e) {
            f64457b.mo3415a(C20902d.f65082a, e);
        }
    }

    /* renamed from: org.eclipse.jetty.server.e.b$a */
    /* loaded from: classes.dex */
    private static class C20721a {

        /* renamed from: a */
        private final X509Certificate[] f64458a;

        /* renamed from: b */
        private final Integer f64459b;

        /* renamed from: c */
        private final String f64460c;

        C20721a(Integer num, X509Certificate[] x509CertificateArr, String str) {
            this.f64459b = num;
            this.f64458a = x509CertificateArr;
            this.f64460c = str;
        }

        /* renamed from: a */
        X509Certificate[] m4689a() {
            return this.f64458a;
        }

        /* renamed from: b */
        Integer m4688b() {
            return this.f64459b;
        }

        /* renamed from: c */
        String m4687c() {
            return this.f64460c;
        }
    }
}
