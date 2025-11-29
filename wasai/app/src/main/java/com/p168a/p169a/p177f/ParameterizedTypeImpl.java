package com.p168a.p169a.p177f;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: com.a.a.f.g */
/* loaded from: classes.dex */
public class ParameterizedTypeImpl implements ParameterizedType {

    /* renamed from: a */
    private final Type[] f7854a;

    /* renamed from: b */
    private final Type f7855b;

    /* renamed from: c */
    private final Type f7856c;

    public ParameterizedTypeImpl(Type[] typeArr, Type type, Type type2) {
        this.f7854a = typeArr;
        this.f7855b = type;
        this.f7856c = type2;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f7854a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f7855b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f7856c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ParameterizedTypeImpl gVar = (ParameterizedTypeImpl) obj;
        if (!Arrays.equals(this.f7854a, gVar.f7854a)) {
            return false;
        }
        Type type = this.f7855b;
        if (type == null ? gVar.f7855b != null : !type.equals(gVar.f7855b)) {
            return false;
        }
        Type type2 = this.f7856c;
        return type2 != null ? type2.equals(gVar.f7856c) : gVar.f7856c == null;
    }

    public int hashCode() {
        Type[] typeArr = this.f7854a;
        int i = 0;
        int hashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.f7855b;
        int hashCode2 = (hashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.f7856c;
        if (type2 != null) {
            i = type2.hashCode();
        }
        return hashCode2 + i;
    }
}
