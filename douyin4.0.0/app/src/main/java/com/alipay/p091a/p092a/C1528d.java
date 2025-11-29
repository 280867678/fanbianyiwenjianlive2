package com.alipay.p091a.p092a;

import java.lang.reflect.Type;

/* renamed from: com.alipay.a.a.d */
/* loaded from: classes.dex */
public final class C1528d implements AbstractC1533i, AbstractC1534j {
    @Override // com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final Object mo33146a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i
    /* renamed from: a */
    public final Object mo33145a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i, com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final boolean mo33147a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
