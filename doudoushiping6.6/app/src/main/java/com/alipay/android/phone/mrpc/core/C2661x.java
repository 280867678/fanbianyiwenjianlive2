package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: classes2.dex */
public final class C2661x {

    /* renamed from: a */
    private AbstractC2643g f5225a;

    /* renamed from: b */
    private C2663z f5226b = new C2663z(this);

    public C2661x(AbstractC2643g gVar) {
        this.f5225a = gVar;
    }

    /* renamed from: a */
    public final AbstractC2643g m67109a() {
        return this.f5225a;
    }

    /* renamed from: a */
    public final <T> T m67108a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C2662y(this.f5225a, cls, this.f5226b));
    }
}
