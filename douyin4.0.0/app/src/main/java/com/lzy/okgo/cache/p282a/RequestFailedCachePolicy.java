package com.lzy.okgo.cache.p282a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.cache.a.g */
/* loaded from: classes2.dex */
public class RequestFailedCachePolicy<T> extends BaseCachePolicy<T> {
    public RequestFailedCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12734a(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.1
            @Override // java.lang.Runnable
            public void run() {
                RequestFailedCachePolicy.this.f28276f.onSuccess(bVar);
                RequestFailedCachePolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: b */
    public void mo12733b(final Response<T> bVar) {
        if (this.f28277g != null) {
            final Response a = Response.m12519a(true, (Object) this.f28277g.getData(), bVar.m12512g(), bVar.m12511h());
            m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.2
                @Override // java.lang.Runnable
                public void run() {
                    RequestFailedCachePolicy.this.f28276f.onCacheSuccess(a);
                    RequestFailedCachePolicy.this.f28276f.onFinish();
                }
            });
            return;
        }
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.3
            @Override // java.lang.Runnable
            public void run() {
                RequestFailedCachePolicy.this.f28276f.onError(bVar);
                RequestFailedCachePolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public Response<T> mo12736a(CacheEntity<T> cacheEntity) {
        try {
            mo12741b();
            Response<T> c = m12744c();
            return (c.m12515d() || cacheEntity == null) ? c : Response.m12519a(true, (Object) cacheEntity.getData(), this.f28275e, c.m12511h());
        } catch (Throwable th) {
            return Response.m12518a(false, this.f28275e, (C7483ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12735a(CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f28276f = cVar;
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.4
            @Override // java.lang.Runnable
            public void run() {
                RequestFailedCachePolicy.this.f28276f.onStart(RequestFailedCachePolicy.this.f28271a);
                try {
                    RequestFailedCachePolicy.this.mo12741b();
                    RequestFailedCachePolicy.this.m12743d();
                } catch (Throwable th) {
                    RequestFailedCachePolicy.this.f28276f.onError(Response.m12518a(false, RequestFailedCachePolicy.this.f28275e, (C7483ad) null, th));
                }
            }
        });
    }
}
