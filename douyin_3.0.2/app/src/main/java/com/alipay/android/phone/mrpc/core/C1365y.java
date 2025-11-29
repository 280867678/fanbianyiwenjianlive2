package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: classes.dex */
public final class C1365y implements InvocationHandler {

    /* renamed from: a */
    protected AbstractC1346g f9455a;

    /* renamed from: b */
    protected Class<?> f9456b;

    /* renamed from: c */
    protected C1366z f9457c;

    public C1365y(AbstractC1346g gVar, Class<?> cls, C1366z zVar) {
        this.f9455a = gVar;
        this.f9456b = cls;
        this.f9457c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f9457c.m29217a(method, objArr);
    }
}
