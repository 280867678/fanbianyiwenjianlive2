package com.alibaba.fastjson.p082a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: com.alibaba.fastjson.a.c */
/* loaded from: classes.dex */
public class ParameterizedTypeImpl implements ParameterizedType {

    /* renamed from: a */
    private final Type[] f9124a;

    /* renamed from: b */
    private final Type f9125b;

    /* renamed from: c */
    private final Type f9126c;

    public ParameterizedTypeImpl(Type[] typeArr, Type type, Type type2) {
        this.f9124a = typeArr;
        this.f9125b = type;
        this.f9126c = type2;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f9124a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f9125b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f9126c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ParameterizedTypeImpl cVar = (ParameterizedTypeImpl) obj;
        if (!Arrays.equals(this.f9124a, cVar.f9124a)) {
            return false;
        }
        Type type = this.f9125b;
        if (type == null ? cVar.f9125b != null : !type.equals(cVar.f9125b)) {
            return false;
        }
        Type type2 = this.f9126c;
        return type2 != null ? type2.equals(cVar.f9126c) : cVar.f9126c == null;
    }

    public int hashCode() {
        Type[] typeArr = this.f9124a;
        int i = 0;
        int hashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.f9125b;
        int hashCode2 = (hashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.f9126c;
        if (type2 != null) {
            i = type2.hashCode();
        }
        return hashCode2 + i;
    }
}
