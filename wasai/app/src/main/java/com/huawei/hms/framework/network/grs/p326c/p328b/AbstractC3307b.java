package com.huawei.hms.framework.network.grs.p326c.p328b;

import android.os.Build;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

/* renamed from: com.huawei.hms.framework.network.grs.c.b.b */
/* loaded from: classes.dex */
public abstract class AbstractC3307b {

    /* renamed from: a */
    private static final String[] f15755a = {"TLS_DHE_DSS_WITH_AES_128_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA"};

    /* renamed from: b */
    private static final String[] f15756b = {"TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384"};

    /* renamed from: c */
    private static final String[] f15757c = {"TLS_RSA", "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "NULL", "RC4", "DES", "DESX", "DES40", "RC2", "MD5", "ANON", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV"};

    /* renamed from: d */
    private static final String[] f15758d = {"TEA", "SHA0", "MD2", "MD4", "RIPEMD", "NULL", "RC4", "DES", "DESX", "DES40", "RC2", "MD5", "ANON", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV"};

    /* renamed from: e */
    private static final String[] f15759e = {"CBC", "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "NULL", "RC4", "DES", "DESX", "DES40", "RC2", "MD5", "ANON", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV"};

    /* renamed from: a */
    public static SSLContext m8817a() {
        return SSLContext.getInstance(Build.VERSION.SDK_INT >= 29 ? "TLSv1.3" : Build.VERSION.SDK_INT >= 16 ? "TLSv1.2" : "TLS");
    }

    /* renamed from: a */
    public static void m8816a(SSLSocket sSLSocket) {
        if (sSLSocket != null && !m8814b(sSLSocket)) {
            m8813c(sSLSocket);
        }
    }

    /* renamed from: a */
    private static boolean m8815a(SSLSocket sSLSocket, boolean z) {
        if (sSLSocket == null) {
            return false;
        }
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        ArrayList arrayList = new ArrayList();
        String[] strArr = z ? Build.VERSION.SDK_INT > 19 ? f15759e : f15758d : f15757c;
        int length = enabledCipherSuites.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            String str = enabledCipherSuites[i];
            String upperCase = str.toUpperCase(Locale.ENGLISH);
            int length2 = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    z2 = false;
                    break;
                } else if (upperCase.contains(strArr[i2].toUpperCase(Locale.ENGLISH))) {
                    break;
                } else {
                    i2++;
                }
            }
            if (!z2) {
                arrayList.add(str);
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
        return true;
    }

    /* renamed from: b */
    public static boolean m8814b(SSLSocket sSLSocket) {
        if (sSLSocket == null) {
            return false;
        }
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        Logger.m8954v("SSLUtil", "before filter algriom: " + Arrays.asList(enabledCipherSuites));
        ArrayList arrayList = new ArrayList();
        List asList = Arrays.asList(f15756b);
        List asList2 = Arrays.asList(f15755a);
        for (String str : enabledCipherSuites) {
            String upperCase = str.toUpperCase(Locale.ENGLISH);
            if (Build.VERSION.SDK_INT > 19) {
                if (!asList.contains(upperCase)) {
                }
                arrayList.add(str);
            } else {
                if (!asList2.contains(upperCase)) {
                }
                arrayList.add(str);
            }
        }
        Logger.m8954v("SSLUtil", "after filter algriom: " + arrayList);
        if (arrayList.isEmpty()) {
            return false;
        }
        sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
        return true;
    }

    /* renamed from: c */
    public static boolean m8813c(SSLSocket sSLSocket) {
        return m8815a(sSLSocket, false);
    }

    /* renamed from: d */
    public static void m8812d(SSLSocket sSLSocket) {
        String str;
        if (sSLSocket != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                sSLSocket.setEnabledProtocols(new String[]{"TLSv1.3", "TLSv1.2"});
            }
            if (Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT < 29) {
                str = "TLSv1.2";
            } else if (Build.VERSION.SDK_INT < 16) {
                str = "TLSv1";
            } else {
                return;
            }
            sSLSocket.setEnabledProtocols(new String[]{str});
        }
    }

    /* renamed from: e */
    public static void m8811e(SSLSocket sSLSocket) {
        if (sSLSocket != null) {
            m8812d(sSLSocket);
            m8816a(sSLSocket);
            Logger.m8953v("SSLUtil", "current platform level is{%d},protocols is{%s} and safeCipherSuites is{%s}", Integer.valueOf(Build.VERSION.SDK_INT), Arrays.toString(sSLSocket.getEnabledProtocols()), Arrays.toString(sSLSocket.getEnabledCipherSuites()));
        }
    }
}
