package com.lzy.okgo.cache.a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.exception.CacheException;
import com.lzy.okgo.request.base.Request;
import okhttp3.d0;

/* compiled from: DefaultCachePolicy.java */
/* loaded from: classes2.dex */
public class c<T> extends com.lzy.okgo.cache.a.a<T> {

    /* compiled from: DefaultCachePolicy.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        a(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f.onSuccess(this.o0);
            c.this.f.onFinish();
        }
    }

    /* compiled from: DefaultCachePolicy.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        b(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f.onError(this.o0);
            c.this.f.onFinish();
        }
    }

    /* compiled from: DefaultCachePolicy.java */
    /* renamed from: com.lzy.okgo.cache.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0277c implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        RunnableC0277c(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f.onError(this.o0);
            c.this.f.onFinish();
        }
    }

    /* compiled from: DefaultCachePolicy.java */
    /* loaded from: classes2.dex */
    class d implements Runnable {
        final /* synthetic */ com.lzy.okgo.model.b o0;

        d(com.lzy.okgo.model.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f.onCacheSuccess(this.o0);
            c.this.f.onFinish();
        }
    }

    /* compiled from: DefaultCachePolicy.java */
    /* loaded from: classes2.dex */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.f.onStart(cVar.f8123a);
            try {
                c.this.a();
                c.this.c();
            } catch (Throwable th) {
                c.this.f.onError(com.lzy.okgo.model.b.a(false, c.this.e, (d0) null, th));
            }
        }
    }

    public c(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // com.lzy.okgo.cache.a.a, com.lzy.okgo.cache.a.b
    public boolean a(okhttp3.e eVar, d0 d0Var) {
        if (d0Var.U() != 304) {
            return false;
        }
        CacheEntity<T> cacheEntity = this.g;
        if (cacheEntity == null) {
            a(new RunnableC0277c(com.lzy.okgo.model.b.a(true, eVar, d0Var, (Throwable) CacheException.NON_AND_304(this.f8123a.getCacheKey()))));
        } else {
            a(new d(com.lzy.okgo.model.b.a(true, (Object) cacheEntity.getData(), eVar, d0Var)));
        }
        return true;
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
    public com.lzy.okgo.model.b<T> a(CacheEntity<T> cacheEntity) {
        try {
            a();
            com.lzy.okgo.model.b<T> d2 = d();
            if (!d2.h() || d2.b() != 304) {
                return d2;
            }
            if (cacheEntity == null) {
                return com.lzy.okgo.model.b.a(true, this.e, d2.e(), (Throwable) CacheException.NON_AND_304(this.f8123a.getCacheKey()));
            }
            return com.lzy.okgo.model.b.a(true, (Object) cacheEntity.getData(), this.e, d2.e());
        } catch (Throwable th) {
            return com.lzy.okgo.model.b.a(false, this.e, (d0) null, th);
        }
    }

    @Override // com.lzy.okgo.cache.a.b
    public void a(CacheEntity<T> cacheEntity, c.f.a.e.c<T> cVar) {
        this.f = cVar;
        a(new e());
    }
}
