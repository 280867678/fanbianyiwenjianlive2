package p067e.slzhibo.library.http;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.CustomGsonConverterFactory;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import p067e.slzhibo.library.utils.rxjava2adapter.RxJava2CallAdapterFactory;
import retrofit2.Retrofit;

/* renamed from: e.t.a.g.g */
/* loaded from: classes2.dex */
public class EventConfigRetrofit {

    /* renamed from: a */
    public ApiService f17652a;

    /* compiled from: EventConfigRetrofit.java */
    /* renamed from: e.t.a.g.g$b */
    /* loaded from: classes2.dex */
    public static class C4841b {

        /* renamed from: a */
        public static final EventConfigRetrofit f17653a = new EventConfigRetrofit();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4333a(String str, SSLSession sSLSession) {
        return true;
    }

    /* renamed from: c */
    public static EventConfigRetrofit m4331c() {
        return C4841b.f17653a;
    }

    /* renamed from: a */
    public ApiService m4334a() {
        return this.f17652a;
    }

    /* renamed from: b */
    public String m4332b() {
        return AppUtils.getDataReportConfigUrl();
    }

    public EventConfigRetrofit() {
        this.f17652a = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f17652a = (ApiService) new Retrofit.Builder().baseUrl(m4332b()).addConverterFactory(CustomGsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.m1150a()).client(new OkHttpClient.Builder().connectTimeout(6L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(C4835c.f17647a).build()).build().create(ApiService.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
