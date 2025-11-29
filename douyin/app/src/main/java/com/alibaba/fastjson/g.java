package com.alibaba.fastjson;

import com.alibaba.fastjson.h.c;
import com.alibaba.fastjson.h.d;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: TypeReference.java */
/* loaded from: classes.dex */
public class g<T> {

    /* renamed from: b  reason: collision with root package name */
    static ConcurrentMap<Type, Type> f2928b = new ConcurrentHashMap(16, 0.75f, 1);

    /* renamed from: a  reason: collision with root package name */
    protected final Type f2929a;

    protected g() {
        Type type = ((ParameterizedType) g.class.getGenericSuperclass()).getActualTypeArguments()[0];
        if (type instanceof Class) {
            this.f2929a = type;
            return;
        }
        Type type2 = f2928b.get(type);
        if (type2 == null) {
            f2928b.putIfAbsent(type, type);
            type2 = f2928b.get(type);
        }
        this.f2929a = type2;
    }

    private Type a(ParameterizedType parameterizedType, Type[] typeArr, int i) {
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            if ((actualTypeArguments[i2] instanceof TypeVariable) && i < typeArr.length) {
                i++;
                actualTypeArguments[i2] = typeArr[i];
            }
            if (actualTypeArguments[i2] instanceof GenericArrayType) {
                actualTypeArguments[i2] = d.a((GenericArrayType) actualTypeArguments[i2]);
            }
            if (actualTypeArguments[i2] instanceof ParameterizedType) {
                return a((ParameterizedType) actualTypeArguments[i2], typeArr, i);
            }
        }
        return new c(actualTypeArguments, g.class, rawType);
    }

    protected g(Type... typeArr) {
        ParameterizedType parameterizedType = (ParameterizedType) ((ParameterizedType) g.class.getGenericSuperclass()).getActualTypeArguments()[0];
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int i = 0;
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            if ((actualTypeArguments[i2] instanceof TypeVariable) && i < typeArr.length) {
                i++;
                actualTypeArguments[i2] = typeArr[i];
            }
            if (actualTypeArguments[i2] instanceof GenericArrayType) {
                actualTypeArguments[i2] = d.a((GenericArrayType) actualTypeArguments[i2]);
            }
            if (actualTypeArguments[i2] instanceof ParameterizedType) {
                actualTypeArguments[i2] = a((ParameterizedType) actualTypeArguments[i2], typeArr, i);
            }
        }
        c cVar = new c(actualTypeArguments, g.class, rawType);
        Type type = f2928b.get(cVar);
        if (type == null) {
            f2928b.putIfAbsent(cVar, cVar);
            type = f2928b.get(cVar);
        }
        this.f2929a = type;
    }

    public Type a() {
        return this.f2929a;
    }
}
