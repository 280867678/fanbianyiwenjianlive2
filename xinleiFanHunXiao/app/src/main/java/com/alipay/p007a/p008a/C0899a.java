package com.alipay.p007a.p008a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C10222a;

/* renamed from: com.alipay.a.a.a */
/* loaded from: classes.dex */
public final class C0899a implements AbstractC0907i, AbstractC0908j {
    @Override // com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final Object mo2625a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C0904f.m2628b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i
    /* renamed from: a */
    public final Object mo2624a(Object obj, Type type) {
        if (!obj.getClass().equals(C10222a.class)) {
            return null;
        }
        C10222a aVar = (C10222a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.m60a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C0903e.m2631a(aVar.m59a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i, com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final boolean mo2626a(Class<?> cls) {
        return cls.isArray();
    }
}
