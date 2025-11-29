package com.lzy.okgo.cache.p282a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.cache.a.d */
/* loaded from: classes2.dex */
public class FirstCacheRequestPolicy<T> extends BaseCachePolicy<T> {
    public FirstCacheRequestPolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12734a(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                FirstCacheRequestPolicy.this.f28276f.onSuccess(bVar);
                FirstCacheRequestPolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: b */
    public void mo12733b(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.d.2
            @Override // java.lang.Runnable
            public void run() {
                FirstCacheRequestPolicy.this.f28276f.onError(bVar);
                FirstCacheRequestPolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public Response<T> mo12736a(CacheEntity<T> cacheEntity) {
        try {
            mo12741b();
            if (cacheEntity != null) {
                Response.m12519a(true, (Object) cacheEntity.getData(), this.f28275e, (C7483ad) null);
            }
            Response<T> c = m12744c();
            return (c.m12515d() || cacheEntity == null) ? c : Response.m12519a(true, (Object) cacheEntity.getData(), this.f28275e, c.m12511h());
        } catch (Throwable th) {
            return Response.m12518a(false, this.f28275e, (C7483ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12735a(final CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f28276f = cVar;
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.d.3
            @Override // java.lang.Runnable
            public void run() {
                FirstCacheRequestPolicy.this.f28276f.onStart(FirstCacheRequestPolicy.this.f28271a);
                try {
                    FirstCacheRequestPolicy.this.mo12741b();
                    CacheEntity cacheEntity2 = cacheEntity;
                    if (cacheEntity2 != null) {
                        FirstCacheRequestPolicy.this.f28276f.onCacheSuccess(Response.m12519a(true, cacheEntity2.getData(), FirstCacheRequestPolicy.this.f28275e, (C7483ad) null));
                    }
                    FirstCacheRequestPolicy.this.m12743d();
                } catch (Throwable th) {
                    FirstCacheRequestPolicy.this.f28276f.onError(Response.m12518a(false, FirstCacheRequestPolicy.this.f28275e, (C7483ad) null, th));
                }
            }
        });
    }
}
