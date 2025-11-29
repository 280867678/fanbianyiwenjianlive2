package com.huawei.p290a.p291a.p292a.p297b;

import android.content.Context;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3164b;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3165c;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3168f;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* renamed from: com.huawei.a.a.a.b.c */
/* loaded from: classes.dex */
public class C3172c extends SSLSocketFactory {
    @Deprecated

    /* renamed from: a */
    public static final X509HostnameVerifier f15225a = new BrowserCompatHostnameVerifier();
    @Deprecated

    /* renamed from: b */
    public static final X509HostnameVerifier f15226b = new StrictHostnameVerifier();

    /* renamed from: c */
    private static final String f15227c = C3172c.class.getSimpleName();

    /* renamed from: d */
    private static volatile C3172c f15228d = null;

    /* renamed from: e */
    private SSLContext f15229e;

    /* renamed from: f */
    private SSLSocket f15230f;

    /* renamed from: g */
    private Context f15231g;

    /* renamed from: h */
    private String[] f15232h;

    /* renamed from: i */
    private X509TrustManager f15233i;

    /* renamed from: j */
    private String[] f15234j;

    /* renamed from: k */
    private String[] f15235k;

    /* renamed from: l */
    private String[] f15236l;

    private C3172c(Context context) throws NoSuchAlgorithmException, CertificateException, KeyStoreException, IOException, KeyManagementException {
        this.f15229e = null;
        this.f15230f = null;
        if (context == null) {
            C3168f.m9506d(f15227c, "SecureSSLSocketFactory: context is null");
            return;
        }
        m9493b(context);
        m9495a(AbstractC3162a.m9536a());
        this.f15233i = C3173d.m9491a(context);
        this.f15229e.init(null, new X509TrustManager[]{this.f15233i}, new SecureRandom());
    }

    public C3172c(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f15229e = null;
        this.f15230f = null;
        this.f15229e = AbstractC3162a.m9536a();
        m9492b(x509TrustManager);
        this.f15229e.init(null, new X509TrustManager[]{x509TrustManager}, new SecureRandom());
    }

    /* renamed from: a */
    public static C3172c m9497a(Context context) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, IllegalAccessException, KeyManagementException, IllegalArgumentException {
        C3165c.m9517a(context);
        if (f15228d == null) {
            synchronized (C3172c.class) {
                if (f15228d == null) {
                    f15228d = new C3172c(context);
                }
            }
        }
        if (f15228d.f15231g == null && context != null) {
            f15228d.m9493b(context);
        }
        return f15228d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m9494a(X509TrustManager x509TrustManager) {
        C3168f.m9508b(f15227c, "ssf update socket factory trust manager");
        try {
            f15228d = new C3172c(x509TrustManager);
        } catch (KeyManagementException unused) {
            C3168f.m9506d(f15227c, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            C3168f.m9506d(f15227c, "NoSuchAlgorithmException");
        }
    }

    /* renamed from: a */
    public void m9495a(SSLContext sSLContext) {
        this.f15229e = sSLContext;
    }

    /* renamed from: b */
    public void m9493b(Context context) {
        this.f15231g = context.getApplicationContext();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f15232h;
        return strArr != null ? strArr : new String[0];
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException {
        C3168f.m9508b(f15227c, "createSocket: host , port");
        Socket createSocket = this.f15229e.getSocketFactory().createSocket(str, i);
        if (createSocket instanceof SSLSocket) {
            m9496a(createSocket);
            this.f15230f = (SSLSocket) createSocket;
            this.f15232h = (String[]) this.f15230f.getEnabledCipherSuites().clone();
        }
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException, UnknownHostException {
        return createSocket(str, i);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        C3168f.m9508b(f15227c, "createSocket");
        Socket createSocket = this.f15229e.getSocketFactory().createSocket(socket, str, i, z);
        if (createSocket instanceof SSLSocket) {
            m9496a(createSocket);
            this.f15230f = (SSLSocket) createSocket;
            this.f15232h = (String[]) this.f15230f.getEnabledCipherSuites().clone();
        }
        return createSocket;
    }

    /* renamed from: b */
    public void m9492b(X509TrustManager x509TrustManager) {
        this.f15233i = x509TrustManager;
    }

    /* renamed from: a */
    private void m9496a(Socket socket) {
        boolean z;
        boolean z2 = true;
        if (!C3164b.m9519a(this.f15236l)) {
            C3168f.m9508b(f15227c, "set protocols");
            AbstractC3162a.m9530c((SSLSocket) socket, this.f15236l);
            z = true;
        } else {
            z = false;
        }
        if (!C3164b.m9519a(this.f15235k) || !C3164b.m9519a(this.f15234j)) {
            C3168f.m9508b(f15227c, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            AbstractC3162a.m9529d(sSLSocket);
            if (!C3164b.m9519a(this.f15235k)) {
                AbstractC3162a.m9534a(sSLSocket, this.f15235k);
            } else {
                AbstractC3162a.m9532b(sSLSocket, this.f15234j);
            }
        } else {
            z2 = false;
        }
        if (!z) {
            C3168f.m9508b(f15227c, "set default protocols");
            AbstractC3162a.m9529d((SSLSocket) socket);
        }
        if (!z2) {
            C3168f.m9508b(f15227c, "set default cipher suites");
            AbstractC3162a.m9535a((SSLSocket) socket);
        }
    }
}
