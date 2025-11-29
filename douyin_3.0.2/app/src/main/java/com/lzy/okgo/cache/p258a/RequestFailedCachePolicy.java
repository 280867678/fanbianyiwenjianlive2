package com.lzy.okgo.cache.p258a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.cache.a.g */
/* loaded from: classes2.dex */
public class RequestFailedCachePolicy<T> extends BaseCachePolicy<T> {
    public RequestFailedCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10321a(final Response<T> bVar) {
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.1
            @Override // java.lang.Runnable
            public void run() {
                RequestFailedCachePolicy.this.f26092f.onSuccess(bVar);
                RequestFailedCachePolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: b */
    public void mo10320b(final Response<T> bVar) {
        if (this.f26093g != null) {
            final Response a = Response.m10107a(true, (Object) this.f26093g.getData(), bVar.m10100g(), bVar.m10099h());
            m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.2
                @Override // java.lang.Runnable
                public void run() {
                    RequestFailedCachePolicy.this.f26092f.onCacheSuccess(a);
                    RequestFailedCachePolicy.this.f26092f.onFinish();
                }
            });
            return;
        }
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.3
            @Override // java.lang.Runnable
            public void run() {
                RequestFailedCachePolicy.this.f26092f.onError(bVar);
                RequestFailedCachePolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public Response<T> mo10323a(CacheEntity<T> cacheEntity) {
        try {
            mo10328b();
            Response<T> c = m10331c();
            return (c.m10103d() || cacheEntity == null) ? c : Response.m10107a(true, (Object) cacheEntity.getData(), this.f26091e, c.m10099h());
        } catch (Throwable th) {
            return Response.m10106a(false, this.f26091e, (C6415ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10322a(CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f26092f = cVar;
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.g.4
            @Override // java.lang.Runnable
            public void run() {
                RequestFailedCachePolicy.this.f26092f.onStart(RequestFailedCachePolicy.this.f26087a);
                try {
                    RequestFailedCachePolicy.this.mo10328b();
                    RequestFailedCachePolicy.this.m10330d();
                } catch (Throwable th) {
                    RequestFailedCachePolicy.this.f26092f.onError(Response.m10106a(false, RequestFailedCachePolicy.this.f26091e, (C6415ad) null, th));
                }
            }
        });
    }
}
