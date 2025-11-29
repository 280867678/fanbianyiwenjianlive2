package cn.jiguang.net;

import cn.jiguang.p097bc.C1037c;
import java.io.ByteArrayInputStream;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class SSLTrustManager implements X509TrustManager {

    /* renamed from: a */
    private X509TrustManager f6256a;

    public SSLTrustManager(String str) {
        TrustManager[] trustManagers;
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
            byteArrayInputStream.close();
            KeyStore.TrustedCertificateEntry trustedCertificateEntry = new KeyStore.TrustedCertificateEntry((X509Certificate) instance.generateCertificate(byteArrayInputStream));
            KeyStore instance2 = KeyStore.getInstance(KeyStore.getDefaultType());
            instance2.load(null, null);
            instance2.setEntry("ca_root", trustedCertificateEntry, null);
            TrustManagerFactory instance3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance3.init(instance2);
            for (TrustManager trustManager : instance3.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    this.f6256a = (X509TrustManager) trustManager;
                    return;
                }
            }
        } catch (Throwable th) {
            C1037c.m20337g("SSLTrustManager", "init trustManager failed, error:" + th);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        C1037c.m20344c("SSLTrustManager", "checkClientTrusted");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        String str2;
        String str3;
        StringBuilder sb;
        C1037c.m20344c("SSLTrustManager", "checkServerTrusted");
        if (x509CertificateArr == null || x509CertificateArr.length == 0 || x509CertificateArr[0] == null) {
            throw new CertificateException("Check Server x509Certificates is empty");
        }
        try {
            x509CertificateArr[0].checkValidity();
        } catch (CertificateExpiredException e) {
            str2 = "SSLTrustManager";
            sb = new StringBuilder();
            sb.append("checkServerTrusted: CertificateExpiredException:");
            str3 = e.getLocalizedMessage();
            sb.append(str3);
            C1037c.m20337g(str2, sb.toString());
        } catch (CertificateNotYetValidException e2) {
            str2 = "SSLTrustManager";
            sb = new StringBuilder();
            sb.append("checkServerTrusted: CertificateNotYetValidException:");
            str3 = e2.getLocalizedMessage();
            sb.append(str3);
            C1037c.m20337g(str2, sb.toString());
        } catch (Throwable th) {
            str2 = "SSLTrustManager";
            sb = new StringBuilder();
            sb.append("checkServerTrusted failed, error");
            str3 = th.getLocalizedMessage();
            sb.append(str3);
            C1037c.m20337g(str2, sb.toString());
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        C1037c.m20344c("SSLTrustManager", "getAcceptedIssuers");
        return this.f6256a.getAcceptedIssuers();
    }
}
