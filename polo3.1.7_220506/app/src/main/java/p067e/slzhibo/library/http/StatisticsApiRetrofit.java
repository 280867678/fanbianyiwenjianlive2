package p067e.slzhibo.library.http;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import p067e.slzhibo.library.http.interceptor.BaseUrlManagerInterceptor;
import p067e.slzhibo.library.http.interceptor.SignRequestInterceptor;
import p067e.slzhibo.library.http.interceptor.StatisticsHeaderInterceptor;
import p067e.slzhibo.library.utils.gsonconverter.GsonConverterFactory;
import p067e.slzhibo.library.utils.rxjava2adapter.RxJava2CallAdapterFactory;
import retrofit2.Retrofit;

/* renamed from: e.t.a.g.k */
/* loaded from: classes2.dex */
public class StatisticsApiRetrofit {

    /* renamed from: a */
    public ApiService f17656a;

    /* compiled from: StatisticsApiRetrofit.java */
    /* renamed from: e.t.a.g.k$b */
    /* loaded from: classes2.dex */
    public static class C4845b {

        /* renamed from: a */
        public static final StatisticsApiRetrofit f17657a = new StatisticsApiRetrofit();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4320a(String str, SSLSession sSLSession) {
        return true;
    }

    /* renamed from: c */
    public static StatisticsApiRetrofit m4318c() {
        return C4845b.f17657a;
    }

    /* renamed from: a */
    public ApiService m4321a() {
        return this.f17656a;
    }

    /* renamed from: b */
    public boolean m4319b() {
        return this.f17656a != null;
    }

    public StatisticsApiRetrofit() {
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f17656a = (ApiService) new Retrofit.Builder().baseUrl(AppUtils.getApiURl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.m1150a()).client(new OkHttpClient.Builder().addInterceptor(new BaseUrlManagerInterceptor()).addInterceptor(new StatisticsHeaderInterceptor()).addInterceptor(new SignRequestInterceptor()).connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(C4837e.f17649a).build()).build().create(ApiService.class);
        } catch (Exception unused) {
        }
    }
}
