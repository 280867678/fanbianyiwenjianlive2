package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.node.m */
/* loaded from: classes3.dex */
public final class C5033m extends AbstractC5046v {

    /* renamed from: a */
    private static final C5033m f14899a = new C5033m();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return "";
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: f */
    public boolean mo53120f() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: g */
    public String mo53030g(String str) {
        return str;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: k */
    public <T extends AbstractC4920e> T mo53006k() {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.AbstractC4920e
    public String toString() {
        return "";
    }

    protected C5033m() {
    }

    /* renamed from: V */
    public static C5033m m53121V() {
        return f14899a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.MISSING;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.NOT_AVAILABLE;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonProcessingException {
        jsonGenerator.mo52591u();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException, JsonProcessingException {
        jsonGenerator.mo52591u();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return JsonNodeType.MISSING.ordinal();
    }
}
