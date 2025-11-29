package tencent.p740x3;

import android.net.http.X509TrustManagerExtensions;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;

/* renamed from: tencent.x3.s1 */
/* loaded from: classes.dex */
public final class C6585s1 {

    /* renamed from: a */
    public static final Set<String> f24619a;

    /* renamed from: b */
    public static X509TrustManagerExtensions f24620b;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    static {
        /*
            java.util.HashSet r0 = new java.util.HashSet
            r1 = 13
            r0.<init>(r1)
            tencent.p740x3.C6585s1.f24619a = r0
            java.lang.String r1 = "WoiWRyIOVNa9ihaBciRSC7XHjliYS9VwUGOIud4PB18="
            r0.add(r1)
            java.lang.String r1 = "SVqWumuteCQHvVIaALrOZXuzVVVeS7f4FGxxu6V+es4="
            r0.add(r1)
            java.lang.String r1 = "cAajgxHlj7GTSEIzIYIQxmEloOSoJq7VOaxWHfv72QM="
            r0.add(r1)
            java.lang.String r1 = "I/Lt/z7ekCWanjD0Cvj5EqXls2lOaThEA0H2Bg4BT/o="
            r0.add(r1)
            java.lang.String r1 = "Wd8xe/qfTwq3ylFNd3IpaqLHZbh2ZNCLluVzmeNkcpw="
            r0.add(r1)
            java.lang.String r1 = "JbQbUG5JMJUoI6brnx0x3vZF6jilxsapbXGVfjhN8Fg="
            r0.add(r1)
            java.lang.String r1 = "r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E="
            r0.add(r1)
            java.lang.String r1 = "UZJDjsNp1+4M5x9cbbdflB779y5YRBcV6Z6rBMLIrO4="
            r0.add(r1)
            java.lang.String r1 = "lnsM2T/O9/J84sJFdnrpsFp3awZJ+ZZbYpCWhGloaHI="
            r0.add(r1)
            java.lang.String r1 = "i7WTqTvh0OioIruIfFR4kMPnBqrS2rdiVPl/s2uC/CY="
            r0.add(r1)
            java.lang.String r1 = "uUwZgwDOxcBXrQcntwu+kYFpkiVkOaezL0WYEZ3anJc="
            r0.add(r1)
            java.lang.String r1 = "dolnbtzEBnELx/9lOEQ22e6OZO/QNb6VSSX2XHA3E7A="
            r0.add(r1)
            java.lang.String r1 = "2fRAUXyxl4A1/XHrKNBmc8bTkzA7y4FB/GLJuNAzCqY="
            r0.add(r1)
            r0 = 0
            tencent.p740x3.C6585s1.f24620b = r0
            android.net.http.X509TrustManagerExtensions r1 = new android.net.http.X509TrustManagerExtensions
            java.lang.String r2 = "Error in getting trust manager: "
            java.lang.String r3 = "SslPinningValidator"
            java.lang.String r4 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: java.security.KeyStoreException -> L63 java.security.NoSuchAlgorithmException -> L6a
            javax.net.ssl.TrustManagerFactory r4 = javax.net.ssl.TrustManagerFactory.getInstance(r4)     // Catch: java.security.KeyStoreException -> L63 java.security.NoSuchAlgorithmException -> L6a
            r4.init(r0)     // Catch: java.security.KeyStoreException -> L5f java.security.NoSuchAlgorithmException -> L61
            goto L70
        L5f:
            r5 = move-exception
            goto L66
        L61:
            r5 = move-exception
            goto L6d
        L63:
            r4 = move-exception
            r5 = r4
            r4 = r0
        L66:
            tencent.p740x3.C6483l1.m1573b(r3, r2, r5)
            goto L70
        L6a:
            r4 = move-exception
            r5 = r4
            r4 = r0
        L6d:
            tencent.p740x3.C6483l1.m1573b(r3, r2, r5)
        L70:
            if (r4 != 0) goto L73
            goto L88
        L73:
            javax.net.ssl.TrustManager[] r2 = r4.getTrustManagers()
            int r3 = r2.length
            r4 = 0
        L79:
            if (r4 >= r3) goto L88
            r5 = r2[r4]
            boolean r6 = r5 instanceof javax.net.ssl.X509TrustManager
            if (r6 == 0) goto L85
            r0 = r5
            javax.net.ssl.X509TrustManager r0 = (javax.net.ssl.X509TrustManager) r0
            goto L88
        L85:
            int r4 = r4 + 1
            goto L79
        L88:
            r1.<init>(r0)
            tencent.p740x3.C6585s1.f24620b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6585s1.<clinit>():void");
    }

    /* renamed from: a */
    public static void m1520a(HttpsURLConnection httpsURLConnection) {
        List<X509Certificate> checkServerTrusted;
        if (f24620b != null) {
            String str = "";
            try {
                Certificate[] serverCertificates = httpsURLConnection.getServerCertificates();
                checkServerTrusted = f24620b.checkServerTrusted((X509Certificate[]) Arrays.copyOf(serverCertificates, serverCertificates.length, X509Certificate[].class), "RSA", httpsURLConnection.getURL().getHost());
            } catch (NoSuchAlgorithmException e) {
                C6483l1.m1573b("SslPinningValidator", "Error in validating pinning: ", e);
            } catch (CertificateException e2) {
                C6483l1.m1573b("SslPinningValidator", "Error in getting certificate: ", e2);
            }
            if (checkServerTrusted != null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                for (X509Certificate x509Certificate : checkServerTrusted) {
                    byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                    messageDigest.update(encoded, 0, encoded.length);
                    String encodeToString = Base64.encodeToString(messageDigest.digest(), 2);
                    if (f24619a.contains(encodeToString)) {
                        C6483l1.m1574a(3, "SslPinningValidator", "Found matched pin: ".concat(String.valueOf(encodeToString)));
                        return;
                    }
                    str = str + "    sha256/" + encodeToString + ": " + x509Certificate.getSubjectDN().toString() + "\n";
                }
                throw new SSLPeerUnverifiedException("Certificate pinning failure!\n  Peer certificate chain:\n".concat(String.valueOf(str)));
            }
            throw new SSLPeerUnverifiedException("Empty trusted chain Certificate.");
        }
    }
}
