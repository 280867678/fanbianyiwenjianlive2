package com.huawei.hms.framework.network.grs.p326c.p328b;

import android.content.Context;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* renamed from: com.huawei.hms.framework.network.grs.c.b.c */
/* loaded from: classes.dex */
public class C3308c extends SSLSocketFactory {

    /* renamed from: a */
    public static final X509HostnameVerifier f15760a = new BrowserCompatHostnameVerifier();

    /* renamed from: b */
    public static final X509HostnameVerifier f15761b = new StrictHostnameVerifier();

    /* renamed from: c */
    private static volatile C3308c f15762c = null;

    /* renamed from: d */
    private static String[] f15763d = null;

    /* renamed from: e */
    private SSLContext f15764e;

    /* renamed from: f */
    private Context f15765f;

    private C3308c(Context context, String str) {
        this.f15764e = null;
        this.f15765f = context;
        this.f15764e = AbstractC3307b.m8817a();
        this.f15764e.init(null, new X509TrustManager[]{new C3309d(this.f15765f, str)}, null);
    }

    /* renamed from: a */
    public static C3308c m8810a(Context context, String str) {
        if (f15762c == null) {
            synchronized (C3308c.class) {
                if (f15762c == null) {
                    f15762c = new C3308c(context, str);
                }
            }
        }
        return f15762c;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        Socket createSocket = this.f15764e.getSocketFactory().createSocket(str, i);
        if (createSocket instanceof SSLSocket) {
            AbstractC3307b.m8811e((SSLSocket) createSocket);
        }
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
        Socket createSocket = this.f15764e.getSocketFactory().createSocket(socket, str, i, z);
        if (createSocket instanceof SSLSocket) {
            AbstractC3307b.m8811e((SSLSocket) createSocket);
        }
        return createSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        String[] strArr = f15763d;
        return strArr != null ? (String[]) strArr.clone() : new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }
}
