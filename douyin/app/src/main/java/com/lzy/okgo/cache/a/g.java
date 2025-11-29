package com.lzy.okgo.cache.a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.request.base.Request;
import okhttp3.d0;

/* compiled from: RequestFailedCachePolicy.java */
/* loaded from: classes2.dex */
public class g<T> extends com.lzy.okgo.cache.a.a<T> {

    /* compiled from: RequestFailedCachePolicy.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        a(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f.onSuccess(this.o0);
            g.this.f.onFinish();
        }
    }

    /* compiled from: RequestFailedCachePolicy.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        b(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f.onCacheSuccess(this.o0);
            g.this.f.onFinish();
        }
    }

    /* compiled from: RequestFailedCachePolicy.java */
    /* loaded from: classes2.dex */
    class c implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        c(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f.onError(this.o0);
            g.this.f.onFinish();
        }
    }

    /* compiled from: RequestFailedCachePolicy.java */
    /* loaded from: classes2.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f.onStart(gVar.f8123a);
            try {
                g.this.a();
                g.this.c();
            } catch (Throwable th) {
                g.this.f.onError(com.lzy.okgo.model.b.a(false, g.this.e, (d0) null, th));
            }
        }
    }

    public g(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.a.b
    public com.lzy.okgo.model.b<T> a(CacheEntity<T> cacheEntity) {
        try {
            a();
            com.lzy.okgo.model.b<T> d2 = d();
            return (d2.h() || cacheEntity == null) ? d2 : com.lzy.okgo.model.b.a(true, (Object) cacheEntity.getData(), this.e, d2.e());
        } catch (Throwable th) {
            return com.lzy.okgo.model.b.a(false, this.e, (d0) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.a.b
    public void onError(com.lzy.okgo.model.b<T> bVar) {
        CacheEntity<T> cacheEntity = this.g;
        if (cacheEntity != null) {
            a(new b(com.lzy.okgo.model.b.a(true, (Object) cacheEntity.getData(), bVar.d(), bVar.e())));
        } else {
            a(new c(bVar));
        }
    }

    @Override // com.lzy.okgo.cache.a.b
    public void onSuccess(com.lzy.okgo.model.b<T> bVar) {
        a(new a(bVar));
    }

    @Override // com.lzy.okgo.cache.a.b
    public void a(CacheEntity<T> cacheEntity, c.f.a.e.c<T> cVar) {
        this.f = cVar;
        a(new d());
    }
}
