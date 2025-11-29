package com.alipay.p056a.p057a;

import java.lang.reflect.Type;
import java.util.Date;

/* renamed from: com.alipay.a.a.c */
/* loaded from: classes2.dex */
public final class C2612c implements AbstractC2618i, AbstractC2619j {
    @Override // com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final Object mo67192a(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i
    /* renamed from: a */
    public final Object mo67191a(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i, com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final boolean mo67193a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
