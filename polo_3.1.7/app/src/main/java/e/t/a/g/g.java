package e.t.a.g;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.CustomGsonConverterFactory;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* compiled from: EventConfigRetrofit.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public ApiService f11860a;

    /* compiled from: EventConfigRetrofit.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final g f11861a = new g();
    }

    public static /* synthetic */ boolean a(String str, SSLSession sSLSession) {
        return true;
    }

    public static g c() {
        return b.f11861a;
    }

    public ApiService a() {
        return this.f11860a;
    }

    public String b() {
        return AppUtils.getDataReportConfigUrl();
    }

    public g() {
        this.f11860a = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f11860a = (ApiService) new Retrofit.Builder().baseUrl(b()).addConverterFactory(CustomGsonConverterFactory.create()).addCallAdapterFactory(e.t.a.i.o0.g.a()).client(new OkHttpClient.Builder().connectTimeout(6L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(c.f11855a).build()).build().create(ApiService.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
