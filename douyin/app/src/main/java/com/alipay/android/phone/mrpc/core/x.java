package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    private g f3079a;

    /* renamed from: b  reason: collision with root package name */
    private z f3080b = new z(this);

    public x(g gVar) {
        this.f3079a = gVar;
    }

    public final g a() {
        return this.f3079a;
    }

    public final <T> T a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new y(this.f3079a, cls, this.f3080b));
    }
}
