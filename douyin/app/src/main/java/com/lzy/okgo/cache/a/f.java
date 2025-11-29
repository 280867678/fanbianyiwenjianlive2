package com.lzy.okgo.cache.a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.request.base.Request;
import okhttp3.d0;

/* compiled from: NoneCacheRequestPolicy.java */
/* loaded from: classes2.dex */
public class f<T> extends com.lzy.okgo.cache.a.a<T> {

    /* compiled from: NoneCacheRequestPolicy.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        a(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f.onSuccess(this.o0);
            f.this.f.onFinish();
        }
    }

    /* compiled from: NoneCacheRequestPolicy.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        b(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f.onError(this.o0);
            f.this.f.onFinish();
        }
    }

    /* compiled from: NoneCacheRequestPolicy.java */
    /* loaded from: classes2.dex */
    class c implements Runnable {
        final /* synthetic */ CacheEntity o0;

        c(CacheEntity cacheEntity) {
            this.o0 = cacheEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f.onStart(fVar.f8123a);
            try {
                f.this.a();
                CacheEntity cacheEntity = this.o0;
                if (cacheEntity != null) {
                    f.this.f.onCacheSuccess(com.lzy.okgo.model.b.a(true, cacheEntity.getData(), f.this.e, (d0) null));
                    f.this.f.onFinish();
                    return;
                }
                f.this.c();
            } catch (Throwable th) {
                f.this.f.onError(com.lzy.okgo.model.b.a(false, f.this.e, (d0) null, th));
            }
        }
    }

    public f(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.a.b
    public com.lzy.okgo.model.b<T> a(CacheEntity<T> cacheEntity) {
        com.lzy.okgo.model.b<T> bVar = null;
        try {
            a();
            if (cacheEntity != null) {
                bVar = com.lzy.okgo.model.b.a(true, (Object) cacheEntity.getData(), this.e, (d0) null);
            }
            return bVar == null ? d() : bVar;
        } catch (Throwable th) {
            return com.lzy.okgo.model.b.a(false, this.e, (d0) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.a.b
    public void onError(com.lzy.okgo.model.b<T> bVar) {
        a(new b(bVar));
    }

    @Override // com.lzy.okgo.cache.a.b
    public void onSuccess(com.lzy.okgo.model.b<T> bVar) {
        a(new a(bVar));
    }

    @Override // com.lzy.okgo.cache.a.b
    public void a(CacheEntity<T> cacheEntity, c.f.a.e.c<T> cVar) {
        this.f = cVar;
        a(new c(cacheEntity));
    }
}
