package com.lzy.okgo.cache.p282a;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import okhttp3.AbstractC7499e;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.cache.a.b */
/* loaded from: classes2.dex */
public interface CachePolicy<T> {
    /* renamed from: a */
    CacheEntity<T> mo12742a();

    /* renamed from: a */
    Response<T> mo12736a(CacheEntity<T> cacheEntity);

    /* renamed from: a */
    void mo12735a(CacheEntity<T> cacheEntity, Callback<T> cVar);

    /* renamed from: a */
    void mo12734a(Response<T> bVar);

    /* renamed from: a */
    boolean mo12737a(AbstractC7499e eVar, C7483ad adVar);

    /* renamed from: b */
    AbstractC7499e mo12741b() throws Throwable;

    /* renamed from: b */
    void mo12733b(Response<T> bVar);

    /* renamed from: e */
    boolean mo12740e();

    /* renamed from: f */
    void mo12739f();

    /* renamed from: g */
    boolean mo12738g();
}
