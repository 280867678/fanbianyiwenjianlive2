package com.alipay.p007a.p008a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C10222a;

/* renamed from: com.alipay.a.a.k */
/* loaded from: classes.dex */
public final class C0909k implements AbstractC0907i {
    @Override // com.alipay.p007a.p008a.AbstractC0907i
    /* renamed from: a */
    public final Object mo2624a(Object obj, Type type) {
        if (!obj.getClass().equals(C10222a.class)) {
            return null;
        }
        C10222a aVar = (C10222a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < aVar.m60a(); i++) {
            hashSet.add(C0903e.m2631a(aVar.m59a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i, com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final boolean mo2626a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
