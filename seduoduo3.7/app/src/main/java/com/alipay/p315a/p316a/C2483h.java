package com.alipay.p315a.p316a;

import com.alipay.p315a.p317b.C2488a;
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
import org.json.alipay.C5370b;

/* renamed from: com.alipay.a.a.h */
/* loaded from: classes.dex */
public final class C2483h implements AbstractC2484i, AbstractC2485j {
    /* renamed from: a */
    public static Map<Object, Object> m35909a(Type type) {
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

    @Override // com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final Object mo35907a(Object obj) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (entry.getKey() instanceof String) {
                treeMap.put((String) entry.getKey(), C2481f.m35910b(entry.getValue()));
            } else {
                throw new IllegalArgumentException("Map key must be String!");
            }
        }
        return treeMap;
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i
    /* renamed from: a */
    public final Object mo35906a(Object obj, Type type) {
        if (!obj.getClass().equals(C5370b.class)) {
            return null;
        }
        C5370b bVar = (C5370b) obj;
        Map<Object, Object> a = m35909a(type);
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                Iterator a2 = bVar.m304a();
                while (a2.hasNext()) {
                    String str = (String) a2.next();
                    a.put(str, C2488a.m35905a((Class<?>) ((Class) type3)) ? bVar.m302a(str) : C2480e.m35913a(bVar.m302a(str), type3));
                }
                return a;
            }
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        throw new IllegalArgumentException("Deserialize Map must be Generics!");
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i, com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final boolean mo35908a(Class<?> cls) {
        return Map.class.isAssignableFrom(cls);
    }
}
