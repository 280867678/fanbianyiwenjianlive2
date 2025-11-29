package com.alipay.p056a.p057a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C21190a;

/* renamed from: com.alipay.a.a.a */
/* loaded from: classes2.dex */
public final class C2610a implements AbstractC2618i, AbstractC2619j {
    @Override // com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final Object mo67192a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C2615f.m67195b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i
    /* renamed from: a */
    public final Object mo67191a(Object obj, Type type) {
        if (!obj.getClass().equals(C21190a.class)) {
            return null;
        }
        C21190a aVar = (C21190a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.m2565a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C2614e.m67198a(aVar.m2564a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i, com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final boolean mo67193a(Class<?> cls) {
        return cls.isArray();
    }
}
