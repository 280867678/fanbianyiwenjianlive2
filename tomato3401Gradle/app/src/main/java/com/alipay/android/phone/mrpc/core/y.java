package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public final class y implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    protected g f311a;

    /* renamed from: b  reason: collision with root package name */
    protected Class<?> f312b;
    protected z c;

    public y(g gVar, Class<?> cls, z zVar) {
        this.f311a = gVar;
        this.f312b = cls;
        this.c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.c.a(method, objArr);
    }
}
