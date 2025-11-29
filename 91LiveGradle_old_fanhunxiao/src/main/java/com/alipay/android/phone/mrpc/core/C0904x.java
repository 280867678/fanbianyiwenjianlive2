package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* renamed from: com.alipay.android.phone.mrpc.core.x */
public final class C0904x {

    /* renamed from: a */
    private AbstractC0886g f845a;

    /* renamed from: b */
    private C0906z f846b = new C0906z(this);

    public C0904x(AbstractC0886g gVar) {
        this.f845a = gVar;
    }

    /* renamed from: a */
    public final AbstractC0886g mo12585a() {
        return this.f845a;
    }

    /* renamed from: a */
    public final <T> T mo12586a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C0905y(this.f845a, cls, this.f846b));
    }
}
