package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: classes.dex */
public final class C1577y implements InvocationHandler {

    /* renamed from: a */
    protected AbstractC1558g f10985a;

    /* renamed from: b */
    protected Class<?> f10986b;

    /* renamed from: c */
    protected C1578z f10987c;

    public C1577y(AbstractC1558g gVar, Class<?> cls, C1578z zVar) {
        this.f10985a = gVar;
        this.f10986b = cls;
        this.f10987c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f10987c.m33061a(method, objArr);
    }
}
