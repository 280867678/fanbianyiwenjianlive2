package com.alipay.p084a.p085a;

import java.lang.reflect.Type;
import java.util.Date;

/* renamed from: com.alipay.a.a.c */
/* loaded from: classes.dex */
public final class C1315c implements AbstractC1321i, AbstractC1322j {
    @Override // com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final Object mo29302a(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i
    /* renamed from: a */
    public final Object mo29301a(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i, com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final boolean mo29303a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
