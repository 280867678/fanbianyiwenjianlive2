package com.lzy.okgo.cache.p258a;

import android.graphics.Bitmap;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.exception.HttpException;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.p260d.CacheManager;
import com.lzy.okgo.p262f.HeaderParser;
import com.lzy.okgo.p262f.HttpUtils;
import com.lzy.okgo.request.base.Request;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.AbstractC6431e;
import okhttp3.AbstractC6433f;
import okhttp3.C6415ad;
import okhttp3.C6512u;

/* renamed from: com.lzy.okgo.cache.a.a */
/* loaded from: classes2.dex */
public abstract class BaseCachePolicy<T> implements CachePolicy<T> {

    /* renamed from: a */
    protected Request<T, ? extends Request> f26087a;

    /* renamed from: b */
    protected volatile boolean f26088b;

    /* renamed from: c */
    protected volatile int f26089c = 0;

    /* renamed from: d */
    protected boolean f26090d;

    /* renamed from: e */
    protected AbstractC6431e f26091e;

    /* renamed from: f */
    protected Callback<T> f26092f;

    /* renamed from: g */
    protected CacheEntity<T> f26093g;

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public boolean mo10324a(AbstractC6431e eVar, C6415ad adVar) {
        return false;
    }

    public BaseCachePolicy(Request<T, ? extends Request> request) {
        this.f26087a = request;
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public CacheEntity<T> mo10329a() {
        if (this.f26087a.getCacheKey() == null) {
            Request<T, ? extends Request> request = this.f26087a;
            request.cacheKey(HttpUtils.m10205a(request.getBaseUrl(), this.f26087a.getParams().urlParamsMap));
        }
        if (this.f26087a.getCacheMode() == null) {
            this.f26087a.cacheMode(CacheMode.NO_CACHE);
        }
        CacheMode cacheMode = this.f26087a.getCacheMode();
        if (cacheMode != CacheMode.NO_CACHE) {
            this.f26093g = (CacheEntity<T>) CacheManager.m10265g().m10270a(this.f26087a.getCacheKey());
            HeaderParser.m10211a(this.f26087a, this.f26093g, cacheMode);
            CacheEntity<T> cacheEntity = this.f26093g;
            if (cacheEntity != null && cacheEntity.checkExpire(cacheMode, this.f26087a.getCacheTime(), System.currentTimeMillis())) {
                this.f26093g.setExpire(true);
            }
        }
        CacheEntity<T> cacheEntity2 = this.f26093g;
        if (cacheEntity2 == null || cacheEntity2.isExpire() || this.f26093g.getData() == null || this.f26093g.getResponseHeaders() == null) {
            this.f26093g = null;
        }
        return this.f26093g;
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: b */
    public synchronized AbstractC6431e mo10328b() throws Throwable {
        if (!this.f26090d) {
            this.f26090d = true;
            this.f26091e = this.f26087a.getRawCall();
            if (this.f26088b) {
                this.f26091e.mo1743c();
            }
        } else {
            throw HttpException.COMMON("Already executed!");
        }
        return this.f26091e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Response<T> m10331c() {
        try {
            C6415ad b = this.f26091e.mo1744b();
            int c = b.m1851c();
            if (c != 404 && c < 500) {
                T convertResponse = this.f26087a.getConverter().convertResponse(b);
                m10332a(b.m1847g(), (C6512u) convertResponse);
                return Response.m10107a(false, (Object) convertResponse, this.f26091e, b);
            }
            return Response.m10106a(false, this.f26091e, b, (Throwable) HttpException.NET_ERROR());
        } catch (Throwable th) {
            if ((th instanceof SocketTimeoutException) && this.f26089c < this.f26087a.getRetryCount()) {
                this.f26089c++;
                this.f26091e = this.f26087a.getRawCall();
                if (this.f26088b) {
                    this.f26091e.mo1743c();
                } else {
                    m10331c();
                }
            }
            return Response.m10106a(false, this.f26091e, (C6415ad) null, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m10330d() {
        this.f26091e.mo1745a(new AbstractC6433f() { // from class: com.lzy.okgo.cache.a.a.1
            @Override // okhttp3.AbstractC6433f
            /* renamed from: a */
            public void mo1215a(AbstractC6431e eVar, IOException iOException) {
                if ((iOException instanceof SocketTimeoutException) && BaseCachePolicy.this.f26089c < BaseCachePolicy.this.f26087a.getRetryCount()) {
                    BaseCachePolicy.this.f26089c++;
                    BaseCachePolicy aVar = BaseCachePolicy.this;
                    aVar.f26091e = aVar.f26087a.getRawCall();
                    if (BaseCachePolicy.this.f26088b) {
                        BaseCachePolicy.this.f26091e.mo1743c();
                    } else {
                        BaseCachePolicy.this.f26091e.mo1745a(this);
                    }
                } else if (!eVar.mo1741e()) {
                    BaseCachePolicy.this.mo10320b(Response.m10106a(false, eVar, (C6415ad) null, (Throwable) iOException));
                }
            }

            @Override // okhttp3.AbstractC6433f
            /* renamed from: a */
            public void mo1214a(AbstractC6431e eVar, C6415ad adVar) throws IOException {
                int c = adVar.m1851c();
                if (c == 404 || c >= 500) {
                    BaseCachePolicy.this.mo10320b(Response.m10106a(false, eVar, adVar, (Throwable) HttpException.NET_ERROR()));
                } else if (!BaseCachePolicy.this.mo10324a(eVar, adVar)) {
                    try {
                        T convertResponse = BaseCachePolicy.this.f26087a.getConverter().convertResponse(adVar);
                        BaseCachePolicy.this.m10332a(adVar.m1847g(), (C6512u) convertResponse);
                        BaseCachePolicy.this.mo10321a(Response.m10107a(false, (Object) convertResponse, eVar, adVar));
                    } catch (Throwable th) {
                        BaseCachePolicy.this.mo10320b(Response.m10106a(false, eVar, adVar, th));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10332a(C6512u uVar, T t) {
        if (this.f26087a.getCacheMode() != CacheMode.NO_CACHE && !(t instanceof Bitmap)) {
            CacheEntity<T> a = HeaderParser.m10210a(uVar, t, this.f26087a.getCacheMode(), this.f26087a.getCacheKey());
            if (a == null) {
                CacheManager.m10265g().m10266b(this.f26087a.getCacheKey());
            } else {
                CacheManager.m10265g().m10269a(this.f26087a.getCacheKey(), a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m10333a(Runnable runnable) {
        OkGo.m10376a().m10362c().post(runnable);
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: e */
    public boolean mo10327e() {
        return this.f26090d;
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: f */
    public void mo10326f() {
        this.f26088b = true;
        AbstractC6431e eVar = this.f26091e;
        if (eVar != null) {
            eVar.mo1743c();
        }
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: g */
    public boolean mo10325g() {
        boolean z = true;
        if (this.f26088b) {
            return true;
        }
        synchronized (this) {
            if (this.f26091e == null || !this.f26091e.mo1741e()) {
                z = false;
            }
        }
        return z;
    }
}
