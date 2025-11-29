package com.lzy.okgo;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.cookie.CookieJarImpl;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.p261e.HttpsUtils;
import com.lzy.okgo.p262f.HttpUtils;
import com.lzy.okgo.request.DeleteRequest;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.HeadRequest;
import com.lzy.okgo.request.OptionsRequest;
import com.lzy.okgo.request.PatchRequest;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.request.PutRequest;
import com.lzy.okgo.request.TraceRequest;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okhttp3.AbstractC6431e;
import okhttp3.OkHttpClient;

/* renamed from: com.lzy.okgo.b */
/* loaded from: classes2.dex */
public class OkGo {

    /* renamed from: a */
    public static final long f26062a = 60000;

    /* renamed from: b */
    public static long f26063b = 300;

    /* renamed from: c */
    private Application f26064c;

    /* renamed from: d */
    private Handler f26065d;

    /* renamed from: e */
    private OkHttpClient f26066e;

    /* renamed from: f */
    private HttpParams f26067f;

    /* renamed from: g */
    private HttpHeaders f26068g;

    /* renamed from: h */
    private int f26069h;

    /* renamed from: i */
    private CacheMode f26070i;

    /* renamed from: j */
    private long f26071j;

    private OkGo() {
        this.f26065d = new Handler(Looper.getMainLooper());
        this.f26069h = 3;
        this.f26071j = -1L;
        this.f26070i = CacheMode.NO_CACHE;
        OkHttpClient.C6519a aVar = new OkHttpClient.C6519a();
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("OkGo");
        httpLoggingInterceptor.m10125a(HttpLoggingInterceptor.Level.BODY);
        httpLoggingInterceptor.m10123a(Level.INFO);
        aVar.m846a(httpLoggingInterceptor);
        aVar.m836c(60000L, TimeUnit.MILLISECONDS);
        aVar.m833d(60000L, TimeUnit.MILLISECONDS);
        aVar.m843b(60000L, TimeUnit.MILLISECONDS);
        HttpsUtils.C4632a a = HttpsUtils.m10221a();
        aVar.m857a(a.f26167a, a.f26168b);
        aVar.m859a(HttpsUtils.f26166b);
        this.f26066e = aVar.m837c();
    }

    /* renamed from: a */
    public static OkGo m10376a() {
        return C4600a.f26072a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OkGo.java */
    /* renamed from: com.lzy.okgo.b$a */
    /* loaded from: classes2.dex */
    public static class C4600a {

        /* renamed from: a */
        private static OkGo f26072a = new OkGo();

        private C4600a() {
        }
    }

    /* renamed from: a */
    public static <T> GetRequest<T> m10368a(String str) {
        return new GetRequest<>(str);
    }

    /* renamed from: b */
    public static <T> PostRequest<T> m10364b(String str) {
        return new PostRequest<>(str);
    }

    /* renamed from: c */
    public static <T> PutRequest<T> m10361c(String str) {
        return new PutRequest<>(str);
    }

    /* renamed from: d */
    public static <T> HeadRequest<T> m10359d(String str) {
        return new HeadRequest<>(str);
    }

    /* renamed from: e */
    public static <T> DeleteRequest<T> m10357e(String str) {
        return new DeleteRequest<>(str);
    }

    /* renamed from: f */
    public static <T> OptionsRequest<T> m10355f(String str) {
        return new OptionsRequest<>(str);
    }

    /* renamed from: g */
    public static <T> PatchRequest<T> m10353g(String str) {
        return new PatchRequest<>(str);
    }

    /* renamed from: h */
    public static <T> TraceRequest<T> m10351h(String str) {
        return new TraceRequest<>(str);
    }

    /* renamed from: a */
    public OkGo m10373a(Application application) {
        this.f26064c = application;
        return this;
    }

    /* renamed from: b */
    public Context m10365b() {
        HttpUtils.m10208a(this.f26064c, "please call OkGo.getInstance().init() first in application!");
        return this.f26064c;
    }

    /* renamed from: c */
    public Handler m10362c() {
        return this.f26065d;
    }

    /* renamed from: d */
    public OkHttpClient m10360d() {
        HttpUtils.m10208a(this.f26066e, "please call OkGo.getInstance().setOkHttpClient() first in application!");
        return this.f26066e;
    }

    /* renamed from: a */
    public OkGo m10367a(OkHttpClient zVar) {
        HttpUtils.m10208a(zVar, "okHttpClient == null");
        this.f26066e = zVar;
        return this;
    }

    /* renamed from: e */
    public CookieJarImpl m10358e() {
        return (CookieJarImpl) this.f26066e.m900h();
    }

    /* renamed from: a */
    public OkGo m10375a(int i) {
        if (i >= 0) {
            this.f26069h = i;
            return this;
        }
        throw new IllegalArgumentException("retryCount must > 0");
    }

    /* renamed from: f */
    public int m10356f() {
        return this.f26069h;
    }

    /* renamed from: a */
    public OkGo m10372a(CacheMode cacheMode) {
        this.f26070i = cacheMode;
        return this;
    }

    /* renamed from: g */
    public CacheMode m10354g() {
        return this.f26070i;
    }

    /* renamed from: a */
    public OkGo m10374a(long j) {
        if (j <= -1) {
            j = -1;
        }
        this.f26071j = j;
        return this;
    }

    /* renamed from: h */
    public long m10352h() {
        return this.f26071j;
    }

    /* renamed from: i */
    public HttpParams m10350i() {
        return this.f26067f;
    }

    /* renamed from: a */
    public OkGo m10370a(HttpParams httpParams) {
        if (this.f26067f == null) {
            this.f26067f = new HttpParams();
        }
        this.f26067f.put(httpParams);
        return this;
    }

    /* renamed from: j */
    public HttpHeaders m10349j() {
        return this.f26068g;
    }

    /* renamed from: a */
    public OkGo m10371a(HttpHeaders httpHeaders) {
        if (this.f26068g == null) {
            this.f26068g = new HttpHeaders();
        }
        this.f26068g.put(httpHeaders);
        return this;
    }

    /* renamed from: a */
    public void m10369a(Object obj) {
        if (obj != null) {
            for (AbstractC6431e eVar : m10360d().m886v().m1110e()) {
                if (obj.equals(eVar.mo1746a().m1885e())) {
                    eVar.mo1743c();
                }
            }
            for (AbstractC6431e eVar2 : m10360d().m886v().m1109f()) {
                if (obj.equals(eVar2.mo1746a().m1885e())) {
                    eVar2.mo1743c();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m10366a(OkHttpClient zVar, Object obj) {
        if (!(zVar == null || obj == null)) {
            for (AbstractC6431e eVar : zVar.m886v().m1110e()) {
                if (obj.equals(eVar.mo1746a().m1885e())) {
                    eVar.mo1743c();
                }
            }
            for (AbstractC6431e eVar2 : zVar.m886v().m1109f()) {
                if (obj.equals(eVar2.mo1746a().m1885e())) {
                    eVar2.mo1743c();
                }
            }
        }
    }

    /* renamed from: k */
    public void m10348k() {
        for (AbstractC6431e eVar : m10360d().m886v().m1110e()) {
            eVar.mo1743c();
        }
        for (AbstractC6431e eVar2 : m10360d().m886v().m1109f()) {
            eVar2.mo1743c();
        }
    }

    /* renamed from: b */
    public static void m10363b(OkHttpClient zVar) {
        if (zVar != null) {
            for (AbstractC6431e eVar : zVar.m886v().m1110e()) {
                eVar.mo1743c();
            }
            for (AbstractC6431e eVar2 : zVar.m886v().m1109f()) {
                eVar2.mo1743c();
            }
        }
    }
}
