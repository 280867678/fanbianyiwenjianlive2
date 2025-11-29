package com.alipay.p091a.p092a;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;
import org.json.alipay.C7614b;

/* renamed from: com.alipay.a.a.g */
/* loaded from: classes.dex */
public final class C1531g implements AbstractC1533i, AbstractC1534j {
    @Override // com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final Object mo33146a(Object obj) {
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
                            obj2 = C1530f.m33149b(obj3);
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

    @Override // com.alipay.p091a.p092a.AbstractC1533i
    /* renamed from: a */
    public final Object mo33145a(Object obj, Type type) {
        if (!obj.getClass().equals(C7614b.class)) {
            return null;
        }
        C7614b bVar = (C7614b) obj;
        Class cls = (Class) type;
        Object newInstance = cls.newInstance();
        while (!cls.equals(Object.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (bVar.m596b(name)) {
                        field.setAccessible(true);
                        field.set(newInstance, C1529e.m33152a(bVar.m598a(name), genericType));
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return newInstance;
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i, com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final boolean mo33147a(Class<?> cls) {
        return true;
    }
}
