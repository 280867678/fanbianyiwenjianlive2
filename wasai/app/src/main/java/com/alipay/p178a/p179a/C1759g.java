package com.alipay.p178a.p179a;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;
import org.json.alipay.C7056b;

/* renamed from: com.alipay.a.a.g */
/* loaded from: classes.dex */
public final class C1759g implements AbstractC1761i, AbstractC1762j {
    @Override // com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final Object mo16815a(Object obj) {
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
                            obj2 = C1758f.m16818b(obj3);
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

    @Override // com.alipay.p178a.p179a.AbstractC1761i
    /* renamed from: a */
    public final Object mo16814a(Object obj, Type type) {
        if (!obj.getClass().equals(C7056b.class)) {
            return null;
        }
        C7056b bVar = (C7056b) obj;
        Class cls = (Class) type;
        Object newInstance = cls.newInstance();
        while (!cls.equals(Object.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (bVar.m55b(name)) {
                        field.setAccessible(true);
                        field.set(newInstance, C1757e.m16821a(bVar.m57a(name), genericType));
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return newInstance;
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i, com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final boolean mo16816a(Class<?> cls) {
        return true;
    }
}
