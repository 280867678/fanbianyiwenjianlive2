package com.google.gson.p219a;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.C$Gson$Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.gson.a.a */
/* loaded from: classes.dex */
public class TypeToken<T> {

    /* renamed from: a */
    final Class<? super T> f23258a;

    /* renamed from: b */
    final Type f23259b;

    /* renamed from: c */
    final int f23260c;

    /* JADX INFO: Access modifiers changed from: protected */
    public TypeToken() {
        this.f23259b = m13877a(getClass());
        this.f23258a = (Class<? super T>) C$Gson$Types.m13601e(this.f23259b);
        this.f23260c = this.f23259b.hashCode();
    }

    TypeToken(Type type) {
        this.f23259b = C$Gson$Types.m13602d((Type) C$Gson$Preconditions.m13730a(type));
        this.f23258a = (Class<? super T>) C$Gson$Types.m13601e(this.f23259b);
        this.f23260c = this.f23259b.hashCode();
    }

    /* renamed from: a */
    static Type m13877a(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return C$Gson$Types.m13602d(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    /* renamed from: a */
    public final Class<? super T> m13879a() {
        return this.f23258a;
    }

    /* renamed from: b */
    public final Type m13869b() {
        return this.f23259b;
    }

    @Deprecated
    /* renamed from: b */
    public boolean m13868b(Class<?> cls) {
        return m13875a((Type) cls);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m13875a(Type type) {
        if (type == null) {
            return false;
        }
        if (this.f23259b.equals(type)) {
            return true;
        }
        Type type2 = this.f23259b;
        if (type2 instanceof Class) {
            return this.f23258a.isAssignableFrom(C$Gson$Types.m13601e(type));
        }
        if (type2 instanceof ParameterizedType) {
            return m13873a(type, (ParameterizedType) type2, (Map<String, Type>) new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.f23258a.isAssignableFrom(C$Gson$Types.m13601e(type)) && m13874a(type, (GenericArrayType) this.f23259b);
        }
        throw m13871a(type2, (Class<?>[]) new Class[]{Class.class, ParameterizedType.class, GenericArrayType.class});
    }

    @Deprecated
    /* renamed from: a */
    public boolean m13878a(TypeToken<?> aVar) {
        return m13875a(aVar.m13869b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* renamed from: a */
    private static boolean m13874a(Type type, GenericArrayType genericArrayType) {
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
        return m13873a((Type) type, (ParameterizedType) genericComponentType, (Map<String, Type>) new HashMap());
    }

    /* renamed from: a */
    private static boolean m13873a(Type type, ParameterizedType parameterizedType, Map<String, Type> map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> e = C$Gson$Types.m13601e(type);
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
            if (m13876a(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : e.getGenericInterfaces()) {
            if (m13873a(type3, parameterizedType, (Map<String, Type>) new HashMap(map))) {
                return true;
            }
        }
        return m13873a(e.getGenericSuperclass(), parameterizedType, (Map<String, Type>) new HashMap(map));
    }

    /* renamed from: a */
    private static boolean m13876a(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map<String, Type> map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            if (!m13872a(actualTypeArguments[i], actualTypeArguments2[i], map)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static AssertionError m13871a(Type type, Class<?>... clsArr) {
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

    /* renamed from: a */
    private static boolean m13872a(Type type, Type type2, Map<String, Type> map) {
        return type2.equals(type) || ((type instanceof TypeVariable) && type2.equals(map.get(((TypeVariable) type).getName())));
    }

    public final int hashCode() {
        return this.f23260c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TypeToken) && C$Gson$Types.m13610a(this.f23259b, ((TypeToken) obj).f23259b);
    }

    public final String toString() {
        return C$Gson$Types.m13600f(this.f23259b);
    }

    /* renamed from: b */
    public static TypeToken<?> m13867b(Type type) {
        return new TypeToken<>(type);
    }

    /* renamed from: c */
    public static <T> TypeToken<T> m13866c(Class<T> cls) {
        return new TypeToken<>(cls);
    }

    /* renamed from: a */
    public static TypeToken<?> m13870a(Type type, Type... typeArr) {
        return new TypeToken<>(C$Gson$Types.m13609a((Type) null, type, typeArr));
    }

    /* renamed from: c */
    public static TypeToken<?> m13865c(Type type) {
        return new TypeToken<>(C$Gson$Types.m13616a(type));
    }
}
