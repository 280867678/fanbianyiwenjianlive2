package p067e.slzhibo.library.http;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import p067e.slzhibo.library.http.interceptor.BaseUrlManagerInterceptor;
import p067e.slzhibo.library.utils.gsonconverter.GsonConverterFactory;
import p067e.slzhibo.library.utils.rxjava2adapter.RxJava2CallAdapterFactory;
import retrofit2.Retrofit;

/* renamed from: e.t.a.g.f */
/* loaded from: classes2.dex */
public class CacheApiRetrofit {

    /* renamed from: a */
    public ApiService f17650a;

    /* compiled from: CacheApiRetrofit.java */
    /* renamed from: e.t.a.g.f$b */
    /* loaded from: classes2.dex */
    public static class C4839b {

        /* renamed from: a */
        public static final CacheApiRetrofit f17651a = new CacheApiRetrofit();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4337a(String str, SSLSession sSLSession) {
        return true;
    }

    /* renamed from: b */
    public static CacheApiRetrofit m4336b() {
        return C4839b.f17651a;
    }

    /* renamed from: a */
    public ApiService m4338a() {
        return this.f17650a;
    }

    public CacheApiRetrofit() {
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f17650a = (ApiService) new Retrofit.Builder().baseUrl(AppUtils.getApiURl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.m1150a()).client(new OkHttpClient.Builder().addInterceptor(new BaseUrlManagerInterceptor()).connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(C4834b.f17646a).build()).build().create(ApiService.class);
        } catch (Exception unused) {
        }
    }
}
