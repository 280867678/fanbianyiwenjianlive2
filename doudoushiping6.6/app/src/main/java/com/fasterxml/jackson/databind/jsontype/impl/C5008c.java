package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.c */
/* loaded from: classes4.dex */
public class C5008c extends AbstractC5018l {

    /* renamed from: a */
    protected final String f14841a;

    /* renamed from: g */
    protected final void m53247g(Object obj, JsonGenerator jsonGenerator) throws IOException {
    }

    public C5008c(AbstractC5002c cVar, BeanProperty beanProperty, String str) {
        super(cVar, beanProperty);
        this.f14841a = str;
    }

    /* renamed from: b */
    public C5008c mo52901a(BeanProperty beanProperty) {
        return this.f14859c == beanProperty ? this : new C5008c(this.f14858b, beanProperty, this.f14841a);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5018l, com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: b */
    public String mo52897b() {
        return this.f14841a;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5018l, com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: a */
    public JsonTypeInfo.EnumC4733As mo52903a() {
        return JsonTypeInfo.EnumC4733As.EXTERNAL_PROPERTY;
    }

    /* renamed from: h */
    protected final void m53245h(Object obj, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52593s();
    }

    /* renamed from: i */
    protected final void m53243i(Object obj, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52595q();
    }

    /* renamed from: g */
    protected final void m53246g(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        if (str != null) {
            jsonGenerator.mo54541a(this.f14841a, str);
        }
    }

    /* renamed from: h */
    protected final void m53244h(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        jsonGenerator.mo52592t();
        if (str != null) {
            jsonGenerator.mo54541a(this.f14841a, str);
        }
    }

    /* renamed from: i */
    protected final void m53242i(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        jsonGenerator.mo52594r();
        if (str != null) {
            jsonGenerator.mo54541a(this.f14841a, str);
        }
    }
}
