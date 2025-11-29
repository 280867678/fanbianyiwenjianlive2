package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.android.phone.mrpc.core.y */
public final class C0905y implements InvocationHandler {

    /* renamed from: a */
    protected AbstractC0886g f847a;

    /* renamed from: b */
    protected Class<?> f848b;

    /* renamed from: c */
    protected C0906z f849c;

    public C0905y(AbstractC0886g gVar, Class<?> cls, C0906z zVar) {
        this.f847a = gVar;
        this.f848b = cls;
        this.f849c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f849c.mo12588a(method, objArr);
    }
}
