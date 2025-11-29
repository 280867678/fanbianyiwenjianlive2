package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: classes.dex */
public final class C2527x {

    /* renamed from: a */
    public AbstractC2509g f8696a;

    /* renamed from: b */
    public C2529z f8697b = new C2529z(this);

    public C2527x(AbstractC2509g gVar) {
        this.f8696a = gVar;
    }

    /* renamed from: a */
    public final AbstractC2509g m35826a() {
        return this.f8696a;
    }

    /* renamed from: a */
    public final <T> T m35825a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C2528y(this.f8696a, cls, this.f8697b));
    }
}
