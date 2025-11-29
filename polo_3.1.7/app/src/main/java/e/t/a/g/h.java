package e.t.a.g;

import android.text.TextUtils;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.CustomGsonConverterFactory;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.g.l.c;
import e.t.a.i.o0.g;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* compiled from: EventReportRetrofit.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public ApiService f11862a;

    /* compiled from: EventReportRetrofit.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final h f11863a = new h();
    }

    public static /* synthetic */ boolean a(String str, SSLSession sSLSession) {
        return true;
    }

    public static h d() {
        return b.f11863a;
    }

    public ApiService a() {
        return this.f11862a;
    }

    public String b() {
        return AppUtils.getDataReportUrl();
    }

    public boolean c() {
        return !TextUtils.isEmpty(b()) && this.f11862a != null;
    }

    public h() {
        this.f11862a = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f11862a = (ApiService) new Retrofit.Builder().baseUrl(b()).addConverterFactory(CustomGsonConverterFactory.create()).addCallAdapterFactory(g.a()).client(new OkHttpClient.Builder().addInterceptor(new c()).connectTimeout(6L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(d.f11856a).build()).build().create(ApiService.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
