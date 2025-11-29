package com.lzy.okgo.cache.p258a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.exception.CacheException;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.AbstractC6431e;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.cache.a.c */
/* loaded from: classes2.dex */
public class DefaultCachePolicy<T> extends BaseCachePolicy<T> {
    public DefaultCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10321a(final Response<T> bVar) {
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultCachePolicy.this.f26092f.onSuccess(bVar);
                DefaultCachePolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: b */
    public void mo10320b(final Response<T> bVar) {
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                DefaultCachePolicy.this.f26092f.onError(bVar);
                DefaultCachePolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.BaseCachePolicy, com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public boolean mo10324a(AbstractC6431e eVar, C6415ad adVar) {
        if (adVar.m1851c() != 304) {
            return false;
        }
        if (this.f26093g == null) {
            final Response a = Response.m10106a(true, eVar, adVar, (Throwable) CacheException.NON_AND_304(this.f26087a.getCacheKey()));
            m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.3
                @Override // java.lang.Runnable
                public void run() {
                    DefaultCachePolicy.this.f26092f.onError(a);
                    DefaultCachePolicy.this.f26092f.onFinish();
                }
            });
        } else {
            final Response a2 = Response.m10107a(true, (Object) this.f26093g.getData(), eVar, adVar);
            m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.4
                @Override // java.lang.Runnable
                public void run() {
                    DefaultCachePolicy.this.f26092f.onCacheSuccess(a2);
                    DefaultCachePolicy.this.f26092f.onFinish();
                }
            });
        }
        return true;
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public Response<T> mo10323a(CacheEntity<T> cacheEntity) {
        try {
            mo10328b();
            Response<T> c = m10331c();
            if (!c.m10103d() || c.m10113a() != 304) {
                return c;
            }
            if (cacheEntity == null) {
                return Response.m10106a(true, this.f26091e, c.m10099h(), (Throwable) CacheException.NON_AND_304(this.f26087a.getCacheKey()));
            }
            return Response.m10107a(true, (Object) cacheEntity.getData(), this.f26091e, c.m10099h());
        } catch (Throwable th) {
            return Response.m10106a(false, this.f26091e, (C6415ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10322a(CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f26092f = cVar;
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.5
            @Override // java.lang.Runnable
            public void run() {
                DefaultCachePolicy.this.f26092f.onStart(DefaultCachePolicy.this.f26087a);
                try {
                    DefaultCachePolicy.this.mo10328b();
                    DefaultCachePolicy.this.m10330d();
                } catch (Throwable th) {
                    DefaultCachePolicy.this.f26092f.onError(Response.m10106a(false, DefaultCachePolicy.this.f26091e, (C6415ad) null, th));
                }
            }
        });
    }
}
