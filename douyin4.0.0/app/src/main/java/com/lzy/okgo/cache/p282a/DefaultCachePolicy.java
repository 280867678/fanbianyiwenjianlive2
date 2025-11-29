package com.lzy.okgo.cache.p282a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.exception.CacheException;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.AbstractC7499e;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.cache.a.c */
/* loaded from: classes2.dex */
public class DefaultCachePolicy<T> extends BaseCachePolicy<T> {
    public DefaultCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12734a(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultCachePolicy.this.f28276f.onSuccess(bVar);
                DefaultCachePolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: b */
    public void mo12733b(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                DefaultCachePolicy.this.f28276f.onError(bVar);
                DefaultCachePolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.BaseCachePolicy, com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public boolean mo12737a(AbstractC7499e eVar, C7483ad adVar) {
        if (adVar.m1851c() != 304) {
            return false;
        }
        if (this.f28277g == null) {
            final Response a = Response.m12518a(true, eVar, adVar, (Throwable) CacheException.NON_AND_304(this.f28271a.getCacheKey()));
            m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.3
                @Override // java.lang.Runnable
                public void run() {
                    DefaultCachePolicy.this.f28276f.onError(a);
                    DefaultCachePolicy.this.f28276f.onFinish();
                }
            });
        } else {
            final Response a2 = Response.m12519a(true, (Object) this.f28277g.getData(), eVar, adVar);
            m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.4
                @Override // java.lang.Runnable
                public void run() {
                    DefaultCachePolicy.this.f28276f.onCacheSuccess(a2);
                    DefaultCachePolicy.this.f28276f.onFinish();
                }
            });
        }
        return true;
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public Response<T> mo12736a(CacheEntity<T> cacheEntity) {
        try {
            mo12741b();
            Response<T> c = m12744c();
            if (!c.m12515d() || c.m12525a() != 304) {
                return c;
            }
            if (cacheEntity == null) {
                return Response.m12518a(true, this.f28275e, c.m12511h(), (Throwable) CacheException.NON_AND_304(this.f28271a.getCacheKey()));
            }
            return Response.m12519a(true, (Object) cacheEntity.getData(), this.f28275e, c.m12511h());
        } catch (Throwable th) {
            return Response.m12518a(false, this.f28275e, (C7483ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12735a(CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f28276f = cVar;
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.c.5
            @Override // java.lang.Runnable
            public void run() {
                DefaultCachePolicy.this.f28276f.onStart(DefaultCachePolicy.this.f28271a);
                try {
                    DefaultCachePolicy.this.mo12741b();
                    DefaultCachePolicy.this.m12743d();
                } catch (Throwable th) {
                    DefaultCachePolicy.this.f28276f.onError(Response.m12518a(false, DefaultCachePolicy.this.f28275e, (C7483ad) null, th));
                }
            }
        });
    }
}
