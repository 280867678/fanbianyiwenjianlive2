package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.e */
/* loaded from: classes4.dex */
public class C5010e extends AbstractC5018l {
    public C5010e(AbstractC5002c cVar, BeanProperty beanProperty) {
        super(cVar, beanProperty);
    }

    /* renamed from: b */
    public C5010e mo52901a(BeanProperty beanProperty) {
        return this.f14859c == beanProperty ? this : new C5010e(this.f14858b, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5018l, com.fasterxml.jackson.databind.jsontype.AbstractC5004e
    /* renamed from: a */
    public JsonTypeInfo.EnumC4733As mo52903a() {
        return JsonTypeInfo.EnumC4733As.WRAPPER_OBJECT;
    }

    /* renamed from: a */
    protected String m53238a(String str) {
        return C5105g.m52792a(str);
    }

    /* renamed from: a */
    protected final void m53239a(JsonGenerator jsonGenerator, String str) throws IOException {
        if (str != null) {
            jsonGenerator.mo52600f((Object) str);
        }
    }
}
