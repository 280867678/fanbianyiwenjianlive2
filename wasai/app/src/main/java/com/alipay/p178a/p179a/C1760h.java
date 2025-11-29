package com.alipay.p178a.p179a;

import com.alipay.p178a.p180b.C1765a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.alipay.C7056b;

/* renamed from: com.alipay.a.a.h */
/* loaded from: classes.dex */
public final class C1760h implements AbstractC1761i, AbstractC1762j {
    /* renamed from: a */
    private static Map<Object, Object> m16817a(Type type) {
        while (type != Properties.class) {
            if (type == Hashtable.class) {
                return new Hashtable();
            }
            if (type == IdentityHashMap.class) {
                return new IdentityHashMap();
            }
            if (type == SortedMap.class || type == TreeMap.class) {
                return new TreeMap();
            }
            if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
                return new ConcurrentHashMap();
            }
            if (type == Map.class || type == HashMap.class) {
                return new HashMap();
            }
            if (type == LinkedHashMap.class) {
                return new LinkedHashMap();
            }
            if (type instanceof ParameterizedType) {
                type = ((ParameterizedType) type).getRawType();
            } else {
                Class cls = (Class) type;
                if (!cls.isInterface()) {
                    try {
                        return (Map) cls.newInstance();
                    } catch (Exception e) {
                        throw new IllegalArgumentException("unsupport type " + type, e);
                    }
                } else {
                    throw new IllegalArgumentException("unsupport type " + type);
                }
            }
        }
        return new Properties();
    }

    @Override // com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final Object mo16815a(Object obj) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (entry.getKey() instanceof String) {
                treeMap.put((String) entry.getKey(), C1758f.m16818b(entry.getValue()));
            } else {
                throw new IllegalArgumentException("Map key must be String!");
            }
        }
        return treeMap;
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i
    /* renamed from: a */
    public final Object mo16814a(Object obj, Type type) {
        if (!obj.getClass().equals(C7056b.class)) {
            return null;
        }
        C7056b bVar = (C7056b) obj;
        Map<Object, Object> a = m16817a(type);
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                Iterator a2 = bVar.m59a();
                while (a2.hasNext()) {
                    String str = (String) a2.next();
                    a.put(str, C1765a.m16813a((Class<?>) ((Class) type3)) ? bVar.m57a(str) : C1757e.m16821a(bVar.m57a(str), type3));
                }
                return a;
            }
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        throw new IllegalArgumentException("Deserialize Map must be Generics!");
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i, com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final boolean mo16816a(Class<?> cls) {
        return Map.class.isAssignableFrom(cls);
    }
}
