package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.ser.impl.d */
/* loaded from: classes2.dex */
public final class C5071d extends AbstractC4926g<Object> implements AbstractC5052e {

    /* renamed from: a */
    protected final AbstractC5004e f14978a;

    /* renamed from: b */
    protected final AbstractC4926g<Object> f14979b;

    public C5071d(AbstractC5004e eVar, AbstractC4926g<?> gVar) {
        this.f14978a = eVar;
        this.f14979b = gVar;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        this.f14979b.serializeWithType(obj, jsonGenerator, lVar, this.f14978a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serializeWithType(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        this.f14979b.serializeWithType(obj, jsonGenerator, lVar, eVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public Class<Object> handledType() {
        return Object.class;
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<?> gVar = this.f14979b;
        if (gVar instanceof AbstractC5052e) {
            gVar = lVar.handleSecondaryContextualization(gVar, beanProperty);
        }
        return gVar == this.f14979b ? this : new C5071d(this.f14978a, gVar);
    }

    /* renamed from: a */
    public AbstractC4926g<Object> m52923a() {
        return this.f14979b;
    }

    /* renamed from: b */
    public AbstractC5004e m52922b() {
        return this.f14978a;
    }
}
