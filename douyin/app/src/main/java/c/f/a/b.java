package c.f.a;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import c.f.a.h.a;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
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
import okhttp3.e;
import okhttp3.z;

/* compiled from: OkGo.java */
/* loaded from: classes2.dex */
public class b {
    public static final long i = 60000;
    public static long j = 300;

    /* renamed from: a  reason: collision with root package name */
    private Application f2785a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f2786b;

    /* renamed from: c  reason: collision with root package name */
    private z f2787c;

    /* renamed from: d  reason: collision with root package name */
    private HttpParams f2788d;
    private HttpHeaders e;
    private int f;
    private CacheMode g;
    private long h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OkGo.java */
    /* renamed from: c.f.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0099b {

        /* renamed from: a  reason: collision with root package name */
        private static b f2789a = new b();

        private C0099b() {
        }
    }

    public static <T> DeleteRequest<T> a(String str) {
        return new DeleteRequest<>(str);
    }

    public static <T> GetRequest<T> b(String str) {
        return new GetRequest<>(str);
    }

    public static <T> HeadRequest<T> c(String str) {
        return new HeadRequest<>(str);
    }

    public static <T> OptionsRequest<T> d(String str) {
        return new OptionsRequest<>(str);
    }

    public static <T> PatchRequest<T> e(String str) {
        return new PatchRequest<>(str);
    }

    public static <T> PostRequest<T> f(String str) {
        return new PostRequest<>(str);
    }

    public static <T> PutRequest<T> g(String str) {
        return new PutRequest<>(str);
    }

    public static <T> TraceRequest<T> h(String str) {
        return new TraceRequest<>(str);
    }

    public static b k() {
        return C0099b.f2789a;
    }

    public z i() {
        c.f.a.i.b.a(this.f2787c, "please call OkGo.getInstance().setOkHttpClient() first in application!");
        return this.f2787c;
    }

    public int j() {
        return this.f;
    }

    private b() {
        this.f2786b = new Handler(Looper.getMainLooper());
        this.f = 3;
        this.h = -1L;
        this.g = CacheMode.NO_CACHE;
        z.b bVar = new z.b();
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("OkGo");
        httpLoggingInterceptor.a(HttpLoggingInterceptor.Level.BODY);
        httpLoggingInterceptor.a(Level.INFO);
        bVar.a(httpLoggingInterceptor);
        bVar.d(60000L, TimeUnit.MILLISECONDS);
        bVar.e(60000L, TimeUnit.MILLISECONDS);
        bVar.b(60000L, TimeUnit.MILLISECONDS);
        a.c a2 = c.f.a.h.a.a();
        bVar.a(a2.f2824a, a2.f2825b);
        bVar.a(c.f.a.h.a.f2823b);
        this.f2787c = bVar.a();
    }

    public b a(Application application) {
        this.f2785a = application;
        return this;
    }

    public CacheMode b() {
        return this.g;
    }

    public long c() {
        return this.h;
    }

    public HttpHeaders d() {
        return this.e;
    }

    public HttpParams e() {
        return this.f2788d;
    }

    public Context f() {
        c.f.a.i.b.a(this.f2785a, "please call OkGo.getInstance().init() first in application!");
        return this.f2785a;
    }

    public com.lzy.okgo.cookie.a g() {
        return (com.lzy.okgo.cookie.a) this.f2787c.j();
    }

    public Handler h() {
        return this.f2786b;
    }

    public static void b(z zVar) {
        if (zVar != null) {
            for (e eVar : zVar.k().e()) {
                eVar.cancel();
            }
            for (e eVar2 : zVar.k().g()) {
                eVar2.cancel();
            }
        }
    }

    public b a(z zVar) {
        c.f.a.i.b.a(zVar, "okHttpClient == null");
        this.f2787c = zVar;
        return this;
    }

    public b a(int i2) {
        if (i2 >= 0) {
            this.f = i2;
            return this;
        }
        throw new IllegalArgumentException("retryCount must > 0");
    }

    public b a(CacheMode cacheMode) {
        this.g = cacheMode;
        return this;
    }

    public b a(long j2) {
        if (j2 <= -1) {
            j2 = -1;
        }
        this.h = j2;
        return this;
    }

    public b a(HttpParams httpParams) {
        if (this.f2788d == null) {
            this.f2788d = new HttpParams();
        }
        this.f2788d.put(httpParams);
        return this;
    }

    public b a(HttpHeaders httpHeaders) {
        if (this.e == null) {
            this.e = new HttpHeaders();
        }
        this.e.put(httpHeaders);
        return this;
    }

    public void a(Object obj) {
        if (obj != null) {
            for (e eVar : i().k().e()) {
                if (obj.equals(eVar.x().g())) {
                    eVar.cancel();
                }
            }
            for (e eVar2 : i().k().g()) {
                if (obj.equals(eVar2.x().g())) {
                    eVar2.cancel();
                }
            }
        }
    }

    public static void a(z zVar, Object obj) {
        if (!(zVar == null || obj == null)) {
            for (e eVar : zVar.k().e()) {
                if (obj.equals(eVar.x().g())) {
                    eVar.cancel();
                }
            }
            for (e eVar2 : zVar.k().g()) {
                if (obj.equals(eVar2.x().g())) {
                    eVar2.cancel();
                }
            }
        }
    }

    public void a() {
        for (e eVar : i().k().e()) {
            eVar.cancel();
        }
        for (e eVar2 : i().k().g()) {
            eVar2.cancel();
        }
    }
}
