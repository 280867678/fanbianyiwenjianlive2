package com.alibaba.fastjson;

import com.alibaba.fastjson.p089a.ParameterizedTypeImpl;
import com.alibaba.fastjson.p089a.TypeUtils;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.alibaba.fastjson.g */
/* loaded from: classes.dex */
public class TypeReference<T> {

    /* renamed from: a */
    static ConcurrentMap<Type, Type> f10683a = new ConcurrentHashMap(16, 0.75f, 1);

    /* renamed from: b */
    protected final Type f10684b;

    protected TypeReference() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        if (type instanceof Class) {
            this.f10684b = type;
            return;
        }
        Type type2 = f10683a.get(type);
        if (type2 == null) {
            f10683a.putIfAbsent(type, type);
            type2 = f10683a.get(type);
        }
        this.f10684b = type2;
    }

    protected TypeReference(Type... typeArr) {
        Class<?> cls = getClass();
        ParameterizedType parameterizedType = (ParameterizedType) ((ParameterizedType) cls.getGenericSuperclass()).getActualTypeArguments()[0];
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int i = 0;
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            if ((actualTypeArguments[i2] instanceof TypeVariable) && i < typeArr.length) {
                i++;
                actualTypeArguments[i2] = typeArr[i];
            }
            if (actualTypeArguments[i2] instanceof GenericArrayType) {
                actualTypeArguments[i2] = TypeUtils.m33440a((GenericArrayType) actualTypeArguments[i2]);
            }
            if (actualTypeArguments[i2] instanceof ParameterizedType) {
                actualTypeArguments[i2] = m33379a((ParameterizedType) actualTypeArguments[i2], typeArr, i);
            }
        }
        ParameterizedTypeImpl cVar = new ParameterizedTypeImpl(actualTypeArguments, cls, rawType);
        Type type = f10683a.get(cVar);
        if (type == null) {
            f10683a.putIfAbsent(cVar, cVar);
            type = f10683a.get(cVar);
        }
        this.f10684b = type;
    }

    /* renamed from: a */
    private Type m33379a(ParameterizedType parameterizedType, Type[] typeArr, int i) {
        Class<?> cls = getClass();
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            if ((actualTypeArguments[i2] instanceof TypeVariable) && i < typeArr.length) {
                i++;
                actualTypeArguments[i2] = typeArr[i];
            }
            if (actualTypeArguments[i2] instanceof GenericArrayType) {
                actualTypeArguments[i2] = TypeUtils.m33440a((GenericArrayType) actualTypeArguments[i2]);
            }
            if (actualTypeArguments[i2] instanceof ParameterizedType) {
                return m33379a((ParameterizedType) actualTypeArguments[i2], typeArr, i);
            }
        }
        return new ParameterizedTypeImpl(actualTypeArguments, cls, rawType);
    }

    /* renamed from: a */
    public Type m33380a() {
        return this.f10684b;
    }
}
