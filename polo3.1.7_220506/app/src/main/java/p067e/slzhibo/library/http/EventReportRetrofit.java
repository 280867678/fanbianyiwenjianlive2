package p067e.slzhibo.library.http;

import android.text.TextUtils;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.CustomGsonConverterFactory;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import p067e.slzhibo.library.http.interceptor.GzipHeaderInterceptor;
import p067e.slzhibo.library.utils.rxjava2adapter.RxJava2CallAdapterFactory;
import retrofit2.Retrofit;

/* renamed from: e.t.a.g.h */
/* loaded from: classes2.dex */
public class EventReportRetrofit {

    /* renamed from: a */
    public ApiService f17654a;

    /* compiled from: EventReportRetrofit.java */
    /* renamed from: e.t.a.g.h$b */
    /* loaded from: classes2.dex */
    public static class C4843b {

        /* renamed from: a */
        public static final EventReportRetrofit f17655a = new EventReportRetrofit();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4328a(String str, SSLSession sSLSession) {
        return true;
    }

    /* renamed from: d */
    public static EventReportRetrofit m4325d() {
        return C4843b.f17655a;
    }

    /* renamed from: a */
    public ApiService m4329a() {
        return this.f17654a;
    }

    /* renamed from: b */
    public String m4327b() {
        return AppUtils.getDataReportUrl();
    }

    /* renamed from: c */
    public boolean m4326c() {
        return !TextUtils.isEmpty(m4327b()) && this.f17654a != null;
    }

    public EventReportRetrofit() {
        this.f17654a = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f17654a = (ApiService) new Retrofit.Builder().baseUrl(m4327b()).addConverterFactory(CustomGsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.m1150a()).client(new OkHttpClient.Builder().addInterceptor(new GzipHeaderInterceptor()).connectTimeout(6L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(C4836d.f17648a).build()).build().create(ApiService.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
