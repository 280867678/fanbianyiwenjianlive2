package com.alipay.p007a.p008a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C9886a;

/* renamed from: com.alipay.a.a.a */
/* loaded from: classes.dex */
public final class C0899a implements AbstractC0907i, AbstractC0908j {
    @Override // com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final Object mo2498a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C0904f.m2501b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i
    /* renamed from: a */
    public final Object mo2497a(Object obj, Type type) {
        if (!obj.getClass().equals(C9886a.class)) {
            return null;
        }
        C9886a aVar = (C9886a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.m60a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C0903e.m2504a(aVar.m59a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i, com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final boolean mo2499a(Class<?> cls) {
        return cls.isArray();
    }
}
