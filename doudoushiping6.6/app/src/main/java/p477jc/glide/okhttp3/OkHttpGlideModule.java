package p477jc.glide.okhttp3;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import java.io.InputStream;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.C20164z;
import p477jc.glide.Glide;
import p477jc.glide.GlideBuilder;
import p477jc.glide.Registry;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.module.GlideModule;
import p477jc.glide.okhttp3.OkHttpUrlLoader;

@Deprecated
/* renamed from: jc.glide.okhttp3.OkHttpGlideModule */
/* loaded from: classes.dex */
public class OkHttpGlideModule implements GlideModule {
    @Override // p477jc.glide.module.AppliesOptions
    public void applyOptions(@AbstractC0208af Context context, @AbstractC0208af GlideBuilder glideBuilder) {
    }

    @Override // p477jc.glide.module.RegistersComponents
    public void registerComponents(Context context, Glide glide, Registry registry) {
        registry.replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(getUnsafeOkHttpClient()));
    }

    public C20164z getUnsafeOkHttpClient() {
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: jc.glide.okhttp3.OkHttpGlideModule.1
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
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            C20164z.C20166a aVar = new C20164z.C20166a();
            aVar.m7545a(socketFactory, (X509TrustManager) trustManagerArr[0]);
            aVar.m7547a(new HostnameVerifier() { // from class: jc.glide.okhttp3.OkHttpGlideModule.2
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
            aVar.m7531b(20L, TimeUnit.SECONDS);
            aVar.m7524c(20L, TimeUnit.SECONDS);
            return aVar.m7525c();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
