package com;

import java.lang.reflect.Method;

/* compiled from: ۢۢۢۢۖۢۢۖۖۖۢۖۢۢۢۖۢۢۢۖۖۢۢۖۢۖۢۢۢۖ */
/* renamed from: com.dM */
/* loaded from: classes6.dex */
public class C4373dM extends AbstractC4372dL {

    /* renamed from: a */
    public final /* synthetic */ Method f12822a;

    /* renamed from: b */
    public final /* synthetic */ Object f12823b;

    public C4373dM(Method method, Object obj) {
        this.f12822a = method;
        this.f12823b = obj;
    }

    @Override // com.AbstractC4372dL
    /* renamed from: a */
    public <T> T mo52492a(Class<T> cls) {
        AbstractC4372dL.m55985b(cls);
        return (T) this.f12822a.invoke(this.f12823b, cls);
    }
}
