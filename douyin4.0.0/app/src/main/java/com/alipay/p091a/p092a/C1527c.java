package com.alipay.p091a.p092a;

import java.lang.reflect.Type;
import java.util.Date;

/* renamed from: com.alipay.a.a.c */
/* loaded from: classes.dex */
public final class C1527c implements AbstractC1533i, AbstractC1534j {
    @Override // com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final Object mo33146a(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i
    /* renamed from: a */
    public final Object mo33145a(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i, com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final boolean mo33147a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
