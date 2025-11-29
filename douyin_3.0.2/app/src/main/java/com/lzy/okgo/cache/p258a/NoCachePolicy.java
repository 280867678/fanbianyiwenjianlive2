package com.lzy.okgo.cache.p258a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.cache.a.e */
/* loaded from: classes2.dex */
public class NoCachePolicy<T> extends BaseCachePolicy<T> {
    public NoCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10321a(final Response<T> bVar) {
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                NoCachePolicy.this.f26092f.onSuccess(bVar);
                NoCachePolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: b */
    public void mo10320b(final Response<T> bVar) {
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.e.2
            @Override // java.lang.Runnable
            public void run() {
                NoCachePolicy.this.f26092f.onError(bVar);
                NoCachePolicy.this.f26092f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public Response<T> mo10323a(CacheEntity<T> cacheEntity) {
        try {
            mo10328b();
            return m10331c();
        } catch (Throwable th) {
            return Response.m10106a(false, this.f26091e, (C6415ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p258a.CachePolicy
    /* renamed from: a */
    public void mo10322a(CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f26092f = cVar;
        m10333a(new Runnable() { // from class: com.lzy.okgo.cache.a.e.3
            @Override // java.lang.Runnable
            public void run() {
                NoCachePolicy.this.f26092f.onStart(NoCachePolicy.this.f26087a);
                try {
                    NoCachePolicy.this.mo10328b();
                    NoCachePolicy.this.m10330d();
                } catch (Throwable th) {
                    NoCachePolicy.this.f26092f.onError(Response.m10106a(false, NoCachePolicy.this.f26091e, (C6415ad) null, th));
                }
            }
        });
    }
}
