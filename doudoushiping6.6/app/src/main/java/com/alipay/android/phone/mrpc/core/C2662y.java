package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: classes2.dex */
public final class C2662y implements InvocationHandler {

    /* renamed from: a */
    protected AbstractC2643g f5227a;

    /* renamed from: b */
    protected Class<?> f5228b;

    /* renamed from: c */
    protected C2663z f5229c;

    public C2662y(AbstractC2643g gVar, Class<?> cls, C2663z zVar) {
        this.f5227a = gVar;
        this.f5228b = cls;
        this.f5229c = zVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f5229c.m67107a(method, objArr);
    }
}
