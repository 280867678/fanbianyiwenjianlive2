package com.alipay.p178a.p179a;

import java.lang.reflect.Type;

/* renamed from: com.alipay.a.a.d */
/* loaded from: classes.dex */
public final class C1756d implements AbstractC1761i, AbstractC1762j {
    @Override // com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final Object mo16815a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i
    /* renamed from: a */
    public final Object mo16814a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i, com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final boolean mo16816a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
