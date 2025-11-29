package com.alipay.p056a.p057a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C21190a;

/* renamed from: com.alipay.a.a.k */
/* loaded from: classes2.dex */
public final class C2620k implements AbstractC2618i {
    @Override // com.alipay.p056a.p057a.AbstractC2618i
    /* renamed from: a */
    public final Object mo67191a(Object obj, Type type) {
        if (!obj.getClass().equals(C21190a.class)) {
            return null;
        }
        C21190a aVar = (C21190a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < aVar.m2565a(); i++) {
            hashSet.add(C2614e.m67198a(aVar.m2564a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i, com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final boolean mo67193a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
