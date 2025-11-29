package p067e.slzhibo.library.download;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import p067e.slzhibo.library.http.interceptor.AddHeaderInterceptor;
import p067e.slzhibo.library.utils.gsonconverter.GsonConverterFactory;
import p067e.slzhibo.library.utils.rxjava2adapter.RxJava2CallAdapterFactory;
import retrofit2.Retrofit;

/* renamed from: e.t.a.f.i */
/* loaded from: classes2.dex */
public class DownLoadRetrofit {

    /* renamed from: a */
    public ApiService f17622a;

    /* compiled from: DownLoadRetrofit.java */
    /* renamed from: e.t.a.f.i$b */
    /* loaded from: classes2.dex */
    public static class C4809b {

        /* renamed from: a */
        public static final DownLoadRetrofit f17623a = new DownLoadRetrofit();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4416a(String str, SSLSession sSLSession) {
        return true;
    }

    /* renamed from: c */
    public static DownLoadRetrofit m4414c() {
        return C4809b.f17623a;
    }

    /* renamed from: a */
    public ApiService m4417a() {
        return this.f17622a;
    }

    /* renamed from: b */
    public boolean m4415b() {
        return this.f17622a != null;
    }

    public DownLoadRetrofit() {
        this.f17622a = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f17622a = (ApiService) new Retrofit.Builder().baseUrl(AppUtils.getImgDownloadURl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.m1150a()).client(new OkHttpClient.Builder().addInterceptor(new DownBaseUrlManagerInterceptor()).addInterceptor(new AddHeaderInterceptor()).connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(C4800a.f17609a).build()).build().create(ApiService.class);
        } catch (Exception unused) {
        }
    }
}
