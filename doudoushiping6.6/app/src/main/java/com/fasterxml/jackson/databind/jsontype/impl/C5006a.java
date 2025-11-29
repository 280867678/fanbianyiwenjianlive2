package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.a */
/* loaded from: classes4.dex */
public class C5006a extends AbstractC5018l {
    public C5006a(AbstractC5002c cVar, BeanProperty beanProperty) {
        super(cVar, beanProperty);
    }

    /* renamed from: b */
    public C5006a mo52901a(BeanProperty beanProperty) {
        return this.f14859c == beanProperty ? this : new C5006a(this.f14858b, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5018l, com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: a */
    public JsonTypeInfo.EnumC4733As mo52903a() {
        return JsonTypeInfo.EnumC4733As.WRAPPER_ARRAY;
    }
}
