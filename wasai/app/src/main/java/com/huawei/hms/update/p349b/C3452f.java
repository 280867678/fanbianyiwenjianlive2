package com.huawei.hms.update.p349b;

import android.content.Context;
import com.huawei.hms.support.p344d.HMSLog;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: HttpsUtils.java */
/* renamed from: com.huawei.hms.update.b.f */
/* loaded from: classes.dex */
final class C3452f extends SSLSocketFactory {

    /* renamed from: a */
    private static final Object f16336a = new Object();

    /* renamed from: b */
    private static SocketFactory f16337b;

    /* renamed from: c */
    private final SSLContext f16338c = SSLContext.getInstance("TLSv1.2");

    /* renamed from: d */
    private Context f16339d;

    private C3452f(Context context) throws NoSuchAlgorithmException, KeyManagementException, CertificateException, KeyStoreException, IOException {
        this.f16339d = context;
        this.f16338c.init(null, new X509TrustManager[]{new SecureX509TrustManager(this.f16339d)}, null);
    }

    /* renamed from: a */
    public static SocketFactory m7928a(Context context) {
        Exception e;
        synchronized (f16336a) {
            try {
                try {
                    if (f16337b == null) {
                        f16337b = new C3452f(context);
                    }
                    return f16337b;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                HMSLog.m7975d("TLSSocketFactory", "Failed to new TLSSocketFactory instance." + e.getMessage());
                return SSLSocketFactory.getDefault();
            } catch (IllegalArgumentException e3) {
                e = e3;
                HMSLog.m7975d("TLSSocketFactory", "Failed to new TLSSocketFactory instance." + e.getMessage());
                return SSLSocketFactory.getDefault();
            } catch (KeyManagementException e4) {
                e = e4;
                HMSLog.m7975d("TLSSocketFactory", "Failed to new TLSSocketFactory instance." + e.getMessage());
                return SSLSocketFactory.getDefault();
            } catch (KeyStoreException e5) {
                e = e5;
                HMSLog.m7975d("TLSSocketFactory", "Failed to new TLSSocketFactory instance." + e.getMessage());
                return SSLSocketFactory.getDefault();
            } catch (NoSuchAlgorithmException e6) {
                e = e6;
                HMSLog.m7975d("TLSSocketFactory", "Failed to new TLSSocketFactory instance." + e.getMessage());
                return SSLSocketFactory.getDefault();
            } catch (CertificateException e7) {
                e = e7;
                HMSLog.m7975d("TLSSocketFactory", "Failed to new TLSSocketFactory instance." + e.getMessage());
                return SSLSocketFactory.getDefault();
            }
        }
    }

    /* renamed from: a */
    public static void m7925a(SSLSocket sSLSocket) {
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        if (!(enabledCipherSuites == null || enabledCipherSuites.length == 0)) {
            ArrayList arrayList = new ArrayList();
            for (String str : enabledCipherSuites) {
                if (!m7927a(str)) {
                    arrayList.add(str);
                }
            }
            sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[0]));
        }
    }

    /* renamed from: a */
    private static boolean m7927a(String str) {
        return str.contains("RC2") || str.contains("RC4") || str.contains("DES") || str.contains("MD2") || str.contains("MD4") || str.contains("MD5") || str.contains("ANON") || str.contains("NULL") || str.contains("SKIPJACK") || str.contains("SHA1") || str.contains("TEA") || str.contains("SHA0") || str.contains("RIPEMD") || str.contains("TLS_EMPTY_RENEGOTIATION_INFO_SCSV") || str.contains("aNULL") || str.contains("eNULL") || str.contains("TLS_DH_anon_WITH_AES_256_CBC_SHA") || str.contains("DES40") || str.contains("DESX") || str.contains("TLS_RSA") || str.contains("SSL_RSA");
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        Socket createSocket = this.f16338c.getSocketFactory().createSocket(socket, str, i, z);
        m7926a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException {
        Socket createSocket = this.f16338c.getSocketFactory().createSocket(str, i);
        m7926a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        Socket createSocket = this.f16338c.getSocketFactory().createSocket(str, i, inetAddress, i2);
        m7926a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        Socket createSocket = this.f16338c.getSocketFactory().createSocket(inetAddress, i);
        m7926a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        Socket createSocket = this.f16338c.getSocketFactory().createSocket(inetAddress, i, inetAddress2, i2);
        m7926a(createSocket);
        return createSocket;
    }

    /* renamed from: a */
    private void m7926a(Socket socket) {
        if (socket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socket;
            m7924b(sSLSocket);
            m7925a(sSLSocket);
        }
    }

    /* renamed from: b */
    private void m7924b(SSLSocket sSLSocket) {
        sSLSocket.setEnabledProtocols(new String[]{"TLSv1.2"});
    }
}
