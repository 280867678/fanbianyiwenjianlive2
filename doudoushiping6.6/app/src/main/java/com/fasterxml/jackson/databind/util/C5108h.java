package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.util.h */
/* loaded from: classes3.dex */
public class C5108h extends AbstractC4908m {

    /* renamed from: a */
    protected final Object f15068a;

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4908m
    public boolean canCreateUsingDefault() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4908m
    public boolean canInstantiate() {
        return true;
    }

    public C5108h(Object obj) {
        this.f15068a = obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4908m
    public Class<?> getValueClass() {
        return this.f15068a.getClass();
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4908m
    public Object createUsingDefault(DeserializationContext deserializationContext) throws IOException {
        return this.f15068a;
    }
}
