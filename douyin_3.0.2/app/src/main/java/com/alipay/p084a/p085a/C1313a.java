package com.alipay.p084a.p085a;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C6545a;

/* renamed from: com.alipay.a.a.a */
/* loaded from: classes.dex */
public final class C1313a implements AbstractC1321i, AbstractC1322j {
    @Override // com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final Object mo29302a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C1318f.m29305b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i
    /* renamed from: a */
    public final Object mo29301a(Object obj, Type type) {
        if (!obj.getClass().equals(C6545a.class)) {
            return null;
        }
        C6545a aVar = (C6545a) obj;
        if (!(type instanceof GenericArrayType)) {
            Class<?> componentType = ((Class) type).getComponentType();
            int a = aVar.m603a();
            Object newInstance = Array.newInstance(componentType, a);
            for (int i = 0; i < a; i++) {
                Array.set(newInstance, i, C1317e.m29308a(aVar.m602a(i), componentType));
            }
            return newInstance;
        }
        throw new IllegalArgumentException("Does not support generic array!");
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i, com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final boolean mo29303a(Class<?> cls) {
        return cls.isArray();
    }
}
