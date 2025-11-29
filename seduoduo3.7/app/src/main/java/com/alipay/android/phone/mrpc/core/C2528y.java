package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: classes.dex */
public final class C2528y implements InvocationHandler {

    /* renamed from: a */
    public AbstractC2509g f8698a;

    /* renamed from: b */
    public Class<?> f8699b;

    /* renamed from: c */
    public C2529z f8700c;

    public C2528y(AbstractC2509g gVar, Class<?> cls, C2529z zVar) {
        this.f8698a = gVar;
        this.f8699b = cls;
        this.f8700c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f8700c.m35824a(method, objArr);
    }
}
