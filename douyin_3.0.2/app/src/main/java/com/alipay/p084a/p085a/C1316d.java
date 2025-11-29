package com.alipay.p084a.p085a;

import java.lang.reflect.Type;

/* renamed from: com.alipay.a.a.d */
/* loaded from: classes.dex */
public final class C1316d implements AbstractC1321i, AbstractC1322j {
    @Override // com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final Object mo29302a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i
    /* renamed from: a */
    public final Object mo29301a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i, com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final boolean mo29303a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
