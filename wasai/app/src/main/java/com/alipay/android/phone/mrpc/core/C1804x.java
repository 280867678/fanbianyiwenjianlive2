package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: classes.dex */
public final class C1804x {

    /* renamed from: a */
    private AbstractC1786g f8047a;

    /* renamed from: b */
    private C1806z f8048b = new C1806z(this);

    public C1804x(AbstractC1786g gVar) {
        this.f8047a = gVar;
    }

    /* renamed from: a */
    public final AbstractC1786g m16734a() {
        return this.f8047a;
    }

    /* renamed from: a */
    public final <T> T m16733a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C1805y(this.f8047a, cls, this.f8048b));
    }
}
