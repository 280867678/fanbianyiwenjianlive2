package com.lzy.okgo.cache.p258a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.cache.a.d */
/* loaded from: classes2.dex */
public class FirstCacheRequestPolicy<T> extends BaseCachePolicy<T> {
    public FirstCacheRequestPolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10321a(final Response<T> bVar) {
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                FirstCacheRequestPolicy.this.f26092f.onSuccess(bVar);
                FirstCacheRequestPolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: b */
    public void mo10320b(final Response<T> bVar) {
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.d.2
            @Override // java.lang.Runnable
            public void run() {
                FirstCacheRequestPolicy.this.f26092f.onError(bVar);
                FirstCacheRequestPolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public Response<T> mo10323a(CacheEntity<T> cacheEntity) {
        try {
            mo10328b();
            if (cacheEntity != null) {
                Response.m10107a(true, (Object) cacheEntity.getData(), this.f26091e, (C6415ad) null);
            }
            Response<T> c = m10331c();
            return (c.m10103d() || cacheEntity == null) ? c : Response.m10107a(true, (Object) cacheEntity.getData(), this.f26091e, c.m10099h());
        } catch (Throwable th) {
            return Response.m10106a(false, this.f26091e, (C6415ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10322a(final CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f26092f = cVar;
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.d.3
            @Override // java.lang.Runnable
            public void run() {
                FirstCacheRequestPolicy.this.f26092f.onStart(FirstCacheRequestPolicy.this.f26087a);
                try {
                    FirstCacheRequestPolicy.this.mo10328b();
                    CacheEntity cacheEntity2 = cacheEntity;
                    if (cacheEntity2 != null) {
                        FirstCacheRequestPolicy.this.f26092f.onCacheSuccess(Response.m10107a(true, cacheEntity2.getData(), FirstCacheRequestPolicy.this.f26091e, (C6415ad) null));
                    }
                    FirstCacheRequestPolicy.this.m10330d();
                } catch (Throwable th) {
                    FirstCacheRequestPolicy.this.f26092f.onError(Response.m10106a(false, FirstCacheRequestPolicy.this.f26091e, (C6415ad) null, th));
                }
            }
        });
    }
}
