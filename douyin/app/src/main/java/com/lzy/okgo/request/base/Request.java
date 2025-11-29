package com.lzy.okgo.request.base;

import android.text.TextUtils;
import c.f.a.d.a;
import c.f.a.d.c;
import c.f.a.d.d;
import c.f.a.f.b;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.base.Request;
import com.lzy.okgo.request.base.b;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.z;

/* loaded from: classes2.dex */
public abstract class Request<T, R extends Request> implements Serializable {
    private static final long serialVersionUID = -7174118653689916252L;
    protected String baseUrl;
    protected String cacheKey;
    protected CacheMode cacheMode;
    protected long cacheTime;
    protected transient z o0;
    protected transient Object p0;
    protected transient b0 q0;
    protected transient c<T> r0;
    protected int retryCount;
    protected transient c.f.a.e.c<T> s0;
    protected transient b<T> t0;
    protected transient com.lzy.okgo.cache.a.b<T> u0;
    protected String url;
    protected transient b.c v0;
    protected HttpParams params = new HttpParams();
    protected HttpHeaders headers = new HttpHeaders();

    public Request(String str) {
        this.url = str;
        this.baseUrl = str;
        c.f.a.b k = c.f.a.b.k();
        String acceptLanguage = HttpHeaders.getAcceptLanguage();
        if (!TextUtils.isEmpty(acceptLanguage)) {
            headers(HttpHeaders.HEAD_KEY_ACCEPT_LANGUAGE, acceptLanguage);
        }
        String userAgent = HttpHeaders.getUserAgent();
        if (!TextUtils.isEmpty(userAgent)) {
            headers(HttpHeaders.HEAD_KEY_USER_AGENT, userAgent);
        }
        if (k.e() != null) {
            params(k.e());
        }
        if (k.d() != null) {
            headers(k.d());
        }
        this.retryCount = k.j();
        this.cacheMode = k.b();
        this.cacheTime = k.c();
    }

    public c<T> adapt() {
        c<T> cVar = this.r0;
        return cVar == null ? new c.f.a.d.b(this) : cVar;
    }

    public R addUrlParams(String str, List<String> list) {
        this.params.putUrlParams(str, list);
        return this;
    }

    public R cacheKey(String str) {
        c.f.a.i.b.a(str, "cacheKey == null");
        this.cacheKey = str;
        return this;
    }

    public R cacheMode(CacheMode cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }

    public R cachePolicy(com.lzy.okgo.cache.a.b<T> bVar) {
        c.f.a.i.b.a(bVar, "cachePolicy == null");
        this.u0 = bVar;
        return this;
    }

    public R cacheTime(long j) {
        if (j <= -1) {
            j = -1;
        }
        this.cacheTime = j;
        return this;
    }

    public R call(c<T> cVar) {
        c.f.a.i.b.a(cVar, "call == null");
        this.r0 = cVar;
        return this;
    }

    public R client(z zVar) {
        c.f.a.i.b.a(zVar, "OkHttpClient == null");
        this.o0 = zVar;
        return this;
    }

    public R converter(c.f.a.f.b<T> bVar) {
        c.f.a.i.b.a(bVar, "converter == null");
        this.t0 = bVar;
        return this;
    }

    public d0 execute() throws IOException {
        return getRawCall().b();
    }

    public abstract b0 generateRequest(c0 c0Var);

    protected abstract c0 generateRequestBody();

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public String getCacheKey() {
        return this.cacheKey;
    }

    public CacheMode getCacheMode() {
        return this.cacheMode;
    }

    public com.lzy.okgo.cache.a.b<T> getCachePolicy() {
        return this.u0;
    }

    public long getCacheTime() {
        return this.cacheTime;
    }

    public c.f.a.f.b<T> getConverter() {
        if (this.t0 == null) {
            this.t0 = this.s0;
        }
        c.f.a.i.b.a(this.t0, "converter == null, do you forget to call Request#converter(Converter<T>) ?");
        return this.t0;
    }

    public HttpParams.FileWrapper getFileParam(String str) {
        List<HttpParams.FileWrapper> list = this.params.fileParamsMap.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public HttpHeaders getHeaders() {
        return this.headers;
    }

    public abstract HttpMethod getMethod();

    public HttpParams getParams() {
        return this.params;
    }

    public e getRawCall() {
        c0 generateRequestBody = generateRequestBody();
        if (generateRequestBody != null) {
            b bVar = new b(generateRequestBody, this.s0);
            bVar.a(this.v0);
            this.q0 = generateRequest(bVar);
        } else {
            this.q0 = generateRequest(null);
        }
        if (this.o0 == null) {
            this.o0 = c.f.a.b.k().i();
        }
        return this.o0.a(this.q0);
    }

    public b0 getRequest() {
        return this.q0;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public Object getTag() {
        return this.p0;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlParam(String str) {
        List<String> list = this.params.urlParamsMap.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public R headers(HttpHeaders httpHeaders) {
        this.headers.put(httpHeaders);
        return this;
    }

    public R params(HttpParams httpParams) {
        this.params.put(httpParams);
        return this;
    }

    public R removeAllHeaders() {
        this.headers.clear();
        return this;
    }

    public R removeAllParams() {
        this.params.clear();
        return this;
    }

    public R removeHeader(String str) {
        this.headers.remove(str);
        return this;
    }

    public R removeParam(String str) {
        this.params.remove(str);
        return this;
    }

    public R retryCount(int i) {
        if (i >= 0) {
            this.retryCount = i;
            return this;
        }
        throw new IllegalArgumentException("retryCount must > 0");
    }

    public void setCallback(c.f.a.e.c<T> cVar) {
        this.s0 = cVar;
    }

    public R tag(Object obj) {
        this.p0 = obj;
        return this;
    }

    public R uploadInterceptor(b.c cVar) {
        this.v0 = cVar;
        return this;
    }

    public void execute(c.f.a.e.c<T> cVar) {
        c.f.a.i.b.a(cVar, "callback == null");
        this.s0 = cVar;
        adapt().a(cVar);
    }

    public R headers(String str, String str2) {
        this.headers.put(str, str2);
        return this;
    }

    public R params(Map<String, String> map, boolean... zArr) {
        this.params.put(map, zArr);
        return this;
    }

    public <E> E adapt(d<T, E> dVar) {
        c<T> cVar = this.r0;
        if (cVar == null) {
            cVar = new c.f.a.d.b<>(this);
        }
        return dVar.a(cVar, null);
    }

    public R params(String str, String str2, boolean... zArr) {
        this.params.put(str, str2, zArr);
        return this;
    }

    public R params(String str, int i, boolean... zArr) {
        this.params.put(str, i, zArr);
        return this;
    }

    public R params(String str, float f, boolean... zArr) {
        this.params.put(str, f, zArr);
        return this;
    }

    public <E> E adapt(a aVar, d<T, E> dVar) {
        c<T> cVar = this.r0;
        if (cVar == null) {
            cVar = new c.f.a.d.b<>(this);
        }
        return dVar.a(cVar, aVar);
    }

    public R params(String str, double d2, boolean... zArr) {
        this.params.put(str, d2, zArr);
        return this;
    }

    public R params(String str, long j, boolean... zArr) {
        this.params.put(str, j, zArr);
        return this;
    }

    public R params(String str, char c2, boolean... zArr) {
        this.params.put(str, c2, zArr);
        return this;
    }

    public R params(String str, boolean z, boolean... zArr) {
        this.params.put(str, z, zArr);
        return this;
    }
}
