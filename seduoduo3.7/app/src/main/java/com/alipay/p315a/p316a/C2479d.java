package com.alipay.p315a.p316a;

import java.lang.reflect.Type;

/* renamed from: com.alipay.a.a.d */
/* loaded from: classes.dex */
public final class C2479d implements AbstractC2484i, AbstractC2485j {
    @Override // com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final Object mo35907a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i
    /* renamed from: a */
    public final Object mo35906a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i, com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final boolean mo35908a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
