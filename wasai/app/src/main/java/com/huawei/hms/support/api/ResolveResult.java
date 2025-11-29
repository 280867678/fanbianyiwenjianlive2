package com.huawei.hms.support.api;

import com.huawei.hms.support.api.p337a.Result;

/* renamed from: com.huawei.hms.support.api.c */
/* loaded from: classes.dex */
public class ResolveResult<T> extends Result {

    /* renamed from: a */
    private T f16251a;

    public ResolveResult() {
        this.f16251a = null;
    }

    public ResolveResult(T t) {
        this.f16251a = t;
    }

    /* renamed from: a */
    public T m8025a() {
        return this.f16251a;
    }
}
