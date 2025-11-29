package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: classes.dex */
public final class C1576x {

    /* renamed from: a */
    private AbstractC1558g f10983a;

    /* renamed from: b */
    private C1578z f10984b = new C1578z(this);

    public C1576x(AbstractC1558g gVar) {
        this.f10983a = gVar;
    }

    /* renamed from: a */
    public final AbstractC1558g m33063a() {
        return this.f10983a;
    }

    /* renamed from: a */
    public final <T> T m33062a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C1577y(this.f10983a, cls, this.f10984b));
    }
}
