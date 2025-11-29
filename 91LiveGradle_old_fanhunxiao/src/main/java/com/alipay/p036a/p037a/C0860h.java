package com.alipay.p036a.p037a;

import com.alipay.p036a.p038b.C0865a;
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
import org.json.alipay.C5024b;

/* renamed from: com.alipay.a.a.h */
public final class C0860h implements AbstractC0861i, AbstractC0862j {
    /* renamed from: a */
    private static Map<Object, Object> m835a(Type type) {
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

    @Override // com.alipay.p036a.p037a.AbstractC0862j
    /* renamed from: a */
    public final Object mo12489a(Object obj) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (entry.getKey() instanceof String) {
                treeMap.put((String) entry.getKey(), C0858f.m831b(entry.getValue()));
            } else {
                throw new IllegalArgumentException("Map key must be String!");
            }
        }
        return treeMap;
    }

    @Override // com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final Object mo12490a(Object obj, Type type) {
        if (!obj.getClass().equals(C5024b.class)) {
            return null;
        }
        C5024b bVar = (C5024b) obj;
        Map<Object, Object> a = m835a(type);
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                Iterator a2 = bVar.mo58951a();
                while (a2.hasNext()) {
                    String str = (String) a2.next();
                    a.put(str, C0865a.m849a((Class) type3) ? bVar.mo58950a(str) : C0857e.m828a(bVar.mo58950a(str), type3));
                }
                return a;
            }
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        throw new IllegalArgumentException("Deserialize Map must be Generics!");
    }

    @Override // com.alipay.p036a.p037a.AbstractC0862j, com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final boolean mo12491a(Class<?> cls) {
        return Map.class.isAssignableFrom(cls);
    }
}
