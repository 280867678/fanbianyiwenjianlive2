package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.node.b */
/* loaded from: classes3.dex */
public abstract class AbstractC5022b extends AbstractC4920e implements AbstractC4924f {
    /* renamed from: a */
    public abstract JsonToken mo53024a();

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: b */
    public JsonParser.NumberType mo53042b() {
        return null;
    }

    public abstract int hashCode();

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public abstract void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonProcessingException;

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public abstract void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException, JsonProcessingException;

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: m */
    public final AbstractC4920e mo53153m(String str) {
        AbstractC4920e j = mo53007j(str);
        return j == null ? C5033m.m53121V() : j;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: j */
    public JsonParser mo53154j() {
        return new C5044u(this);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonParser mo53155a(AbstractC4811g gVar) {
        return new C5044u(this, gVar);
    }
}
