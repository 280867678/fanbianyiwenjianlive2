package com.alipay.p178a.p179a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C7055a;

/* renamed from: com.alipay.a.a.a */
/* loaded from: classes.dex */
public final class C1753a implements AbstractC1761i, AbstractC1762j {
    @Override // com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final Object mo16815a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C1758f.m16818b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i
    /* renamed from: a */
    public final Object mo16814a(Object obj, Type type) {
        if (!obj.getClass().equals(C7055a.class)) {
            return null;
        }
        C7055a aVar = (C7055a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.m62a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C1757e.m16821a(aVar.m61a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i, com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final boolean mo16816a(Class<?> cls) {
        return cls.isArray();
    }
}
