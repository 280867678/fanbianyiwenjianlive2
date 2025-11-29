package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: classes.dex */
public final class C1805y implements InvocationHandler {

    /* renamed from: a */
    protected AbstractC1786g f8049a;

    /* renamed from: b */
    protected Class<?> f8050b;

    /* renamed from: c */
    protected C1806z f8051c;

    public C1805y(AbstractC1786g gVar, Class<?> cls, C1806z zVar) {
        this.f8049a = gVar;
        this.f8050b = cls;
        this.f8051c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f8051c.m16732a(method, objArr);
    }
}
