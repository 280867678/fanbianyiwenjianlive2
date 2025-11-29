package com.lzy.okgo.p255a;

import com.lzy.okgo.cache.p258a.CachePolicy;
import com.lzy.okgo.cache.p258a.DefaultCachePolicy;
import com.lzy.okgo.cache.p258a.FirstCacheRequestPolicy;
import com.lzy.okgo.cache.p258a.NoCachePolicy;
import com.lzy.okgo.cache.p258a.NoneCacheRequestPolicy;
import com.lzy.okgo.cache.p258a.RequestFailedCachePolicy;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.p262f.HttpUtils;
import com.lzy.okgo.request.base.Request;

/* renamed from: com.lzy.okgo.a.b */
/* loaded from: classes2.dex */
public class CacheCall<T> implements Call<T> {

    /* renamed from: a */
    private CachePolicy<T> f26059a;

    /* renamed from: b */
    private Request<T, ? extends Request> f26060b;

    public CacheCall(Request<T, ? extends Request> request) {
        this.f26059a = null;
        this.f26060b = request;
        this.f26059a = m10386g();
    }

    @Override // com.lzy.okgo.p255a.Call
    /* renamed from: a */
    public Response<T> mo10385a() {
        return this.f26059a.mo10323a(this.f26059a.mo10329a());
    }

    @Override // com.lzy.okgo.p255a.Call
    /* renamed from: a */
    public void mo10384a(Callback<T> cVar) {
        HttpUtils.m10208a(cVar, "callback == null");
        this.f26059a.mo10322a(this.f26059a.mo10329a(), cVar);
    }

    /* renamed from: g */
    private CachePolicy<T> m10386g() {
        switch (this.f26060b.getCacheMode()) {
            case DEFAULT:
                this.f26059a = new DefaultCachePolicy(this.f26060b);
                break;
            case NO_CACHE:
                this.f26059a = new NoCachePolicy(this.f26060b);
                break;
            case IF_NONE_CACHE_REQUEST:
                this.f26059a = new NoneCacheRequestPolicy(this.f26060b);
                break;
            case FIRST_CACHE_THEN_REQUEST:
                this.f26059a = new FirstCacheRequestPolicy(this.f26060b);
                break;
            case REQUEST_FAILED_READ_CACHE:
                this.f26059a = new RequestFailedCachePolicy(this.f26060b);
                break;
        }
        if (this.f26060b.getCachePolicy() != null) {
            this.f26059a = this.f26060b.getCachePolicy();
        }
        HttpUtils.m10208a(this.f26059a, "policy == null");
        return this.f26059a;
    }

    @Override // com.lzy.okgo.p255a.Call
    /* renamed from: b */
    public boolean mo10383b() {
        return this.f26059a.mo10327e();
    }

    @Override // com.lzy.okgo.p255a.Call
    /* renamed from: c */
    public void mo10382c() {
        this.f26059a.mo10326f();
    }

    @Override // com.lzy.okgo.p255a.Call
    /* renamed from: d */
    public boolean mo10381d() {
        return this.f26059a.mo10325g();
    }

    @Override // com.lzy.okgo.p255a.Call
    /* renamed from: e */
    public Call<T> clone() {
        return new CacheCall(this.f26060b);
    }

    @Override // com.lzy.okgo.p255a.Call
    /* renamed from: f */
    public Request mo10379f() {
        return this.f26060b;
    }
}
