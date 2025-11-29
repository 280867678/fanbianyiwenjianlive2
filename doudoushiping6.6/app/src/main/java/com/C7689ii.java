package com;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* compiled from: ۢۢۖۢۖۢۖۖۖۖۖۢۢۖۖۖۢۢۢۢۖۢۢۢۢۖۖۢۖۢ */
/* renamed from: com.ii */
/* loaded from: classes6.dex */
public final class C7689ii implements GenericArrayType, Serializable {
    public static final long serialVersionUID = 0;
    public final Type componentType;

    public C7689ii(Type type) {
        this.componentType = C7692il.m44077a(type);
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && C7692il.m44073a(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.componentType;
    }

    public int hashCode() {
        return this.componentType.hashCode();
    }

    public String toString() {
        return C7692il.m44069d(this.componentType) + "[]";
    }
}
