package com.niming.framework.image;

import cc.shinichi.library.p070a.p072b.p073a.ProgressManager;
import cc.shinichi.library.p070a.p072b.p073a.ProgressResponseBody;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* renamed from: com.niming.framework.image.g */
/* loaded from: classes2.dex */
public class UnsafeOkHttpClient {
    /* renamed from: a */
    public static OkHttpClient m11765a() {
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.niming.framework.image.g.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext instance = SSLContext.getInstance("SSL");
            instance.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = instance.getSocketFactory();
            OkHttpClient.C7587a aVar = new OkHttpClient.C7587a();
            aVar.m857a(socketFactory, (X509TrustManager) trustManagerArr[0]);
            aVar.m859a(new HostnameVerifier() { // from class: com.niming.framework.image.g.2
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
            aVar.m863a(new ProxySelector() { // from class: com.niming.framework.image.g.3
                @Override // java.net.ProxySelector
                public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
                }

                @Override // java.net.ProxySelector
                public List<Proxy> select(URI uri) {
                    return Collections.singletonList(Proxy.NO_PROXY);
                }
            });
            aVar.m843b(30L, TimeUnit.SECONDS);
            aVar.m836c(30L, TimeUnit.SECONDS);
            aVar.m839b(new Interceptor() { // from class: com.niming.framework.image.g.4
                @Override // okhttp3.Interceptor
                /* renamed from: a */
                public C7483ad mo544a(Interceptor.AbstractC7583a aVar2) throws IOException {
                    C7478ab a = aVar2.mo951a();
                    C7483ad a2 = aVar2.mo949a(a);
                    return a2.m1845i().m1827a(new ProgressResponseBody(a.m1892a().toString(), ProgressManager.f10119a, a2.m1846h())).m1836a();
                }
            });
            return aVar.m837c();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
