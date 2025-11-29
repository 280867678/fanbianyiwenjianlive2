package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import com.google.gson.JsonIOException;
import com.google.gson.internal.p242b.ReflectionAccessor;
import com.google.gson.p239a.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* renamed from: com.google.gson.internal.c */
/* loaded from: classes2.dex */
public final class ConstructorConstructor {

    /* renamed from: a */
    private final Map<Type, InstanceCreator<?>> f25532a;

    /* renamed from: b */
    private final ReflectionAccessor f25533b = ReflectionAccessor.m16182a();

    public ConstructorConstructor(Map<Type, InstanceCreator<?>> map) {
        this.f25532a = map;
    }

    /* renamed from: a */
    public <T> ObjectConstructor<T> m16177a(TypeToken<T> aVar) {
        final Type b = aVar.m16454b();
        Class<? super T> a = aVar.m16464a();
        final InstanceCreator<?> gVar = this.f25532a.get(b);
        if (gVar != null) {
            return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.1
                /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
                @Override // com.google.gson.internal.ObjectConstructor
                /* renamed from: a */
                public T mo16150a() {
                    return gVar.m16367a(b);
                }
            };
        }
        final InstanceCreator<?> gVar2 = this.f25532a.get(a);
        if (gVar2 != null) {
            return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.7
                /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
                @Override // com.google.gson.internal.ObjectConstructor
                /* renamed from: a */
                public T mo16150a() {
                    return gVar2.m16367a(b);
                }
            };
        }
        ObjectConstructor<T> a2 = m16176a(a);
        if (a2 != null) {
            return a2;
        }
        ObjectConstructor<T> a3 = m16175a(b, a);
        return a3 != null ? a3 : m16174b(b, a);
    }

    /* renamed from: a */
    private <T> ObjectConstructor<T> m16176a(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f25533b.mo16181a(declaredConstructor);
            }
            return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.8
                /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
                @Override // com.google.gson.internal.ObjectConstructor
                /* renamed from: a */
                public T mo16150a() {
                    try {
                        return declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InstantiationException e2) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e2);
                    } catch (InvocationTargetException e3) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e3.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private <T> ObjectConstructor<T> m16175a(final Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.9
                    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.TreeSet] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        return new TreeSet();
                    }
                };
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.10
                    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        Type type2 = type;
                        if (type2 instanceof ParameterizedType) {
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return EnumSet.noneOf((Class) type3);
                            }
                            throw new JsonIOException("Invalid EnumSet type: " + type.toString());
                        }
                        throw new JsonIOException("Invalid EnumSet type: " + type.toString());
                    }
                };
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.11
                    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.LinkedHashSet] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        return new LinkedHashSet();
                    }
                };
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.12
                    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayDeque] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        return new ArrayDeque();
                    }
                };
            }
            return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.13
                /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
                @Override // com.google.gson.internal.ObjectConstructor
                /* renamed from: a */
                public T mo16150a() {
                    return new ArrayList();
                }
            };
        } else if (!Map.class.isAssignableFrom(cls)) {
            return null;
        } else {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.14
                    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentSkipListMap, T] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        return new ConcurrentSkipListMap();
                    }
                };
            }
            if (ConcurrentMap.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.2
                    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.ConcurrentHashMap] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        return new ConcurrentHashMap();
                    }
                };
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.3
                    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.TreeMap, T] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        return new TreeMap();
                    }
                };
            }
            if (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.m16452b(((ParameterizedType) type).getActualTypeArguments()[0]).m16464a())) {
                return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.5
                    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.google.gson.internal.LinkedTreeMap] */
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* renamed from: a */
                    public T mo16150a() {
                        return new LinkedTreeMap();
                    }
                };
            }
            return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.4
                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, T] */
                @Override // com.google.gson.internal.ObjectConstructor
                /* renamed from: a */
                public T mo16150a() {
                    return new LinkedHashMap();
                }
            };
        }
    }

    /* renamed from: b */
    private <T> ObjectConstructor<T> m16174b(final Type type, final Class<? super T> cls) {
        return new ObjectConstructor<T>() { // from class: com.google.gson.internal.c.6

            /* renamed from: d */
            private final UnsafeAllocator f25550d = UnsafeAllocator.m16136a();

            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
            @Override // com.google.gson.internal.ObjectConstructor
            /* renamed from: a */
            public T mo16150a() {
                try {
                    return this.f25550d.mo16134a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
                }
            }
        };
    }

    public String toString() {
        return this.f25532a.toString();
    }
}
