package com.huawei.p290a.p291a.p292a.p297b;

import com.huawei.p290a.p291a.p292a.p297b.p298a.C3164b;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3168f;
import java.io.IOException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* renamed from: com.huawei.a.a.a.b.b */
/* loaded from: classes.dex */
public class C3171b extends SSLSocketFactory {

    /* renamed from: a */
    public static final X509HostnameVerifier f15214a = new BrowserCompatHostnameVerifier();

    /* renamed from: b */
    public static final X509HostnameVerifier f15215b = new StrictHostnameVerifier();

    /* renamed from: c */
    private static final String f15216c = C3171b.class.getSimpleName();

    /* renamed from: d */
    private static volatile C3171b f15217d = null;

    /* renamed from: g */
    private String[] f15220g;

    /* renamed from: h */
    private X509TrustManager f15221h;

    /* renamed from: i */
    private String[] f15222i;

    /* renamed from: j */
    private String[] f15223j;

    /* renamed from: k */
    private String[] f15224k;

    /* renamed from: f */
    private SSLSocket f15219f = null;

    /* renamed from: e */
    private SSLContext f15218e = AbstractC3162a.m9536a();

    public C3171b(KeyStore keyStore, X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException, IllegalArgumentException {
        super(keyStore);
        m9498b(x509TrustManager);
        this.f15218e.init(null, new X509TrustManager[]{x509TrustManager}, new SecureRandom());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m9499a(X509TrustManager x509TrustManager) {
        C3168f.m9508b(f15216c, "sasf update socket factory trust manager");
        try {
            f15217d = new C3171b(null, x509TrustManager);
        } catch (IOException unused) {
            C3168f.m9506d(f15216c, "IOException");
        } catch (KeyManagementException unused2) {
            C3168f.m9506d(f15216c, "KeyManagementException");
        } catch (KeyStoreException unused3) {
            C3168f.m9506d(f15216c, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused4) {
            C3168f.m9506d(f15216c, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused5) {
            C3168f.m9506d(f15216c, "UnrecoverableKeyException");
        } catch (CertificateException unused6) {
            C3168f.m9506d(f15216c, "CertificateException");
        }
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        C3168f.m9508b(f15216c, "createSocket: socket host port autoClose");
        Socket createSocket = this.f15218e.getSocketFactory().createSocket(socket, str, i, z);
        if (createSocket instanceof SSLSocket) {
            m9500a(createSocket);
            this.f15219f = (SSLSocket) createSocket;
            this.f15220g = (String[]) this.f15219f.getEnabledCipherSuites().clone();
        }
        return createSocket;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        C3168f.m9508b(f15216c, "createSocket: ");
        Socket createSocket = this.f15218e.getSocketFactory().createSocket();
        if (createSocket instanceof SSLSocket) {
            m9500a(createSocket);
            this.f15219f = (SSLSocket) createSocket;
            this.f15220g = (String[]) this.f15219f.getEnabledCipherSuites().clone();
        }
        return createSocket;
    }

    /* renamed from: b */
    public void m9498b(X509TrustManager x509TrustManager) {
        this.f15221h = x509TrustManager;
    }

    /* renamed from: a */
    private void m9500a(Socket socket) {
        boolean z;
        boolean z2 = true;
        if (!C3164b.m9519a(this.f15224k)) {
            C3168f.m9508b(f15216c, "set protocols");
            AbstractC3162a.m9530c((SSLSocket) socket, this.f15224k);
            z = true;
        } else {
            z = false;
        }
        if (!C3164b.m9519a(this.f15223j) || !C3164b.m9519a(this.f15222i)) {
            C3168f.m9508b(f15216c, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            AbstractC3162a.m9529d(sSLSocket);
            if (!C3164b.m9519a(this.f15223j)) {
                AbstractC3162a.m9534a(sSLSocket, this.f15223j);
            } else {
                AbstractC3162a.m9532b(sSLSocket, this.f15222i);
            }
        } else {
            z2 = false;
        }
        if (!z) {
            C3168f.m9508b(f15216c, "set default protocols");
            AbstractC3162a.m9529d((SSLSocket) socket);
        }
        if (!z2) {
            C3168f.m9508b(f15216c, "set default cipher suites");
            AbstractC3162a.m9535a((SSLSocket) socket);
        }
    }
}
