package com.alipay.p036a.p037a;

import java.lang.reflect.Type;
import java.util.Date;

/* renamed from: com.alipay.a.a.c */
public final class C0855c implements AbstractC0861i, AbstractC0862j {
    @Override // com.alipay.p036a.p037a.AbstractC0862j
    /* renamed from: a */
    public final Object mo12489a(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final Object mo12490a(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }

    @Override // com.alipay.p036a.p037a.AbstractC0862j, com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final boolean mo12491a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
