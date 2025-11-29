package com.alipay.p007a.p008a;

import java.lang.reflect.Type;

/* renamed from: com.alipay.a.a.d */
/* loaded from: classes.dex */
public final class C0902d implements AbstractC0907i, AbstractC0908j {
    @Override // com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final Object mo2625a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i
    /* renamed from: a */
    public final Object mo2624a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i, com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final boolean mo2626a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
