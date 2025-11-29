package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    private g f293a;

    /* renamed from: b  reason: collision with root package name */
    private z f294b = new z(this);

    public x(g gVar) {
        this.f293a = gVar;
    }

    public final g a() {
        return this.f293a;
    }

    public final <T> T a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new y(this.f293a, cls, this.f294b));
    }
}
