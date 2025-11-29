package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.b */
/* loaded from: classes4.dex */
public class C5007b extends C5009d {
    public C5007b(AbstractC5002c cVar, BeanProperty beanProperty, String str) {
        super(cVar, beanProperty, str);
    }

    /* renamed from: c */
    public C5007b mo53240d(BeanProperty beanProperty) {
        return this.f14859c == beanProperty ? this : new C5007b(this.f14858b, beanProperty, this.f14842a);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.C5009d, com.fasterxml.jackson.databind.jsontype.impl.C5006a, com.fasterxml.jackson.databind.jsontype.impl.AbstractC5018l, com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: a */
    public JsonTypeInfo.EnumC4733As mo52903a() {
        return JsonTypeInfo.EnumC4733As.EXISTING_PROPERTY;
    }
}
