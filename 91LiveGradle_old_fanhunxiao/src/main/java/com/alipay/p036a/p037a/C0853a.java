package com.alipay.p036a.p037a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C5023a;

/* renamed from: com.alipay.a.a.a */
public final class C0853a implements AbstractC0861i, AbstractC0862j {
    @Override // com.alipay.p036a.p037a.AbstractC0862j
    /* renamed from: a */
    public final Object mo12489a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C0858f.m831b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final Object mo12490a(Object obj, Type type) {
        if (!obj.getClass().equals(C5023a.class)) {
            return null;
        }
        C5023a aVar = (C5023a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.mo58947a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C0857e.m828a(aVar.mo58948a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p036a.p037a.AbstractC0862j, com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final boolean mo12491a(Class<?> cls) {
        return cls.isArray();
    }
}
