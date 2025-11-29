package com.lzy.okgo.cache.p282a;

import android.graphics.Bitmap;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.exception.HttpException;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.p284d.CacheManager;
import com.lzy.okgo.p286f.HeaderParser;
import com.lzy.okgo.p286f.HttpUtils;
import com.lzy.okgo.request.base.Request;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.AbstractC7499e;
import okhttp3.AbstractC7501f;
import okhttp3.C7483ad;
import okhttp3.C7580u;

/* renamed from: com.lzy.okgo.cache.a.a */
/* loaded from: classes2.dex */
public abstract class BaseCachePolicy<T> implements CachePolicy<T> {

    /* renamed from: a */
    protected Request<T, ? extends Request> f28271a;

    /* renamed from: b */
    protected volatile boolean f28272b;

    /* renamed from: c */
    protected volatile int f28273c = 0;

    /* renamed from: d */
    protected boolean f28274d;

    /* renamed from: e */
    protected AbstractC7499e f28275e;

    /* renamed from: f */
    protected Callback<T> f28276f;

    /* renamed from: g */
    protected CacheEntity<T> f28277g;

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public boolean mo12737a(AbstractC7499e eVar, C7483ad adVar) {
        return false;
    }

    public BaseCachePolicy(Request<T, ? extends Request> request) {
        this.f28271a = request;
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public CacheEntity<T> mo12742a() {
        if (this.f28271a.getCacheKey() == null) {
            Request<T, ? extends Request> request = this.f28271a;
            request.cacheKey(HttpUtils.m12618a(request.getBaseUrl(), this.f28271a.getParams().urlParamsMap));
        }
        if (this.f28271a.getCacheMode() == null) {
            this.f28271a.cacheMode(CacheMode.NO_CACHE);
        }
        CacheMode cacheMode = this.f28271a.getCacheMode();
        if (cacheMode != CacheMode.NO_CACHE) {
            this.f28277g = (CacheEntity<T>) CacheManager.m12678g().m12683a(this.f28271a.getCacheKey());
            HeaderParser.m12624a(this.f28271a, this.f28277g, cacheMode);
            CacheEntity<T> cacheEntity = this.f28277g;
            if (cacheEntity != null && cacheEntity.checkExpire(cacheMode, this.f28271a.getCacheTime(), System.currentTimeMillis())) {
                this.f28277g.setExpire(true);
            }
        }
        CacheEntity<T> cacheEntity2 = this.f28277g;
        if (cacheEntity2 == null || cacheEntity2.isExpire() || this.f28277g.getData() == null || this.f28277g.getResponseHeaders() == null) {
            this.f28277g = null;
        }
        return this.f28277g;
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: b */
    public synchronized AbstractC7499e mo12741b() throws Throwable {
        if (!this.f28274d) {
            this.f28274d = true;
            this.f28275e = this.f28271a.getRawCall();
            if (this.f28272b) {
                this.f28275e.mo1743c();
            }
        } else {
            throw HttpException.COMMON("Already executed!");
        }
        return this.f28275e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Response<T> m12744c() {
        try {
            C7483ad b = this.f28275e.mo1744b();
            int c = b.m1851c();
            if (c != 404 && c < 500) {
                T convertResponse = this.f28271a.getConverter().convertResponse(b);
                m12745a(b.m1847g(), (C7580u) convertResponse);
                return Response.m12519a(false, (Object) convertResponse, this.f28275e, b);
            }
            return Response.m12518a(false, this.f28275e, b, (Throwable) HttpException.NET_ERROR());
        } catch (Throwable th) {
            if ((th instanceof SocketTimeoutException) && this.f28273c < this.f28271a.getRetryCount()) {
                this.f28273c++;
                this.f28275e = this.f28271a.getRawCall();
                if (this.f28272b) {
                    this.f28275e.mo1743c();
                } else {
                    m12744c();
                }
            }
            return Response.m12518a(false, this.f28275e, (C7483ad) null, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m12743d() {
        this.f28275e.mo1745a(new AbstractC7501f() { // from class: com.lzy.okgo.cache.a.a.1
            @Override // okhttp3.AbstractC7501f
            /* renamed from: a */
            public void mo1215a(AbstractC7499e eVar, IOException iOException) {
                if ((iOException instanceof SocketTimeoutException) && BaseCachePolicy.this.f28273c < BaseCachePolicy.this.f28271a.getRetryCount()) {
                    BaseCachePolicy.this.f28273c++;
                    BaseCachePolicy aVar = BaseCachePolicy.this;
                    aVar.f28275e = aVar.f28271a.getRawCall();
                    if (BaseCachePolicy.this.f28272b) {
                        BaseCachePolicy.this.f28275e.mo1743c();
                    } else {
                        BaseCachePolicy.this.f28275e.mo1745a(this);
                    }
                } else if (!eVar.mo1741e()) {
                    BaseCachePolicy.this.mo12733b(Response.m12518a(false, eVar, (C7483ad) null, (Throwable) iOException));
                }
            }

            @Override // okhttp3.AbstractC7501f
            /* renamed from: a */
            public void mo1214a(AbstractC7499e eVar, C7483ad adVar) throws IOException {
                int c = adVar.m1851c();
                if (c == 404 || c >= 500) {
                    BaseCachePolicy.this.mo12733b(Response.m12518a(false, eVar, adVar, (Throwable) HttpException.NET_ERROR()));
                } else if (!BaseCachePolicy.this.mo12737a(eVar, adVar)) {
                    try {
                        T convertResponse = BaseCachePolicy.this.f28271a.getConverter().convertResponse(adVar);
                        BaseCachePolicy.this.m12745a(adVar.m1847g(), (C7580u) convertResponse);
                        BaseCachePolicy.this.mo12734a(Response.m12519a(false, (Object) convertResponse, eVar, adVar));
                    } catch (Throwable th) {
                        BaseCachePolicy.this.mo12733b(Response.m12518a(false, eVar, adVar, th));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12745a(C7580u uVar, T t) {
        if (this.f28271a.getCacheMode() != CacheMode.NO_CACHE && !(t instanceof Bitmap)) {
            CacheEntity<T> a = HeaderParser.m12623a(uVar, t, this.f28271a.getCacheMode(), this.f28271a.getCacheKey());
            if (a == null) {
                CacheManager.m12678g().m12679b(this.f28271a.getCacheKey());
            } else {
                CacheManager.m12678g().m12682a(this.f28271a.getCacheKey(), a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m12746a(Runnable runnable) {
        OkGo.m12789a().m12775c().post(runnable);
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: e */
    public boolean mo12740e() {
        return this.f28274d;
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: f */
    public void mo12739f() {
        this.f28272b = true;
        AbstractC7499e eVar = this.f28275e;
        if (eVar != null) {
            eVar.mo1743c();
        }
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: g */
    public boolean mo12738g() {
        boolean z = true;
        if (this.f28272b) {
            return true;
        }
        synchronized (this) {
            if (this.f28275e == null || !this.f28275e.mo1741e()) {
                z = false;
            }
        }
        return z;
    }
}
