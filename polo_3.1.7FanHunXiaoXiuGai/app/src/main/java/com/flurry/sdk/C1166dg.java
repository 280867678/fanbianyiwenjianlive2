package com.flurry.sdk;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.util.Base64;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
import com.tencent.qcloud.core.util.IOUtils;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static javax.net.ssl.X509TrustManager m19560a() {
        /*
            java.lang.String r0 = "Error in getting trust manager: "
            java.lang.String r1 = "SslPinningValidator"
            r2 = 0
            java.lang.String r3 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: KeyStoreException -> 0x0015, NoSuchAlgorithmException -> 0x001b
            javax.net.ssl.TrustManagerFactory r3 = javax.net.ssl.TrustManagerFactory.getInstance(r3)     // Catch: KeyStoreException -> 0x0015, NoSuchAlgorithmException -> 0x001b
            r3.init(r2)     // Catch: KeyStoreException -> 0x0011, NoSuchAlgorithmException -> 0x0013
            goto L_0x0020
        L_0x0011:
            r4 = move-exception
            goto L_0x0017
        L_0x0013:
            r4 = move-exception
            goto L_0x001d
        L_0x0015:
            r4 = move-exception
            r3 = r2
        L_0x0017:
            com.flurry.sdk.C1150cy.m19606a(r1, r0, r4)
            goto L_0x0020
        L_0x001b:
            r4 = move-exception
            r3 = r2
        L_0x001d:
            com.flurry.sdk.C1150cy.m19606a(r1, r0, r4)
        L_0x0020:
            if (r3 != 0) goto L_0x0023
            return r2
        L_0x0023:
            javax.net.ssl.TrustManager[] r0 = r3.getTrustManagers()
            int r1 = r0.length
            r3 = 0
        L_0x0029:
            if (r3 >= r1) goto L_0x0038
            r4 = r0[r3]
            boolean r5 = r4 instanceof javax.net.ssl.X509TrustManager
            if (r5 == 0) goto L_0x0035
            r2 = r4
            javax.net.ssl.X509TrustManager r2 = (javax.net.ssl.X509TrustManager) r2
            goto L_0x0038
        L_0x0035:
            int r3 = r3 + 1
            goto L_0x0029
        L_0x0038:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.C1166dg.m19560a():javax.net.ssl.X509TrustManager");
    }
}
