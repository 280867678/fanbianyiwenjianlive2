package com.lzy.okgo.cache.p282a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.cache.a.f */
/* loaded from: classes2.dex */
public class NoneCacheRequestPolicy<T> extends BaseCachePolicy<T> {
    public NoneCacheRequestPolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12734a(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.f.1
            @Override // java.lang.Runnable
            public void run() {
                NoneCacheRequestPolicy.this.f28276f.onSuccess(bVar);
                NoneCacheRequestPolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: b */
    public void mo12733b(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.f.2
            @Override // java.lang.Runnable
            public void run() {
                NoneCacheRequestPolicy.this.f28276f.onError(bVar);
                NoneCacheRequestPolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public Response<T> mo12736a(CacheEntity<T> cacheEntity) {
        Response<T> bVar = null;
        try {
            mo12741b();
            if (cacheEntity != null) {
                bVar = Response.m12519a(true, (Object) cacheEntity.getData(), this.f28275e, (C7483ad) null);
            }
            return bVar == null ? m12744c() : bVar;
        } catch (Throwable th) {
            return Response.m12518a(false, this.f28275e, (C7483ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12735a(final CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f28276f = cVar;
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.f.3
            @Override // java.lang.Runnable
            public void run() {
                NoneCacheRequestPolicy.this.f28276f.onStart(NoneCacheRequestPolicy.this.f28271a);
                try {
                    NoneCacheRequestPolicy.this.mo12741b();
                    CacheEntity cacheEntity2 = cacheEntity;
                    if (cacheEntity2 != null) {
                        NoneCacheRequestPolicy.this.f28276f.onCacheSuccess(Response.m12519a(true, cacheEntity2.getData(), NoneCacheRequestPolicy.this.f28275e, (C7483ad) null));
                        NoneCacheRequestPolicy.this.f28276f.onFinish();
                        return;
                    }
                    NoneCacheRequestPolicy.this.m12743d();
                } catch (Throwable th) {
                    NoneCacheRequestPolicy.this.f28276f.onError(Response.m12518a(false, NoneCacheRequestPolicy.this.f28275e, (C7483ad) null, th));
                }
            }
        });
    }
}
