package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.os.Build;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* compiled from: TLSSocketFactory.java */
/* loaded from: classes.dex */
public class h extends SSLSocketFactory {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f2991a;

    /* renamed from: b  reason: collision with root package name */
    private static final X509TrustManager f2992b;

    /* renamed from: c  reason: collision with root package name */
    private SSLSocketFactory f2993c;

    static {
        int i2 = Build.VERSION.SDK_INT;
        String intern = m2002("㼑懆稙ﾉ㽴憤穸").intern();
        String intern2 = m2002("㼑懆稙ﾉ㽴憤穻").intern();
        String intern3 = m2002("㼑懆稙ﾉ㽴").intern();
        if (i2 >= 26) {
            f2991a = new String[]{intern3, intern2, intern};
        } else {
            String intern4 = m2002("㼖懙稆ﾉ㽶").intern();
            if (i2 >= 16) {
                f2991a = new String[]{intern4, intern3, intern2, intern};
            } else {
                f2991a = new String[]{intern4, intern3};
            }
        }
        f2992b = new X509TrustManager() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.h.1
            /* renamed from: ًًًٍٍٍََُُُِِِّْٟٟٖٟٟٖٜٟٜ٘ٛٓٔٔٚٚ٘ٙٝٛٚ٘ٙٞ  reason: not valid java name and contains not printable characters */
            private static int m2003(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 1233061748;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٍٍٍََُُُِِِّّّٕٜٟٜٖٟٓٛٙٚٝٔٞٚٝٔٗٛٗٝٞٚٓٚٓٚ  reason: not valid java name and contains not printable characters */
            private static String m2004(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 48402));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 18085));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 41320));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        };
    }

    public h() {
        try {
            SSLContext instance = SSLContext.getInstance(m2002("㼑懆稙").intern());
            instance.init(null, new TrustManager[]{f2992b}, new SecureRandom());
            this.f2993c = instance.getSocketFactory();
        } catch (Exception e2) {
            s.c(m2002("㼑懆稙ﾬ㼪懩稡ﾚ㼱懌稫ﾜ㼱懥稸ﾆ").intern(), m2002("㼑懆稙ﾬ㼪懩稡ﾚ㼱懌稫ﾜ㼱懥稸ﾆ㽥懯稸ﾍ㼪懸穰\uffdf").intern(), e2);
        }
    }

    private static void a(Socket socket) {
        if (socket instanceof SSLSocket) {
            ((SSLSocket) socket).setEnabledProtocols(f2991a);
        }
    }

    /* renamed from: ًًٌٌٍٍٍَََََُُُِِّٖٜٟٟٜٟٟٕٓٞٞٓٛٔٚٛٗ٘ٓٙٓٚ  reason: not valid java name and contains not printable characters */
    private static int m2001(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1108194009);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَََُُُُِّّّْٖٕٟٜٖٜٜٖٕٟٜٓ٘ٔ٘٘ٗٞ٘ٛٛٝٛٗ  reason: not valid java name and contains not printable characters */
    private static String m2002(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16197));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24970));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31306));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i2, boolean z) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory == null) {
            return null;
        }
        Socket createSocket = sSLSocketFactory.createSocket(socket, str, i2, z);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory.getDefaultCipherSuites();
        }
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory.getSupportedCipherSuites();
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i2) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory == null) {
            return null;
        }
        Socket createSocket = sSLSocketFactory.createSocket(str, i2);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i2, InetAddress inetAddress, int i3) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory == null) {
            return null;
        }
        Socket createSocket = sSLSocketFactory.createSocket(str, i2, inetAddress, i3);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i2) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory == null) {
            return null;
        }
        Socket createSocket = sSLSocketFactory.createSocket(inetAddress, i2);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i3) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory == null) {
            return null;
        }
        Socket createSocket = sSLSocketFactory.createSocket(inetAddress, i2, inetAddress2, i3);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f2993c;
        if (sSLSocketFactory == null) {
            return null;
        }
        Socket createSocket = sSLSocketFactory.createSocket();
        a(createSocket);
        return createSocket;
    }
}
