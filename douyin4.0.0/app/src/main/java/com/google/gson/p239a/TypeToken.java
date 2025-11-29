package com.google.gson.p239a;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.C$Gson$Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.gson.a.a */
/* loaded from: classes2.dex */
public class TypeToken<T> {

    /* renamed from: a */
    final Class<? super T> f25284a;

    /* renamed from: b */
    final Type f25285b;

    /* renamed from: c */
    final int f25286c;

    /* JADX INFO: Access modifiers changed from: protected */
    public TypeToken() {
        this.f25285b = m16462a(getClass());
        this.f25284a = (Class<? super T>) C$Gson$Types.m16186e(this.f25285b);
        this.f25286c = this.f25285b.hashCode();
    }

    TypeToken(Type type) {
        this.f25285b = C$Gson$Types.m16187d((Type) C$Gson$Preconditions.m16315a(type));
        this.f25284a = (Class<? super T>) C$Gson$Types.m16186e(this.f25285b);
        this.f25286c = this.f25285b.hashCode();
    }

    /* renamed from: a */
    static Type m16462a(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return C$Gson$Types.m16187d(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    /* renamed from: a */
    public final Class<? super T> m16464a() {
        return this.f25284a;
    }

    /* renamed from: b */
    public final Type m16454b() {
        return this.f25285b;
    }

    @Deprecated
    /* renamed from: b */
    public boolean m16453b(Class<?> cls) {
        return m16460a((Type) cls);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m16460a(Type type) {
        if (type == null) {
            return false;
        }
        if (this.f25285b.equals(type)) {
            return true;
        }
        Type type2 = this.f25285b;
        if (type2 instanceof Class) {
            return this.f25284a.isAssignableFrom(C$Gson$Types.m16186e(type));
        }
        if (type2 instanceof ParameterizedType) {
            return m16458a(type, (ParameterizedType) type2, (Map<String, Type>) new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.f25284a.isAssignableFrom(C$Gson$Types.m16186e(type)) && m16459a(type, (GenericArrayType) this.f25285b);
        }
        throw m16456a(type2, (Class<?>[]) new Class[]{Class.class, ParameterizedType.class, GenericArrayType.class});
    }

    @Deprecated
    /* renamed from: a */
    public boolean m16463a(TypeToken<?> aVar) {
        return m16460a(aVar.m16454b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* renamed from: a */
    private static boolean m16459a(Type type, GenericArrayType genericArrayType) {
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
        return m16458a((Type) type, (ParameterizedType) genericComponentType, (Map<String, Type>) new HashMap());
    }

    /* renamed from: a */
    private static boolean m16458a(Type type, ParameterizedType parameterizedType, Map<String, Type> map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> e = C$Gson$Types.m16186e(type);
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
            if (m16461a(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : e.getGenericInterfaces()) {
            if (m16458a(type3, parameterizedType, (Map<String, Type>) new HashMap(map))) {
                return true;
            }
        }
        return m16458a(e.getGenericSuperclass(), parameterizedType, (Map<String, Type>) new HashMap(map));
    }

    /* renamed from: a */
    private static boolean m16461a(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map<String, Type> map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            if (!m16457a(actualTypeArguments[i], actualTypeArguments2[i], map)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static AssertionError m16456a(Type type, Class<?>... clsArr) {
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
    private static boolean m16457a(Type type, Type type2, Map<String, Type> map) {
        return type2.equals(type) || ((type instanceof TypeVariable) && type2.equals(map.get(((TypeVariable) type).getName())));
    }

    public final int hashCode() {
        return this.f25286c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TypeToken) && C$Gson$Types.m16195a(this.f25285b, ((TypeToken) obj).f25285b);
    }

    public final String toString() {
        return C$Gson$Types.m16185f(this.f25285b);
    }

    /* renamed from: b */
    public static TypeToken<?> m16452b(Type type) {
        return new TypeToken<>(type);
    }

    /* renamed from: c */
    public static <T> TypeToken<T> m16451c(Class<T> cls) {
        return new TypeToken<>(cls);
    }

    /* renamed from: a */
    public static TypeToken<?> m16455a(Type type, Type... typeArr) {
        return new TypeToken<>(C$Gson$Types.m16194a((Type) null, type, typeArr));
    }

    /* renamed from: c */
    public static TypeToken<?> m16450c(Type type) {
        return new TypeToken<>(C$Gson$Types.m16201a(type));
    }
}
