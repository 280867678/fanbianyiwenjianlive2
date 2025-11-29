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
import com.lzy.okgo.p285e.HttpsUtils;
import com.lzy.okgo.p286f.HttpUtils;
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
import okhttp3.AbstractC7499e;
import okhttp3.OkHttpClient;

/* renamed from: com.lzy.okgo.b */
/* loaded from: classes2.dex */
public class OkGo {

    /* renamed from: a */
    public static final long f28246a = 60000;

    /* renamed from: b */
    public static long f28247b = 300;

    /* renamed from: c */
    private Application f28248c;

    /* renamed from: d */
    private Handler f28249d;

    /* renamed from: e */
    private OkHttpClient f28250e;

    /* renamed from: f */
    private HttpParams f28251f;

    /* renamed from: g */
    private HttpHeaders f28252g;

    /* renamed from: h */
    private int f28253h;

    /* renamed from: i */
    private CacheMode f28254i;

    /* renamed from: j */
    private long f28255j;

    private OkGo() {
        this.f28249d = new Handler(Looper.getMainLooper());
        this.f28253h = 3;
        this.f28255j = -1L;
        this.f28254i = CacheMode.NO_CACHE;
        OkHttpClient.C7587a aVar = new OkHttpClient.C7587a();
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("OkGo");
        httpLoggingInterceptor.m12537a(HttpLoggingInterceptor.Level.BODY);
        httpLoggingInterceptor.m12535a(Level.INFO);
        aVar.m846a(httpLoggingInterceptor);
        aVar.m836c(60000L, TimeUnit.MILLISECONDS);
        aVar.m833d(60000L, TimeUnit.MILLISECONDS);
        aVar.m843b(60000L, TimeUnit.MILLISECONDS);
        HttpsUtils.C5021a a = HttpsUtils.m12634a();
        aVar.m857a(a.f28351a, a.f28352b);
        aVar.m859a(HttpsUtils.f28350b);
        this.f28250e = aVar.m837c();
    }

    /* renamed from: a */
    public static OkGo m12789a() {
        return C4989a.f28256a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OkGo.java */
    /* renamed from: com.lzy.okgo.b$a */
    /* loaded from: classes2.dex */
    public static class C4989a {

        /* renamed from: a */
        private static OkGo f28256a = new OkGo();

        private C4989a() {
        }
    }

    /* renamed from: a */
    public static <T> GetRequest<T> m12781a(String str) {
        return new GetRequest<>(str);
    }

    /* renamed from: b */
    public static <T> PostRequest<T> m12777b(String str) {
        return new PostRequest<>(str);
    }

    /* renamed from: c */
    public static <T> PutRequest<T> m12774c(String str) {
        return new PutRequest<>(str);
    }

    /* renamed from: d */
    public static <T> HeadRequest<T> m12772d(String str) {
        return new HeadRequest<>(str);
    }

    /* renamed from: e */
    public static <T> DeleteRequest<T> m12770e(String str) {
        return new DeleteRequest<>(str);
    }

    /* renamed from: f */
    public static <T> OptionsRequest<T> m12768f(String str) {
        return new OptionsRequest<>(str);
    }

    /* renamed from: g */
    public static <T> PatchRequest<T> m12766g(String str) {
        return new PatchRequest<>(str);
    }

    /* renamed from: h */
    public static <T> TraceRequest<T> m12764h(String str) {
        return new TraceRequest<>(str);
    }

    /* renamed from: a */
    public OkGo m12786a(Application application) {
        this.f28248c = application;
        return this;
    }

    /* renamed from: b */
    public Context m12778b() {
        HttpUtils.m12621a(this.f28248c, "please call OkGo.getInstance().init() first in application!");
        return this.f28248c;
    }

    /* renamed from: c */
    public Handler m12775c() {
        return this.f28249d;
    }

    /* renamed from: d */
    public OkHttpClient m12773d() {
        HttpUtils.m12621a(this.f28250e, "please call OkGo.getInstance().setOkHttpClient() first in application!");
        return this.f28250e;
    }

    /* renamed from: a */
    public OkGo m12780a(OkHttpClient zVar) {
        HttpUtils.m12621a(zVar, "okHttpClient == null");
        this.f28250e = zVar;
        return this;
    }

    /* renamed from: e */
    public CookieJarImpl m12771e() {
        return (CookieJarImpl) this.f28250e.m900h();
    }

    /* renamed from: a */
    public OkGo m12788a(int i) {
        if (i >= 0) {
            this.f28253h = i;
            return this;
        }
        throw new IllegalArgumentException("retryCount must > 0");
    }

    /* renamed from: f */
    public int m12769f() {
        return this.f28253h;
    }

    /* renamed from: a */
    public OkGo m12785a(CacheMode cacheMode) {
        this.f28254i = cacheMode;
        return this;
    }

    /* renamed from: g */
    public CacheMode m12767g() {
        return this.f28254i;
    }

    /* renamed from: a */
    public OkGo m12787a(long j) {
        if (j <= -1) {
            j = -1;
        }
        this.f28255j = j;
        return this;
    }

    /* renamed from: h */
    public long m12765h() {
        return this.f28255j;
    }

    /* renamed from: i */
    public HttpParams m12763i() {
        return this.f28251f;
    }

    /* renamed from: a */
    public OkGo m12783a(HttpParams httpParams) {
        if (this.f28251f == null) {
            this.f28251f = new HttpParams();
        }
        this.f28251f.put(httpParams);
        return this;
    }

    /* renamed from: j */
    public HttpHeaders m12762j() {
        return this.f28252g;
    }

    /* renamed from: a */
    public OkGo m12784a(HttpHeaders httpHeaders) {
        if (this.f28252g == null) {
            this.f28252g = new HttpHeaders();
        }
        this.f28252g.put(httpHeaders);
        return this;
    }

    /* renamed from: a */
    public void m12782a(Object obj) {
        if (obj != null) {
            for (AbstractC7499e eVar : m12773d().m886v().m1110e()) {
                if (obj.equals(eVar.mo1746a().m1885e())) {
                    eVar.mo1743c();
                }
            }
            for (AbstractC7499e eVar2 : m12773d().m886v().m1109f()) {
                if (obj.equals(eVar2.mo1746a().m1885e())) {
                    eVar2.mo1743c();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m12779a(OkHttpClient zVar, Object obj) {
        if (!(zVar == null || obj == null)) {
            for (AbstractC7499e eVar : zVar.m886v().m1110e()) {
                if (obj.equals(eVar.mo1746a().m1885e())) {
                    eVar.mo1743c();
                }
            }
            for (AbstractC7499e eVar2 : zVar.m886v().m1109f()) {
                if (obj.equals(eVar2.mo1746a().m1885e())) {
                    eVar2.mo1743c();
                }
            }
        }
    }

    /* renamed from: k */
    public void m12761k() {
        for (AbstractC7499e eVar : m12773d().m886v().m1110e()) {
            eVar.mo1743c();
        }
        for (AbstractC7499e eVar2 : m12773d().m886v().m1109f()) {
            eVar2.mo1743c();
        }
    }

    /* renamed from: b */
    public static void m12776b(OkHttpClient zVar) {
        if (zVar != null) {
            for (AbstractC7499e eVar : zVar.m886v().m1110e()) {
                eVar.mo1743c();
            }
            for (AbstractC7499e eVar2 : zVar.m886v().m1109f()) {
                eVar2.mo1743c();
            }
        }
    }
}
