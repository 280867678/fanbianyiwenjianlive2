package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

@Beta
/* loaded from: classes2.dex */
public abstract class TypeParameter<T> extends TypeCapture<T> {

    /* renamed from: a */
    public final TypeVariable<?> f26338a;

    public TypeParameter() {
        Type b = m17051b();
        Preconditions.m19026a(b instanceof TypeVariable, "%s should be a type variable.", b);
        this.f26338a = (TypeVariable) b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TypeParameter) {
            return this.f26338a.equals(((TypeParameter) obj).f26338a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26338a.hashCode();
    }

    public String toString() {
        return this.f26338a.toString();
    }
}
