package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.d */
/* loaded from: classes3.dex */
public abstract class AbstractC4894d {

    /* renamed from: a */
    public static final int f14617a = 7;

    /* renamed from: b */
    private static final int f14618b = 1;

    /* renamed from: c */
    private static final int f14619c = 2;

    /* renamed from: d */
    private static final int f14620d = 3;

    /* renamed from: e */
    private static final int f14621e = 4;

    /* renamed from: f */
    private static final int f14622f = 5;

    /* renamed from: g */
    private static final int f14623g = 6;

    /* renamed from: h */
    private static final Class<?> f14624h = Arrays.asList(null, null).getClass();

    /* renamed from: i */
    private static final Class<?> f14625i;

    /* renamed from: j */
    private static final Class<?> f14626j;

    /* renamed from: k */
    private static final Class<?> f14627k;

    /* renamed from: l */
    private static final Class<?> f14628l;

    /* renamed from: m */
    private static final Class<?> f14629m;

    /* renamed from: n */
    private static final Class<?> f14630n;

    static {
        Set singleton = Collections.singleton(Boolean.TRUE);
        f14625i = singleton.getClass();
        f14628l = Collections.unmodifiableSet(singleton).getClass();
        List singletonList = Collections.singletonList(Boolean.TRUE);
        f14626j = singletonList.getClass();
        f14629m = Collections.unmodifiableList(singletonList).getClass();
        Map singletonMap = Collections.singletonMap("a", "b");
        f14627k = singletonMap.getClass();
        f14630n = Collections.unmodifiableMap(singletonMap).getClass();
    }

    /* renamed from: a */
    public static AbstractC4869d<?> m53645a(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        C4896a aVar;
        if (javaType.hasRawClass(f14624h)) {
            aVar = m53646a(7, javaType, List.class);
        } else if (javaType.hasRawClass(f14626j)) {
            aVar = m53646a(2, javaType, List.class);
        } else if (javaType.hasRawClass(f14625i)) {
            aVar = m53646a(1, javaType, Set.class);
        } else if (javaType.hasRawClass(f14629m)) {
            aVar = m53646a(5, javaType, List.class);
        } else if (!javaType.hasRawClass(f14628l)) {
            return null;
        } else {
            aVar = m53646a(4, javaType, Set.class);
        }
        return new StdDelegatingDeserializer(aVar);
    }

    /* renamed from: b */
    public static AbstractC4869d<?> m53644b(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        C4896a aVar;
        if (javaType.hasRawClass(f14627k)) {
            aVar = m53646a(3, javaType, Map.class);
        } else if (!javaType.hasRawClass(f14630n)) {
            return null;
        } else {
            aVar = m53646a(6, javaType, Map.class);
        }
        return new StdDelegatingDeserializer(aVar);
    }

    /* renamed from: a */
    static C4896a m53646a(int i, JavaType javaType, Class<?> cls) {
        return new C4896a(i, javaType.findSuperType(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.deser.impl.d$a */
    /* loaded from: classes4.dex */
    public static class C4896a implements AbstractC5109i<Object, Object> {

        /* renamed from: a */
        private final JavaType f14631a;

        /* renamed from: b */
        private final int f14632b;

        private C4896a(int i, JavaType javaType) {
            this.f14631a = javaType;
            this.f14632b = i;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5109i
        /* renamed from: a */
        public Object mo52661a(Object obj) {
            if (obj == null) {
                return null;
            }
            switch (this.f14632b) {
                case 1:
                    Set set = (Set) obj;
                    m53643a(set.size());
                    return Collections.singleton(set.iterator().next());
                case 2:
                    List list = (List) obj;
                    m53643a(list.size());
                    return Collections.singletonList(list.get(0));
                case 3:
                    Map map = (Map) obj;
                    m53643a(map.size());
                    Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                case 4:
                    return Collections.unmodifiableSet((Set) obj);
                case 5:
                    return Collections.unmodifiableList((List) obj);
                case 6:
                    return Collections.unmodifiableMap((Map) obj);
                default:
                    return obj;
            }
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5109i
        /* renamed from: a */
        public JavaType mo52662a(TypeFactory typeFactory) {
            return this.f14631a;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5109i
        /* renamed from: b */
        public JavaType mo52660b(TypeFactory typeFactory) {
            return this.f14631a;
        }

        /* renamed from: a */
        private void m53643a(int i) {
            if (i != 1) {
                throw new IllegalArgumentException("Can not deserialize Singleton container from " + i + " entries");
            }
        }
    }
}
