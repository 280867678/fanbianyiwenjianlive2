package com.lzy.okgo.cache.p282a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.request.base.Request;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.cache.a.e */
/* loaded from: classes2.dex */
public class NoCachePolicy<T> extends BaseCachePolicy<T> {
    public NoCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12734a(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                NoCachePolicy.this.f28276f.onSuccess(bVar);
                NoCachePolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: b */
    public void mo12733b(final Response<T> bVar) {
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.e.2
            @Override // java.lang.Runnable
            public void run() {
                NoCachePolicy.this.f28276f.onError(bVar);
                NoCachePolicy.this.f28276f.onFinish();
            }
        });
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public Response<T> mo12736a(CacheEntity<T> cacheEntity) {
        try {
            mo12741b();
            return m12744c();
        } catch (Throwable th) {
            return Response.m12518a(false, this.f28275e, (C7483ad) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.p282a.CachePolicy
    /* renamed from: a */
    public void mo12735a(CacheEntity<T> cacheEntity, Callback<T> cVar) {
        this.f28276f = cVar;
        m12746a(new Runnable() { // from class: com.lzy.okgo.cache.a.e.3
            @Override // java.lang.Runnable
            public void run() {
                NoCachePolicy.this.f28276f.onStart(NoCachePolicy.this.f28271a);
                try {
                    NoCachePolicy.this.mo12741b();
                    NoCachePolicy.this.m12743d();
                } catch (Throwable th) {
                    NoCachePolicy.this.f28276f.onError(Response.m12518a(false, NoCachePolicy.this.f28275e, (C7483ad) null, th));
                }
            }
        });
    }
}
