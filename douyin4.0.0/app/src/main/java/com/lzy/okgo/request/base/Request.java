package com.lzy.okgo.request.base;

import android.text.TextUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.cache.p282a.CachePolicy;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.p279a.AdapterParam;
import com.lzy.okgo.p279a.CacheCall;
import com.lzy.okgo.p279a.Call;
import com.lzy.okgo.p279a.CallAdapter;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.p281c.Converter;
import com.lzy.okgo.p286f.HttpUtils;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.lzy.okgo.request.base.Request;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import okhttp3.AbstractC7499e;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public abstract class Request<T, R extends Request> implements Serializable {
    private static final long serialVersionUID = -7174118653689916252L;
    protected String baseUrl;

    /* renamed from: c */
    protected transient OkHttpClient f28385c;
    protected String cacheKey;
    protected CacheMode cacheMode;
    protected long cacheTime;

    /* renamed from: d */
    protected transient Object f28386d;

    /* renamed from: e */
    protected transient C7478ab f28387e;

    /* renamed from: f */
    protected transient Call<T> f28388f;

    /* renamed from: g */
    protected transient Callback<T> f28389g;

    /* renamed from: h */
    protected transient Converter<T> f28390h;

    /* renamed from: i */
    protected transient CachePolicy<T> f28391i;

    /* renamed from: j */
    protected transient ProgressRequestBody.AbstractC5028b f28392j;
    protected int retryCount;
    protected String url;
    protected HttpParams params = new HttpParams();
    protected HttpHeaders headers = new HttpHeaders();

    public abstract C7478ab generateRequest(RequestBody acVar);

    protected abstract RequestBody generateRequestBody();

    public abstract HttpMethod getMethod();

    public Request(String str) {
        this.url = str;
        this.baseUrl = str;
        OkGo a = OkGo.m12789a();
        String acceptLanguage = HttpHeaders.getAcceptLanguage();
        if (!TextUtils.isEmpty(acceptLanguage)) {
            headers(HttpHeaders.HEAD_KEY_ACCEPT_LANGUAGE, acceptLanguage);
        }
        String userAgent = HttpHeaders.getUserAgent();
        if (!TextUtils.isEmpty(userAgent)) {
            headers(HttpHeaders.HEAD_KEY_USER_AGENT, userAgent);
        }
        if (a.m12763i() != null) {
            params(a.m12763i());
        }
        if (a.m12762j() != null) {
            headers(a.m12762j());
        }
        this.retryCount = a.m12769f();
        this.cacheMode = a.m12767g();
        this.cacheTime = a.m12765h();
    }

    public R tag(Object obj) {
        this.f28386d = obj;
        return this;
    }

    public R retryCount(int i) {
        if (i >= 0) {
            this.retryCount = i;
            return this;
        }
        throw new IllegalArgumentException("retryCount must > 0");
    }

    public R client(OkHttpClient zVar) {
        HttpUtils.m12621a(zVar, "OkHttpClient == null");
        this.f28385c = zVar;
        return this;
    }

    public R call(Call<T> cVar) {
        HttpUtils.m12621a(cVar, "call == null");
        this.f28388f = cVar;
        return this;
    }

    public R converter(Converter<T> bVar) {
        HttpUtils.m12621a(bVar, "converter == null");
        this.f28390h = bVar;
        return this;
    }

    public R cacheMode(CacheMode cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }

    public R cachePolicy(CachePolicy<T> bVar) {
        HttpUtils.m12621a(bVar, "cachePolicy == null");
        this.f28391i = bVar;
        return this;
    }

    public R cacheKey(String str) {
        HttpUtils.m12621a(str, "cacheKey == null");
        this.cacheKey = str;
        return this;
    }

    public R cacheTime(long j) {
        if (j <= -1) {
            j = -1;
        }
        this.cacheTime = j;
        return this;
    }

    public R headers(HttpHeaders httpHeaders) {
        this.headers.put(httpHeaders);
        return this;
    }

    public R headers(String str, String str2) {
        this.headers.put(str, str2);
        return this;
    }

    public R removeHeader(String str) {
        this.headers.remove(str);
        return this;
    }

    public R removeAllHeaders() {
        this.headers.clear();
        return this;
    }

    public R params(HttpParams httpParams) {
        this.params.put(httpParams);
        return this;
    }

    public R params(Map<String, String> map, boolean... zArr) {
        this.params.put(map, zArr);
        return this;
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

    public R params(String str, double d, boolean... zArr) {
        this.params.put(str, d, zArr);
        return this;
    }

    public R params(String str, long j, boolean... zArr) {
        this.params.put(str, j, zArr);
        return this;
    }

    public R params(String str, char c, boolean... zArr) {
        this.params.put(str, c, zArr);
        return this;
    }

    public R params(String str, boolean z, boolean... zArr) {
        this.params.put(str, z, zArr);
        return this;
    }

    public R addUrlParams(String str, List<String> list) {
        this.params.putUrlParams(str, list);
        return this;
    }

    public R removeParam(String str) {
        this.params.remove(str);
        return this;
    }

    public R removeAllParams() {
        this.params.clear();
        return this;
    }

    public R uploadInterceptor(ProgressRequestBody.AbstractC5028b bVar) {
        this.f28392j = bVar;
        return this;
    }

    public String getUrlParam(String str) {
        List<String> list = this.params.urlParamsMap.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public HttpParams.FileWrapper getFileParam(String str) {
        List<HttpParams.FileWrapper> list = this.params.fileParamsMap.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public HttpParams getParams() {
        return this.params;
    }

    public HttpHeaders getHeaders() {
        return this.headers;
    }

    public String getUrl() {
        return this.url;
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public Object getTag() {
        return this.f28386d;
    }

    public CacheMode getCacheMode() {
        return this.cacheMode;
    }

    public CachePolicy<T> getCachePolicy() {
        return this.f28391i;
    }

    public String getCacheKey() {
        return this.cacheKey;
    }

    public long getCacheTime() {
        return this.cacheTime;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public C7478ab getRequest() {
        return this.f28387e;
    }

    public void setCallback(Callback<T> cVar) {
        this.f28389g = cVar;
    }

    public Converter<T> getConverter() {
        if (this.f28390h == null) {
            this.f28390h = this.f28389g;
        }
        HttpUtils.m12621a(this.f28390h, "converter == null, do you forget to call Request#converter(Converter<T>) ?");
        return this.f28390h;
    }

    public AbstractC7499e getRawCall() {
        RequestBody generateRequestBody = generateRequestBody();
        if (generateRequestBody != null) {
            ProgressRequestBody bVar = new ProgressRequestBody(generateRequestBody, this.f28389g);
            bVar.m12501a(this.f28392j);
            this.f28387e = generateRequest(bVar);
        } else {
            this.f28387e = generateRequest(null);
        }
        if (this.f28385c == null) {
            this.f28385c = OkGo.m12789a().m12773d();
        }
        return this.f28385c.mo908a(this.f28387e);
    }

    public Call<T> adapt() {
        Call<T> cVar = this.f28388f;
        return cVar == null ? new CacheCall(this) : cVar;
    }

    public <E> E adapt(CallAdapter<T, E> dVar) {
        Call<T> cVar = this.f28388f;
        if (cVar == null) {
            cVar = new CacheCall<>(this);
        }
        return dVar.mo12791a(cVar, null);
    }

    public <E> E adapt(AdapterParam aVar, CallAdapter<T, E> dVar) {
        Call<T> cVar = this.f28388f;
        if (cVar == null) {
            cVar = new CacheCall<>(this);
        }
        return dVar.mo12791a(cVar, aVar);
    }

    public C7483ad execute() throws IOException {
        return getRawCall().mo1744b();
    }

    public void execute(Callback<T> cVar) {
        HttpUtils.m12621a(cVar, "callback == null");
        this.f28389g = cVar;
        adapt().mo12797a(cVar);
    }
}
