package com;

import java.lang.reflect.Method;

/* compiled from: ۢۢۢۖۢۢۖۖۢۖۖۖۖۖۖۢۢۢۢۖۖۢۢۢۖۖۢۖۢۖ */
/* renamed from: com.ew */
/* loaded from: classes6.dex */
public class C4605ew extends AbstractC4372dL {

    /* renamed from: a */
    public final /* synthetic */ Method f13336a;

    /* renamed from: b */
    public final /* synthetic */ int f13337b;

    public C4605ew(Method method, int i) {
        this.f13336a = method;
        this.f13337b = i;
    }

    @Override // com.AbstractC4372dL
    /* renamed from: a */
    public <T> T mo52492a(Class<T> cls) {
        AbstractC4372dL.m55985b(cls);
        return (T) this.f13336a.invoke(null, cls, Integer.valueOf(this.f13337b));
    }
}
