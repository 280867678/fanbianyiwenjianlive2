package com.alipay.p036a.p037a;

import java.lang.reflect.Type;

/* renamed from: com.alipay.a.a.d */
public final class C0856d implements AbstractC0861i, AbstractC0862j {
    @Override // com.alipay.p036a.p037a.AbstractC0862j
    /* renamed from: a */
    public final Object mo12489a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final Object mo12490a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.p036a.p037a.AbstractC0862j, com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final boolean mo12491a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
