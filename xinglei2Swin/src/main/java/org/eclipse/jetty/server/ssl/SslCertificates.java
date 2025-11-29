package org.eclipse.jetty.server.ssl;

import java.io.IOException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSession;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class SslCertificates {
    static final String CACHED_INFO_ATTR = CachedInfo.class.getName();
    private static final Logger LOG = Log.getLogger(SslCertificates.class);

    private static class CachedInfo {
        private final X509Certificate[] _certs;
        private final String _idStr;
        private final Integer _keySize;

        CachedInfo(Integer num, X509Certificate[] x509CertificateArr, String str) {
            this._keySize = num;
            this._certs = x509CertificateArr;
            this._idStr = str;
        }

        X509Certificate[] getCerts() {
            return this._certs;
        }

        Integer getKeySize() {
            return this._keySize;
        }

        String getIdStr() {
            return this._idStr;
        }
    }

    public static java.security.cert.X509Certificate[] getCertChain(javax.net.ssl.SSLSession r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r7 = r7.getPeerCertificateChain();	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        if (r7 == 0) goto L_0x002e;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
    L_0x0007:
        r1 = r7.length;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        if (r1 != 0) goto L_0x000b;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
    L_0x000a:
        goto L_0x002e;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
    L_0x000b:
        r1 = r7.length;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r2 = new java.security.cert.X509Certificate[r1];	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r3 = "X.509";	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r3 = java.security.cert.CertificateFactory.getInstance(r3);	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r4 = 0;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
    L_0x0015:
        if (r4 >= r1) goto L_0x002d;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
    L_0x0017:
        r5 = r7[r4];	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r5 = r5.getEncoded();	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r6 = new java.io.ByteArrayInputStream;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r6.<init>(r5);	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r5 = r3.generateCertificate(r6);	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r5 = (java.security.cert.X509Certificate) r5;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r2[r4] = r5;	 Catch:{ SSLPeerUnverifiedException -> 0x0037, Exception -> 0x002f }
        r4 = r4 + 1;
        goto L_0x0015;
    L_0x002d:
        return r2;
    L_0x002e:
        return r0;
    L_0x002f:
        r7 = move-exception;
        r1 = LOG;
        r2 = "EXCEPTION ";
        r1.warn(r2, r7);
    L_0x0037:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.ssl.SslCertificates.getCertChain(javax.net.ssl.SSLSession):java.security.cert.X509Certificate[]");
    }

    public static void customize(SSLSession sSLSession, EndPoint endPoint, Request request) throws IOException {
        request.setScheme("https");
        try {
            Object certs;
            Object idStr;
            endPoint = sSLSession.getCipherSuite();
            CachedInfo cachedInfo = (CachedInfo) sSLSession.getValue(CACHED_INFO_ATTR);
            if (cachedInfo != null) {
                sSLSession = cachedInfo.getKeySize();
                certs = cachedInfo.getCerts();
                idStr = cachedInfo.getIdStr();
            } else {
                Integer num = new Integer(ServletSSL.deduceKeyLength(endPoint));
                certs = getCertChain(sSLSession);
                String toHexString = TypeUtil.toHexString(sSLSession.getId());
                sSLSession.putValue(CACHED_INFO_ATTR, new CachedInfo(num, certs, toHexString));
                sSLSession = num;
                idStr = toHexString;
            }
            if (certs != null) {
                request.setAttribute("javax.servlet.request.X509Certificate", certs);
            }
            request.setAttribute("javax.servlet.request.cipher_suite", endPoint);
            request.setAttribute("javax.servlet.request.key_size", sSLSession);
            request.setAttribute("javax.servlet.request.ssl_session_id", idStr);
        } catch (SSLSession sSLSession2) {
            LOG.warn(Log.EXCEPTION, sSLSession2);
        }
    }
}
