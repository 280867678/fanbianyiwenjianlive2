package com.huawei.hms.p329g;

import android.content.Context;
import android.os.Build;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.huawei.hms.g.i */
/* loaded from: classes.dex */
public final class C3387i extends SSLSocketFactory {

    /* renamed from: a */
    private static final String[] f15949a = {"3DES", "DES", "MD5", "RC4", "aNULL", "eNULL", "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "DESX", "DES40", "RC2", "ANON", "NULL", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", "TLS_RSA"};

    /* renamed from: c */
    private static SocketFactory f15950c;

    /* renamed from: b */
    private final SSLContext f15951b = SSLContext.getInstance("TLSv1.2");

    private C3387i(Context context) {
        this.f15951b.init(null, new X509TrustManager[]{new C3391l(context)}, null);
    }

    /* renamed from: a */
    public static SocketFactory m8407a(Context context) {
        return m8403b(context);
    }

    /* renamed from: a */
    private void m8405a(Socket socket) {
        if (socket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socket;
            m8404a(sSLSocket);
            m8402b(sSLSocket);
        }
    }

    /* renamed from: a */
    private void m8404a(SSLSocket sSLSocket) {
        if (sSLSocket != null && Build.VERSION.SDK_INT >= 16) {
            sSLSocket.setEnabledProtocols(new String[]{"TLSv1.2"});
        }
    }

    /* renamed from: a */
    private static boolean m8406a(String str) {
        for (String str2 : f15949a) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private static synchronized SocketFactory m8403b(Context context) {
        String str;
        String str2;
        synchronized (C3387i.class) {
            try {
                if (f15950c == null) {
                    f15950c = new C3387i(context);
                }
                return f15950c;
            } catch (IOException unused) {
                str = "Factory";
                str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,IO!";
                C3385g.m8413c(str, str2);
                return null;
            } catch (KeyManagementException unused2) {
                str = "Factory";
                str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Key Manage!";
                C3385g.m8413c(str, str2);
                return null;
            } catch (KeyStoreException unused3) {
                str = "Factory";
                str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Key Store!";
                C3385g.m8413c(str, str2);
                return null;
            } catch (NoSuchAlgorithmException unused4) {
                str = "Factory";
                str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Algorithm Exception!";
                C3385g.m8413c(str, str2);
                return null;
            } catch (GeneralSecurityException unused5) {
                str = "Factory";
                str2 = "getLocalInstanceLock(): GeneralSecurityException: Failed to new SSLSocketFactory instance";
                C3385g.m8413c(str, str2);
                return null;
            }
        }
    }

    /* renamed from: b */
    private static void m8402b(SSLSocket sSLSocket) {
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        if (!(enabledCipherSuites == null || enabledCipherSuites.length == 0)) {
            ArrayList arrayList = new ArrayList();
            for (String str : enabledCipherSuites) {
                if (!m8406a(str)) {
                    arrayList.add(str);
                }
            }
            sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
        }
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        Socket createSocket = this.f15951b.getSocketFactory().createSocket(str, i);
        m8405a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        return createSocket(str, i);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        return createSocket(inetAddress.getHostAddress(), i);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        return createSocket(inetAddress.getHostAddress(), i);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) {
        Socket createSocket = this.f15951b.getSocketFactory().createSocket(socket, str, i, z);
        m8405a(createSocket);
        return createSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }
}
