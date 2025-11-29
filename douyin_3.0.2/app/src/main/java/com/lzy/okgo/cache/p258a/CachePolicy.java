package com.lzy.okgo.cache.p258a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.Callback;
import okhttp3.AbstractC6431e;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.cache.a.b */
/* loaded from: classes2.dex */
public interface CachePolicy<T> {
    /* renamed from: a */
    CacheEntity<T> mo10329a();

    /* renamed from: a */
    Response<T> mo10323a(CacheEntity<T> cacheEntity);

    /* renamed from: a */
    void mo10322a(CacheEntity<T> cacheEntity, Callback<T> cVar);

    /* renamed from: a */
    void mo10321a(Response<T> bVar);

    /* renamed from: a */
    boolean mo10324a(AbstractC6431e eVar, C6415ad adVar);

    /* renamed from: b */
    AbstractC6431e mo10328b() throws Throwable;

    /* renamed from: b */
    void mo10320b(Response<T> bVar);

    /* renamed from: e */
    boolean mo10327e();

    /* renamed from: f */
    void mo10326f();

    /* renamed from: g */
    boolean mo10325g();
}
