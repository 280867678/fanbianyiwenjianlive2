package com.alipay.p315a.p316a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C5369a;

/* renamed from: com.alipay.a.a.a */
/* loaded from: classes.dex */
public final class C2476a implements AbstractC2484i, AbstractC2485j {
    @Override // com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final Object mo35907a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C2481f.m35910b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i
    /* renamed from: a */
    public final Object mo35906a(Object obj, Type type) {
        if (!obj.getClass().equals(C5369a.class)) {
            return null;
        }
        C5369a aVar = (C5369a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.m307a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C2480e.m35913a(aVar.m306a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i, com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final boolean mo35908a(Class<?> cls) {
        return cls.isArray();
    }
}
