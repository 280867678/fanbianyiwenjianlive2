package com.alibaba.fastjson.h;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: ParameterizedTypeImpl.java */
/* loaded from: classes.dex */
public class c implements ParameterizedType {
    private final Type[] o0;
    private final Type p0;
    private final Type q0;

    public c(Type[] typeArr, Type type, Type type2) {
        this.o0 = typeArr;
        this.p0 = type;
        this.q0 = type2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (!Arrays.equals(this.o0, cVar.o0)) {
            return false;
        }
        Type type = this.p0;
        if (type == null ? cVar.p0 != null : !type.equals(cVar.p0)) {
            return false;
        }
        Type type2 = this.q0;
        Type type3 = cVar.q0;
        return type2 != null ? type2.equals(type3) : type3 == null;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.o0;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.p0;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.q0;
    }

    public int hashCode() {
        Type[] typeArr = this.o0;
        int i = 0;
        int hashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.p0;
        int hashCode2 = (hashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.q0;
        if (type2 != null) {
            i = type2.hashCode();
        }
        return hashCode2 + i;
    }
}
