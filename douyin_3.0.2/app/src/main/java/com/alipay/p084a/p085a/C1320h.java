package com.alipay.p084a.p085a;

import com.alipay.p084a.p086b.C1325a;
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
import org.json.alipay.C6546b;

/* renamed from: com.alipay.a.a.h */
/* loaded from: classes.dex */
public final class C1320h implements AbstractC1321i, AbstractC1322j {
    /* renamed from: a */
    private static Map<Object, Object> m29304a(Type type) {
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

    @Override // com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final Object mo29302a(Object obj) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (entry.getKey() instanceof String) {
                treeMap.put((String) entry.getKey(), C1318f.m29305b(entry.getValue()));
            } else {
                throw new IllegalArgumentException("Map key must be String!");
            }
        }
        return treeMap;
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i
    /* renamed from: a */
    public final Object mo29301a(Object obj, Type type) {
        if (!obj.getClass().equals(C6546b.class)) {
            return null;
        }
        C6546b bVar = (C6546b) obj;
        Map<Object, Object> a = m29304a(type);
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (String.class == type2) {
                Iterator a2 = bVar.m600a();
                while (a2.hasNext()) {
                    String str = (String) a2.next();
                    a.put(str, C1325a.m29300a((Class<?>) ((Class) type3)) ? bVar.m598a(str) : C1317e.m29308a(bVar.m598a(str), type3));
                }
                return a;
            }
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        throw new IllegalArgumentException("Deserialize Map must be Generics!");
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i, com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final boolean mo29303a(Class<?> cls) {
        return Map.class.isAssignableFrom(cls);
    }
}
