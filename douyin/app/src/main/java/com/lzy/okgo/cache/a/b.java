package com.lzy.okgo.cache.a;

import c.f.a.e.c;
import com.lzy.okgo.cache.CacheEntity;
import okhttp3.d0;
import okhttp3.e;

/* compiled from: CachePolicy.java */
/* loaded from: classes2.dex */
public interface b<T> {
    com.lzy.okgo.model.b<T> a(CacheEntity<T> cacheEntity);

    e a() throws Throwable;

    void a(CacheEntity<T> cacheEntity, c<T> cVar);

    boolean a(e eVar, d0 d0Var);

    CacheEntity<T> b();

    void cancel();

    void onError(com.lzy.okgo.model.b<T> bVar);

    void onSuccess(com.lzy.okgo.model.b<T> bVar);

    boolean v();

    boolean w();
}
