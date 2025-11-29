package com.alipay.p315a.p316a;

import java.lang.reflect.Type;
import java.util.Date;

/* renamed from: com.alipay.a.a.c */
/* loaded from: classes.dex */
public final class C2478c implements AbstractC2484i, AbstractC2485j {
    @Override // com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final Object mo35907a(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i
    /* renamed from: a */
    public final Object mo35906a(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i, com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final boolean mo35908a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
