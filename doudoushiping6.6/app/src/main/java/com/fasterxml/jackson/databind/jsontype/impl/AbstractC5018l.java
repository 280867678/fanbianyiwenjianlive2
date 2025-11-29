package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.l */
/* loaded from: classes4.dex */
public abstract class AbstractC5018l extends AbstractC5004e {

    /* renamed from: b */
    protected final AbstractC5002c f14858b;

    /* renamed from: c */
    protected final BeanProperty f14859c;

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: a */
    public abstract JsonTypeInfo.EnumC4733As mo52903a();

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: b */
    public String mo52897b() {
        return null;
    }

    /* renamed from: b */
    protected void m53217b(Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5018l(AbstractC5002c cVar, BeanProperty beanProperty) {
        this.f14858b = cVar;
        this.f14859c = beanProperty;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: c */
    public AbstractC5002c mo52892c() {
        return this.f14858b;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: a */
    public WritableTypeId mo52902a(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) throws IOException {
        m53220a(writableTypeId);
        return jsonGenerator.m54830a(writableTypeId);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: b */
    public WritableTypeId mo52896b(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) throws IOException {
        return jsonGenerator.m54819b(writableTypeId);
    }

    /* renamed from: a */
    protected void m53220a(WritableTypeId writableTypeId) {
        String str;
        if (writableTypeId.f14434c == null) {
            Object obj = writableTypeId.f14432a;
            Class<?> cls = writableTypeId.f14433b;
            if (cls == null) {
                str = m53219a(obj);
            } else {
                str = m53218a(obj, cls);
            }
            writableTypeId.f14434c = str;
        }
    }

    /* renamed from: a */
    protected String m53219a(Object obj) {
        String a = this.f14858b.mo53226a(obj);
        if (a == null) {
            m53217b(obj);
        }
        return a;
    }

    /* renamed from: a */
    protected String m53218a(Object obj, Class<?> cls) {
        String a = this.f14858b.mo53225a(obj, cls);
        if (a == null) {
            m53217b(obj);
        }
        return a;
    }
}
