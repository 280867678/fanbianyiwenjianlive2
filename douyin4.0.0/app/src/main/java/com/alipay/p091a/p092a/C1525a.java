package com.alipay.p091a.p092a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C7613a;

/* renamed from: com.alipay.a.a.a */
/* loaded from: classes.dex */
public final class C1525a implements AbstractC1533i, AbstractC1534j {
    @Override // com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final Object mo33146a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C1530f.m33149b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i
    /* renamed from: a */
    public final Object mo33145a(Object obj, Type type) {
        if (!obj.getClass().equals(C7613a.class)) {
            return null;
        }
        C7613a aVar = (C7613a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.m603a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C1529e.m33152a(aVar.m602a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i, com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final boolean mo33147a(Class<?> cls) {
        return cls.isArray();
    }
}
