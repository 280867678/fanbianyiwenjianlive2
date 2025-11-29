package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class TypeVisitor {

    /* renamed from: a */
    public final Set<Type> f26366a = Sets.m17739b();

    /* renamed from: a */
    public void mo16965a(Class<?> cls) {
    }

    /* renamed from: a */
    public void mo16964a(GenericArrayType genericArrayType) {
    }

    /* renamed from: a */
    public void mo16988a(ParameterizedType parameterizedType) {
    }

    /* renamed from: a */
    public void mo16963a(TypeVariable<?> typeVariable) {
    }

    /* renamed from: a */
    public void mo16962a(WildcardType wildcardType) {
    }

    /* renamed from: a */
    public final void m16987a(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && this.f26366a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        mo16963a((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        mo16962a((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        mo16988a((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        mo16965a((Class) type);
                    } else if (type instanceof GenericArrayType) {
                        mo16964a((GenericArrayType) type);
                    } else {
                        throw new AssertionError("Unknown type: " + type);
                    }
                } catch (Throwable th) {
                    this.f26366a.remove(type);
                    throw th;
                }
            }
        }
    }
}
