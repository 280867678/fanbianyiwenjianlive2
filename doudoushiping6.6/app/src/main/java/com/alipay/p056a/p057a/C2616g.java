package com.alipay.p056a.p057a;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;
import org.json.alipay.C21191b;

/* renamed from: com.alipay.a.a.g */
/* loaded from: classes2.dex */
public final class C2616g implements AbstractC2618i, AbstractC2619j {
    @Override // com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final Object mo67192a(Object obj) {
        TreeMap treeMap = new TreeMap();
        Class<?> cls = obj.getClass();
        while (true) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (cls.equals(Object.class)) {
                return treeMap;
            }
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    Object obj2 = null;
                    if (!(field == null || obj == null || "this$0".equals(field.getName()))) {
                        boolean isAccessible = field.isAccessible();
                        field.setAccessible(true);
                        Object obj3 = field.get(obj);
                        if (obj3 != null) {
                            field.setAccessible(isAccessible);
                            obj2 = C2615f.m67195b(obj3);
                        }
                    }
                    if (obj2 != null) {
                        treeMap.put(field.getName(), obj2);
                    }
                }
            }
            cls = cls.getSuperclass();
        }
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i
    /* renamed from: a */
    public final Object mo67191a(Object obj, Type type) {
        if (!obj.getClass().equals(C21191b.class)) {
            return null;
        }
        C21191b bVar = (C21191b) obj;
        Class cls = (Class) type;
        Object newInstance = cls.newInstance();
        while (!cls.equals(Object.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (bVar.m2558b(name)) {
                        field.setAccessible(true);
                        field.set(newInstance, C2614e.m67198a(bVar.m2560a(name), genericType));
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return newInstance;
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i, com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final boolean mo67193a(Class<?> cls) {
        return true;
    }
}
