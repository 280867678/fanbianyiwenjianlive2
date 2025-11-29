package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    private g f309a;

    /* renamed from: b  reason: collision with root package name */
    private z f310b = new z(this);

    public x(g gVar) {
        this.f309a = gVar;
    }

    public final g a() {
        return this.f309a;
    }

    public final <T> T a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new y(this.f309a, cls, this.f310b));
    }
}
