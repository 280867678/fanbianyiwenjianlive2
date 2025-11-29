package com.lzy.okgo.p279a;

import com.lzy.okgo.cache.p282a.CachePolicy;
import com.lzy.okgo.cache.p282a.DefaultCachePolicy;
import com.lzy.okgo.cache.p282a.FirstCacheRequestPolicy;
import com.lzy.okgo.cache.p282a.NoCachePolicy;
import com.lzy.okgo.cache.p282a.NoneCacheRequestPolicy;
import com.lzy.okgo.cache.p282a.RequestFailedCachePolicy;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.p286f.HttpUtils;
import com.lzy.okgo.request.base.Request;

/* renamed from: com.lzy.okgo.a.b */
/* loaded from: classes2.dex */
public class CacheCall<T> implements Call<T> {

    /* renamed from: a */
    private CachePolicy<T> f28243a;

    /* renamed from: b */
    private Request<T, ? extends Request> f28244b;

    public CacheCall(Request<T, ? extends Request> request) {
        this.f28243a = null;
        this.f28244b = request;
        this.f28243a = m12799g();
    }

    @Override // com.lzy.okgo.p279a.Call
    /* renamed from: a */
    public Response<T> mo12798a() {
        return this.f28243a.mo12736a(this.f28243a.mo12742a());
    }

    @Override // com.lzy.okgo.p279a.Call
    /* renamed from: a */
    public void mo12797a(Callback<T> cVar) {
        HttpUtils.m12621a(cVar, "callback == null");
        this.f28243a.mo12735a(this.f28243a.mo12742a(), cVar);
    }

    /* renamed from: g */
    private CachePolicy<T> m12799g() {
        switch (this.f28244b.getCacheMode()) {
            case DEFAULT:
                this.f28243a = new DefaultCachePolicy(this.f28244b);
                break;
            case NO_CACHE:
                this.f28243a = new NoCachePolicy(this.f28244b);
                break;
            case IF_NONE_CACHE_REQUEST:
                this.f28243a = new NoneCacheRequestPolicy(this.f28244b);
                break;
            case FIRST_CACHE_THEN_REQUEST:
                this.f28243a = new FirstCacheRequestPolicy(this.f28244b);
                break;
            case REQUEST_FAILED_READ_CACHE:
                this.f28243a = new RequestFailedCachePolicy(this.f28244b);
                break;
        }
        if (this.f28244b.getCachePolicy() != null) {
            this.f28243a = this.f28244b.getCachePolicy();
        }
        HttpUtils.m12621a(this.f28243a, "policy == null");
        return this.f28243a;
    }

    @Override // com.lzy.okgo.p279a.Call
    /* renamed from: b */
    public boolean mo12796b() {
        return this.f28243a.mo12740e();
    }

    @Override // com.lzy.okgo.p279a.Call
    /* renamed from: c */
    public void mo12795c() {
        this.f28243a.mo12739f();
    }

    @Override // com.lzy.okgo.p279a.Call
    /* renamed from: d */
    public boolean mo12794d() {
        return this.f28243a.mo12738g();
    }

    @Override // com.lzy.okgo.p279a.Call
    /* renamed from: e */
    public Call<T> clone() {
        return new CacheCall(this.f28244b);
    }

    @Override // com.lzy.okgo.p279a.Call
    /* renamed from: f */
    public Request mo12792f() {
        return this.f28244b;
    }
}
