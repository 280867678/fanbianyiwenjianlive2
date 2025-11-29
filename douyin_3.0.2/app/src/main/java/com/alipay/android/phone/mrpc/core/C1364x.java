package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: classes.dex */
public final class C1364x {

    /* renamed from: a */
    private AbstractC1346g f9453a;

    /* renamed from: b */
    private C1366z f9454b = new C1366z(this);

    public C1364x(AbstractC1346g gVar) {
        this.f9453a = gVar;
    }

    /* renamed from: a */
    public final AbstractC1346g m29219a() {
        return this.f9453a;
    }

    /* renamed from: a */
    public final <T> T m29218a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C1365y(this.f9453a, cls, this.f9454b));
    }
}
