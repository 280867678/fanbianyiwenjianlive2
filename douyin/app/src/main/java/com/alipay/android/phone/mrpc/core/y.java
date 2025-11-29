package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class y implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    protected g f3081a;

    /* renamed from: b  reason: collision with root package name */
    protected Class<?> f3082b;

    /* renamed from: c  reason: collision with root package name */
    protected z f3083c;

    public y(g gVar, Class<?> cls, z zVar) {
        this.f3081a = gVar;
        this.f3082b = cls;
        this.f3083c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f3083c.a(method, objArr);
    }
}
