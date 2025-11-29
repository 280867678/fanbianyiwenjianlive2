package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: classes.dex */
public final class C0950x {

    /* renamed from: a */
    private AbstractC0932g f178a;

    /* renamed from: b */
    private C0952z f179b = new C0952z(this);

    public C0950x(AbstractC0932g gVar) {
        this.f178a = gVar;
    }

    /* renamed from: a */
    public final AbstractC0932g m2415a() {
        return this.f178a;
    }

    /* renamed from: a */
    public final <T> T m2414a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C0951y(this.f178a, cls, this.f179b));
    }
}
