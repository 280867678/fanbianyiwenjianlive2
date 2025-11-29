package com.alipay.p056a.p057a;

import java.lang.reflect.Type;

/* renamed from: com.alipay.a.a.d */
/* loaded from: classes2.dex */
public final class C2613d implements AbstractC2618i, AbstractC2619j {
    @Override // com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final Object mo67192a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i
    /* renamed from: a */
    public final Object mo67191a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i, com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final boolean mo67193a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
