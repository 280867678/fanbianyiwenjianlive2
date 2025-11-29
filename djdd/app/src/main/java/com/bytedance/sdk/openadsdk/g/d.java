package com.bytedance.sdk.openadsdk.g;

import com.bytedance.sdk.openadsdk.utils.ah;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.k;
import java.net.HttpURLConnection;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.security.cert.Certificate;

/* compiled from: TTAdHurlStack.java */
/* loaded from: classes.dex */
public class d extends k {

    /* renamed from: a  reason: collision with root package name */
    private SSLSocketFactory f3134a;

    /* renamed from: b  reason: collision with root package name */
    private HostnameVerifier f3135b = new HostnameVerifier() { // from class: com.bytedance.sdk.openadsdk.g.d.1
        /* renamed from: ًًًٌٌٍََُُِِّْْٟٜٟٟٕٟٓٛٓٔٛٛٚٗ٘ٗ٘ٙٝٙٔٚٛٓٝ  reason: not valid java name and contains not printable characters */
        private static int m2115(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 254717576;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍٍٍُُُُِِّّّّّّْْْٖٜٜٜٝٙٝ٘ٗٚٝ٘ٗٞٚٙٗ٘ٛٙ  reason: not valid java name and contains not printable characters */
        private static String m2116(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7281));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 63202));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17091));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            try {
                if (m2116("ᰘ\uf691䋭ﾌᰟ\uf691䊰ﾛᰚ\uf6cc䊠ﾐᰜ").intern().equalsIgnoreCase(str)) {
                    return ah.a((Certificate[]) sSLSession.getPeerCertificateChain());
                }
                return true;
            } catch (Throwable unused) {
                return true;
            }
        }
    };

    public d(k.b bVar, SSLSocketFactory sSLSocketFactory) {
        super(bVar, sSLSocketFactory);
        this.f3134a = sSLSocketFactory;
    }

    /* renamed from: ًٌٍََََُُُّْْٜٟٕٟٕٖٟٕٗٗٔٙٙٝٓٓٗٚٚ٘ٔ٘ٗٚٙٝٔ  reason: not valid java name and contains not printable characters */
    private static int m2113(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-845635436);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍٍَََّّّْْْْْٜٟٜٖٜٕٖٚٓٓٞٞٙٝٗٗٙٙٔٛٚ٘٘  reason: not valid java name and contains not printable characters */
    private static String m2114(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41658));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13563));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21144));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.k
    public boolean a(HttpURLConnection httpURLConnection) {
        if (!(httpURLConnection == null || httpURLConnection.getURL() == null)) {
            if (m2114("ꋒ㒏勬ﾏꋉ").intern().equalsIgnoreCase(httpURLConnection.getURL().getProtocol())) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                httpsURLConnection.setHostnameVerifier(this.f3135b);
                httpsURLConnection.setSSLSocketFactory(this.f3134a);
                return true;
            }
        }
        return super.a(httpURLConnection);
    }
}
