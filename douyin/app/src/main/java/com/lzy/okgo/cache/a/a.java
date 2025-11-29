package com.lzy.okgo.cache.a;

import android.graphics.Bitmap;
import c.f.a.e.c;
import c.f.a.i.b;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.exception.HttpException;
import com.lzy.okgo.request.base.Request;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.f;
import okhttp3.u;

/* compiled from: BaseCachePolicy.java */
/* loaded from: classes2.dex */
public abstract class a<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    protected Request<T, ? extends Request> f8123a;

    /* renamed from: b  reason: collision with root package name */
    protected volatile boolean f8124b;

    /* renamed from: c  reason: collision with root package name */
    protected volatile int f8125c = 0;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f8126d;
    protected e e;
    protected c<T> f;
    protected CacheEntity<T> g;

    public a(Request<T, ? extends Request> request) {
        this.f8123a = request;
    }

    @Override // com.lzy.okgo.cache.a.b
    public boolean a(e eVar, d0 d0Var) {
        return false;
    }

    @Override // com.lzy.okgo.cache.a.b
    public CacheEntity<T> b() {
        if (this.f8123a.getCacheKey() == null) {
            Request<T, ? extends Request> request = this.f8123a;
            request.cacheKey(b.a(request.getBaseUrl(), this.f8123a.getParams().urlParamsMap));
        }
        if (this.f8123a.getCacheMode() == null) {
            this.f8123a.cacheMode(CacheMode.NO_CACHE);
        }
        CacheMode cacheMode = this.f8123a.getCacheMode();
        if (cacheMode != CacheMode.NO_CACHE) {
            this.g = (CacheEntity<T>) c.f.a.g.b.i().a(this.f8123a.getCacheKey());
            c.f.a.i.a.a(this.f8123a, this.g, cacheMode);
            CacheEntity<T> cacheEntity = this.g;
            if (cacheEntity != null && cacheEntity.checkExpire(cacheMode, this.f8123a.getCacheTime(), System.currentTimeMillis())) {
                this.g.setExpire(true);
            }
        }
        CacheEntity<T> cacheEntity2 = this.g;
        if (cacheEntity2 == null || cacheEntity2.isExpire() || this.g.getData() == null || this.g.getResponseHeaders() == null) {
            this.g = null;
        }
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        this.e.a(new C0276a());
    }

    @Override // com.lzy.okgo.cache.a.b
    public void cancel() {
        this.f8124b = true;
        e eVar = this.e;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.lzy.okgo.model.b<T> d() {
        try {
            d0 b2 = this.e.b();
            int U = b2.U();
            if (U != 404 && U < 500) {
                T convertResponse = this.f8123a.getConverter().convertResponse(b2);
                a(b2.W(), (u) convertResponse);
                return com.lzy.okgo.model.b.a(false, (Object) convertResponse, this.e, b2);
            }
            return com.lzy.okgo.model.b.a(false, this.e, b2, (Throwable) HttpException.NET_ERROR());
        } catch (Throwable th) {
            if ((th instanceof SocketTimeoutException) && this.f8125c < this.f8123a.getRetryCount()) {
                this.f8125c++;
                this.e = this.f8123a.getRawCall();
                if (this.f8124b) {
                    this.e.cancel();
                } else {
                    d();
                }
            }
            return com.lzy.okgo.model.b.a(false, this.e, (d0) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.a.b
    public boolean v() {
        return this.f8126d;
    }

    @Override // com.lzy.okgo.cache.a.b
    public boolean w() {
        boolean z = true;
        if (this.f8124b) {
            return true;
        }
        synchronized (this) {
            if (this.e == null || !this.e.w()) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.lzy.okgo.cache.a.b
    public synchronized e a() throws Throwable {
        if (!this.f8126d) {
            this.f8126d = true;
            this.e = this.f8123a.getRawCall();
            if (this.f8124b) {
                this.e.cancel();
            }
        } else {
            throw HttpException.COMMON("Already executed!");
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(u uVar, T t) {
        if (this.f8123a.getCacheMode() != CacheMode.NO_CACHE && !(t instanceof Bitmap)) {
            CacheEntity<T> a2 = c.f.a.i.a.a(uVar, t, this.f8123a.getCacheMode(), this.f8123a.getCacheKey());
            if (a2 == null) {
                c.f.a.g.b.i().b(this.f8123a.getCacheKey());
            } else {
                c.f.a.g.b.i().a(this.f8123a.getCacheKey(), a2);
            }
        }
    }

    /* compiled from: BaseCachePolicy.java */
    /* renamed from: com.lzy.okgo.cache.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0276a implements f {
        C0276a() {
        }

        @Override // okhttp3.f
        public void a(e eVar, IOException iOException) {
            if ((iOException instanceof SocketTimeoutException) && a.this.f8125c < a.this.f8123a.getRetryCount()) {
                a.this.f8125c++;
                a aVar = a.this;
                aVar.e = aVar.f8123a.getRawCall();
                if (a.this.f8124b) {
                    a.this.e.cancel();
                } else {
                    a.this.e.a(this);
                }
            } else if (!eVar.w()) {
                a.this.onError(com.lzy.okgo.model.b.a(false, eVar, (d0) null, (Throwable) iOException));
            }
        }

        @Override // okhttp3.f
        public void a(e eVar, d0 d0Var) throws IOException {
            int U = d0Var.U();
            if (U == 404 || U >= 500) {
                a.this.onError(com.lzy.okgo.model.b.a(false, eVar, d0Var, (Throwable) HttpException.NET_ERROR()));
            } else if (!a.this.a(eVar, d0Var)) {
                try {
                    T convertResponse = a.this.f8123a.getConverter().convertResponse(d0Var);
                    a.this.a(d0Var.W(), (u) convertResponse);
                    a.this.onSuccess(com.lzy.okgo.model.b.a(false, (Object) convertResponse, eVar, d0Var));
                } catch (Throwable th) {
                    a.this.onError(com.lzy.okgo.model.b.a(false, eVar, d0Var, th));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Runnable runnable) {
        c.f.a.b.k().h().post(runnable);
    }
}
