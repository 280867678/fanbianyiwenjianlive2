package e.t.a.f;

import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.i.o0.g;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* compiled from: DownLoadRetrofit.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public ApiService f11830a;

    /* compiled from: DownLoadRetrofit.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final i f11831a = new i();
    }

    public static /* synthetic */ boolean a(String str, SSLSession sSLSession) {
        return true;
    }

    public static i c() {
        return b.f11831a;
    }

    public ApiService a() {
        return this.f11830a;
    }

    public boolean b() {
        return this.f11830a != null;
    }

    public i() {
        this.f11830a = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.f11830a = (ApiService) new Retrofit.Builder().baseUrl(AppUtils.getImgDownloadURl()).addConverterFactory(e.t.a.i.i0.a.create()).addCallAdapterFactory(g.a()).client(new OkHttpClient.Builder().addInterceptor(new h()).addInterceptor(new e.t.a.g.l.a()).connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(e.t.a.f.a.f11817a).build()).build().create(ApiService.class);
        } catch (Exception unused) {
        }
    }
}
