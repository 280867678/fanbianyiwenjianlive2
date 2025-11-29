package com.google.gson.u;

import com.google.gson.internal.b;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TypeToken.java */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    final Class<? super T> f7302a;

    /* renamed from: b  reason: collision with root package name */
    final Type f7303b;

    /* renamed from: c  reason: collision with root package name */
    final int f7304c;

    /* JADX INFO: Access modifiers changed from: protected */
    public a() {
        this.f7303b = c(getClass());
        this.f7302a = (Class<? super T>) b.e(this.f7303b);
        this.f7304c = this.f7303b.hashCode();
    }

    static Type c(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return b.b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final Class<? super T> a() {
        return this.f7302a;
    }

    public final Type b() {
        return this.f7303b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.a(this.f7303b, ((a) obj).f7303b);
    }

    public final int hashCode() {
        return this.f7304c;
    }

    public final String toString() {
        return b.h(this.f7303b);
    }

    public static a<?> b(Type type) {
        return new a<>(type);
    }

    @Deprecated
    public boolean a(Class<?> cls) {
        return a((Type) cls);
    }

    public static <T> a<T> b(Class<T> cls) {
        return new a<>(cls);
    }

    @Deprecated
    public boolean a(Type type) {
        if (type == null) {
            return false;
        }
        if (this.f7303b.equals(type)) {
            return true;
        }
        Type type2 = this.f7303b;
        if (type2 instanceof Class) {
            return this.f7302a.isAssignableFrom(b.e(type));
        }
        if (type2 instanceof ParameterizedType) {
            return a(type, (ParameterizedType) type2, (Map<String, Type>) new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.f7302a.isAssignableFrom(b.e(type)) && a(type, (GenericArrayType) this.f7303b);
        }
        throw a(type2, (Class<?>[]) new Class[]{Class.class, ParameterizedType.class, GenericArrayType.class});
    }

    a(Type type) {
        this.f7303b = b.b((Type) com.google.gson.internal.a.a(type));
        this.f7302a = (Class<? super T>) b.e(this.f7303b);
        this.f7304c = this.f7303b.hashCode();
    }

    public static a<?> c(Type type) {
        return new a<>(b.a(type));
    }

    @Deprecated
    public boolean a(a<?> aVar) {
        return a(aVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static boolean a(Type type, GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (!(genericComponentType instanceof ParameterizedType)) {
            return true;
        }
        if (type instanceof GenericArrayType) {
            type = ((GenericArrayType) type).getGenericComponentType();
        } else if (type instanceof Class) {
            type = (Class) type;
            while (type.isArray()) {
                type = type.getComponentType();
            }
        }
        return a((Type) type, (ParameterizedType) genericComponentType, (Map<String, Type>) new HashMap());
    }

    private static boolean a(Type type, ParameterizedType parameterizedType, Map<String, Type> map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> e = b.e(type);
        ParameterizedType parameterizedType2 = null;
        if (type instanceof ParameterizedType) {
            parameterizedType2 = (ParameterizedType) type;
        }
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<?>>[] typeParameters = e.getTypeParameters();
            for (int i = 0; i < actualTypeArguments.length; i++) {
                Type type2 = actualTypeArguments[i];
                TypeVariable<Class<?>> typeVariable = typeParameters[i];
                while (type2 instanceof TypeVariable) {
                    type2 = map.get(((TypeVariable) type2).getName());
                }
                map.put(typeVariable.getName(), type2);
            }
            if (a(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : e.getGenericInterfaces()) {
            if (a(type3, parameterizedType, (Map<String, Type>) new HashMap(map))) {
                return true;
            }
        }
        return a(e.getGenericSuperclass(), parameterizedType, (Map<String, Type>) new HashMap(map));
    }

    private static boolean a(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map<String, Type> map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            if (!a(actualTypeArguments[i], actualTypeArguments2[i], map)) {
                return false;
            }
        }
        return true;
    }

    private static AssertionError a(Type type, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder("Unexpected type. Expected one of: ");
        for (Class<?> cls : clsArr) {
            sb.append(cls.getName());
            sb.append(", ");
        }
        sb.append("but got: ");
        sb.append(type.getClass().getName());
        sb.append(", for type token: ");
        sb.append(type.toString());
        sb.append('.');
        return new AssertionError(sb.toString());
    }

    private static boolean a(Type type, Type type2, Map<String, Type> map) {
        return type2.equals(type) || ((type instanceof TypeVariable) && type2.equals(map.get(((TypeVariable) type).getName())));
    }

    public static a<?> a(Type type, Type... typeArr) {
        return new a<>(b.a((Type) null, type, typeArr));
    }
}
