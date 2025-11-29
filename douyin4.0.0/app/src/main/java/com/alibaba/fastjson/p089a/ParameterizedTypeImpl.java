package com.alibaba.fastjson.p089a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: com.alibaba.fastjson.a.c */
/* loaded from: classes.dex */
public class ParameterizedTypeImpl implements ParameterizedType {

    /* renamed from: a */
    private final Type[] f10654a;

    /* renamed from: b */
    private final Type f10655b;

    /* renamed from: c */
    private final Type f10656c;

    public ParameterizedTypeImpl(Type[] typeArr, Type type, Type type2) {
        this.f10654a = typeArr;
        this.f10655b = type;
        this.f10656c = type2;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f10654a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f10655b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f10656c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ParameterizedTypeImpl cVar = (ParameterizedTypeImpl) obj;
        if (!Arrays.equals(this.f10654a, cVar.f10654a)) {
            return false;
        }
        Type type = this.f10655b;
        if (type == null ? cVar.f10655b != null : !type.equals(cVar.f10655b)) {
            return false;
        }
        Type type2 = this.f10656c;
        return type2 != null ? type2.equals(cVar.f10656c) : cVar.f10656c == null;
    }

    public int hashCode() {
        Type[] typeArr = this.f10654a;
        int i = 0;
        int hashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.f10655b;
        int hashCode2 = (hashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.f10656c;
        if (type2 != null) {
            i = type2.hashCode();
        }
        return hashCode2 + i;
    }
}
