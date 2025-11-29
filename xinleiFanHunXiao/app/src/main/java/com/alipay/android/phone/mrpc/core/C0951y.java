package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: classes.dex */
public final class C0951y implements InvocationHandler {

    /* renamed from: a */
    protected AbstractC0932g f180a;

    /* renamed from: b */
    protected Class<?> f181b;

    /* renamed from: c */
    protected C0952z f182c;

    public C0951y(AbstractC0932g gVar, Class<?> cls, C0952z zVar) {
        this.f180a = gVar;
        this.f181b = cls;
        this.f182c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f182c.m2540a(method, objArr);
    }
}
