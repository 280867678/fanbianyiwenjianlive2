package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.AbstractC4863c;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.k */
/* loaded from: classes4.dex */
public class C5017k extends AbstractC5016j {

    /* renamed from: a */
    protected final MapperConfig<?> f14855a;

    /* renamed from: b */
    protected final Map<String, String> f14856b;

    /* renamed from: e */
    protected final Map<String, JavaType> f14857e;

    protected C5017k(MapperConfig<?> mapperConfig, JavaType javaType, Map<String, String> map, Map<String, JavaType> map2) {
        super(javaType, mapperConfig.getTypeFactory());
        this.f14855a = mapperConfig;
        this.f14856b = map;
        this.f14857e = map2;
    }

    /* renamed from: a */
    public static C5017k m53228a(MapperConfig<?> mapperConfig, JavaType javaType, Collection<NamedType> collection, boolean z, boolean z2) {
        JavaType javaType2;
        if (z != z2) {
            HashMap hashMap = null;
            Map hashMap2 = z ? new HashMap() : null;
            if (z2) {
                hashMap = new HashMap();
                hashMap2 = new TreeMap();
            }
            if (collection != null) {
                for (NamedType namedType : collection) {
                    Class<?> type = namedType.getType();
                    String name = namedType.hasName() ? namedType.getName() : m53222b(type);
                    if (z) {
                        hashMap2.put(type.getName(), name);
                    }
                    if (z2 && ((javaType2 = (JavaType) hashMap.get(name)) == null || !type.isAssignableFrom(javaType2.getRawClass()))) {
                        hashMap.put(name, mapperConfig.constructType(type));
                    }
                }
            }
            return new C5017k(mapperConfig, javaType, hashMap2, hashMap);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: c */
    public JsonTypeInfo.EnumC4734Id mo53221c() {
        return JsonTypeInfo.EnumC4734Id.NAME;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public String mo53226a(Object obj) {
        return m53227a(obj.getClass());
    }

    /* renamed from: a */
    protected String m53227a(Class<?> cls) {
        String str;
        if (cls == null) {
            return null;
        }
        Class<?> rawClass = this.f14853c.constructType(cls).getRawClass();
        String name = rawClass.getName();
        synchronized (this.f14856b) {
            str = this.f14856b.get(name);
            if (str == null) {
                if (this.f14855a.isAnnotationProcessingEnabled()) {
                    str = this.f14855a.getAnnotationIntrospector().findTypeName(this.f14855a.introspectClassAnnotations(rawClass).mo53449d());
                }
                if (str == null) {
                    str = m53222b(rawClass);
                }
                this.f14856b.put(name, str);
            }
        }
        return str;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public String mo53225a(Object obj, Class<?> cls) {
        if (obj == null) {
            return m53227a(cls);
        }
        return mo53226a(obj);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5016j, com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public JavaType mo53229a(AbstractC4863c cVar, String str) {
        return m53224a(str);
    }

    /* renamed from: a */
    protected JavaType m53224a(String str) {
        return this.f14857e.get(str);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5016j, com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: b */
    public String mo53223b() {
        return new TreeSet(this.f14857e.keySet()).toString();
    }

    public String toString() {
        return String.format("[%s; id-to-type=%s]", getClass().getName(), this.f14857e);
    }

    /* renamed from: b */
    protected static String m53222b(Class<?> cls) {
        String name = cls.getName();
        int lastIndexOf = name.lastIndexOf(46);
        return lastIndexOf < 0 ? name : name.substring(lastIndexOf + 1);
    }
}
