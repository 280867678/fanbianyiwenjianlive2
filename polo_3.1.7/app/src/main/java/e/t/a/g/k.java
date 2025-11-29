package e.t.a.g;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.g.l.d;
import e.t.a.g.l.e;
import e.t.a.i.o0.g;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* compiled from: StatisticsApiRetrofit.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public ApiService f11864a;

    /* compiled from: StatisticsApiRetrofit.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final k f11865a = new k();
    }

    public static /* synthetic */ boolean a(String str, SSLSession sSLSession) {
        return true;
    }

    public static k c() {
        return b.f11865a;
    }

    public ApiService a() {
        return this.f11864a;
    }

    public boolean b() {
        return this.f11864a != null;
    }

    public k() {
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f11864a = (ApiService) new Retrofit.Builder().baseUrl(AppUtils.getApiURl()).addConverterFactory(e.t.a.i.i0.a.create()).addCallAdapterFactory(g.a()).client(new OkHttpClient.Builder().addInterceptor(new e.t.a.g.l.b()).addInterceptor(new e()).addInterceptor(new d()).connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(e.f11857a).build()).build().create(ApiService.class);
        } catch (Exception unused) {
        }
    }
}
