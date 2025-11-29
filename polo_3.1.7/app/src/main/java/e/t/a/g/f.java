package e.t.a.g;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.i.o0.g;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* compiled from: CacheApiRetrofit.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public ApiService f11858a;

    /* compiled from: CacheApiRetrofit.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final f f11859a = new f();
    }

    public static /* synthetic */ boolean a(String str, SSLSession sSLSession) {
        return true;
    }

    public static f b() {
        return b.f11859a;
    }

    public ApiService a() {
        return this.f11858a;
    }

    public f() {
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f11858a = (ApiService) new Retrofit.Builder().baseUrl(AppUtils.getApiURl()).addConverterFactory(e.t.a.i.i0.a.create()).addCallAdapterFactory(g.a()).client(new OkHttpClient.Builder().addInterceptor(new e.t.a.g.l.b()).connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(e.t.a.g.b.f11854a).build()).build().create(ApiService.class);
        } catch (Exception unused) {
        }
    }
}
