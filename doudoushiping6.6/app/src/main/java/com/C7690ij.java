package com;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: ۢۢۖۢۢۢۢۖۖۢۖۖۢۢۖۢۖۢۢۖۖۖۖۢۢۢۢۖۖۢ */
/* renamed from: com.ij */
/* loaded from: classes6.dex */
public final class C7690ij implements ParameterizedType, Serializable {
    public static final long serialVersionUID = 0;
    public final Type ownerType;
    public final Type rawType;
    public final Type[] typeArguments;

    public C7690ij(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z = true;
            boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z2) {
                z = false;
            }
            C11458rl.m33498a(z);
        }
        this.ownerType = type == null ? null : C7692il.m44077a(type);
        this.rawType = C7692il.m44077a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.typeArguments = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            C11458rl.m33504a(this.typeArguments[i]);
            C7692il.m44072b(this.typeArguments[i]);
            Type[] typeArr3 = this.typeArguments;
            typeArr3[i] = C7692il.m44077a(typeArr3[i]);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && C7692il.m44073a(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return (Type[]) this.typeArguments.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        int hashCode = Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode();
        Type type = this.ownerType;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public String toString() {
        int length = this.typeArguments.length;
        if (length == 0) {
            return C7692il.m44069d(this.rawType);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(C7692il.m44069d(this.rawType));
        sb.append("<");
        sb.append(C7692il.m44069d(this.typeArguments[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(C7692il.m44069d(this.typeArguments[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
