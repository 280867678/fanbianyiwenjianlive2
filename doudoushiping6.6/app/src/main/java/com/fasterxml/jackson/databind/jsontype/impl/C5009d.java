package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.d */
/* loaded from: classes4.dex */
public class C5009d extends C5006a {

    /* renamed from: a */
    protected final String f14842a;

    public C5009d(AbstractC5002c cVar, BeanProperty beanProperty, String str) {
        super(cVar, beanProperty);
        this.f14842a = str;
    }

    /* renamed from: d */
    public C5009d mo53241b(BeanProperty beanProperty) {
        return this.f14859c == beanProperty ? this : new C5009d(this.f14858b, beanProperty, this.f14842a);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5018l, com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: b */
    public String mo52897b() {
        return this.f14842a;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.C5006a, com.fasterxml.jackson.databind.jsontype.impl.AbstractC5018l, com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: a */
    public JsonTypeInfo.EnumC4733As mo52903a() {
        return JsonTypeInfo.EnumC4733As.PROPERTY;
    }
}
