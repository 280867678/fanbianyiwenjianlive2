package com.flurry.sdk;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.util.Base64;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
import com.tencent.qcloud.core.util.IOUtils;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.flurry.sdk.dg */
/* loaded from: classes.dex */
public final class C1166dg {

    /* renamed from: a */
    public static final Set<String> f2677a;

    /* renamed from: b */
    public static X509TrustManagerExtensions f2678b;

    static {
        HashSet hashSet = new HashSet(13);
        f2677a = hashSet;
        hashSet.add("WoiWRyIOVNa9ihaBciRSC7XHjliYS9VwUGOIud4PB18=");
        f2677a.add("SVqWumuteCQHvVIaALrOZXuzVVVeS7f4FGxxu6V+es4=");
        f2677a.add("cAajgxHlj7GTSEIzIYIQxmEloOSoJq7VOaxWHfv72QM=");
        f2677a.add("I/Lt/z7ekCWanjD0Cvj5EqXls2lOaThEA0H2Bg4BT/o=");
        f2677a.add("Wd8xe/qfTwq3ylFNd3IpaqLHZbh2ZNCLluVzmeNkcpw=");
        f2677a.add("JbQbUG5JMJUoI6brnx0x3vZF6jilxsapbXGVfjhN8Fg=");
        f2677a.add("r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=");
        f2677a.add("UZJDjsNp1+4M5x9cbbdflB779y5YRBcV6Z6rBMLIrO4=");
        f2677a.add("lnsM2T/O9/J84sJFdnrpsFp3awZJ+ZZbYpCWhGloaHI=");
        f2677a.add("i7WTqTvh0OioIruIfFR4kMPnBqrS2rdiVPl/s2uC/CY=");
        f2677a.add("uUwZgwDOxcBXrQcntwu+kYFpkiVkOaezL0WYEZ3anJc=");
        f2677a.add("dolnbtzEBnELx/9lOEQ22e6OZO/QNb6VSSX2XHA3E7A=");
        f2677a.add("2fRAUXyxl4A1/XHrKNBmc8bTkzA7y4FB/GLJuNAzCqY=");
        f2678b = null;
        if (Build.VERSION.SDK_INT >= 17) {
            f2678b = new X509TrustManagerExtensions(m19560a());
        }
    }

    /* renamed from: a */
    public static void m19559a(HttpsURLConnection httpsURLConnection) throws SSLException {
        List<X509Certificate> checkServerTrusted;
        if (Build.VERSION.SDK_INT >= 17 && f2678b != null) {
            String str = "";
            try {
                Certificate[] serverCertificates = httpsURLConnection.getServerCertificates();
                checkServerTrusted = f2678b.checkServerTrusted((X509Certificate[]) Arrays.copyOf(serverCertificates, serverCertificates.length, X509Certificate[].class), "RSA", httpsURLConnection.getURL().getHost());
            } catch (NoSuchAlgorithmException e) {
                C1150cy.m19606a("SslPinningValidator", "Error in validating pinning: ", e);
            } catch (CertificateException e2) {
                C1150cy.m19606a("SslPinningValidator", "Error in getting certificate: ", e2);
            }
            if (checkServerTrusted != null) {
                MessageDigest instance = MessageDigest.getInstance(AESCrypt.HASH_ALGORITHM);
                for (X509Certificate x509Certificate : checkServerTrusted) {
                    byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                    instance.update(encoded, 0, encoded.length);
                    String encodeToString = Base64.encodeToString(instance.digest(), 2);
                    if (f2677a.contains(encodeToString)) {
                        C1150cy.m19607a("SslPinningValidator", "Found matched pin: ".concat(String.valueOf(encodeToString)));
                        return;
                    }
                    str = str + "    sha256/" + encodeToString + ": " + x509Certificate.getSubjectDN().toString() + IOUtils.LINE_SEPARATOR_UNIX;
                }
                throw new SSLPeerUnverifiedException("Certificate pinning failure!\n  Peer certificate chain:\n".concat(String.valueOf(str)));
            }
            throw new SSLPeerUnverifiedException("Empty trusted chain Certificate.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static X509TrustManager m19560a() {
        TrustManagerFactory trustManagerFactory;
        NoSuchAlgorithmException e;
        KeyStoreException e2;
        try {
            trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            try {
                trustManagerFactory.init((KeyStore) null);
            } catch (KeyStoreException e3) {
                e2 = e3;
                C1150cy.m19606a("SslPinningValidator", "Error in getting trust manager: ", e2);
                if (trustManagerFactory == null) {
                }
            } catch (NoSuchAlgorithmException e4) {
                e = e4;
                C1150cy.m19606a("SslPinningValidator", "Error in getting trust manager: ", e);
                if (trustManagerFactory == null) {
                }
            }
        } catch (KeyStoreException e5) {
            e2 = e5;
            trustManagerFactory = null;
        } catch (NoSuchAlgorithmException e6) {
            e = e6;
            trustManagerFactory = null;
        }
        if (trustManagerFactory == null) {
            return null;
        }
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        for (TrustManager trustManager : trustManagers) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }
}
