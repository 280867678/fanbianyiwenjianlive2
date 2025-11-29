package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;

/* renamed from: com.fasterxml.jackson.databind.util.s */
/* loaded from: classes4.dex */
public abstract class AbstractC5121s<IN, OUT> implements AbstractC5109i<IN, OUT> {
    @Override // com.fasterxml.jackson.databind.util.AbstractC5109i
    /* renamed from: a */
    public abstract OUT mo52661a(IN in);

    @Override // com.fasterxml.jackson.databind.util.AbstractC5109i
    /* renamed from: a */
    public JavaType mo52662a(TypeFactory typeFactory) {
        return m52659c(typeFactory).containedType(0);
    }

    @Override // com.fasterxml.jackson.databind.util.AbstractC5109i
    /* renamed from: b */
    public JavaType mo52660b(TypeFactory typeFactory) {
        return m52659c(typeFactory).containedType(1);
    }

    /* renamed from: c */
    protected JavaType m52659c(TypeFactory typeFactory) {
        JavaType findSuperType = typeFactory.constructType(getClass()).findSuperType(AbstractC5109i.class);
        if (findSuperType != null && findSuperType.containedTypeCount() >= 2) {
            return findSuperType;
        }
        throw new IllegalStateException("Cannot find OUT type parameter for Converter of type " + getClass().getName());
    }
}
