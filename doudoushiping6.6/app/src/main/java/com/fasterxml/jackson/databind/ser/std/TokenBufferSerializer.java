package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.util.C5122t;
import java.io.IOException;
import java.lang.reflect.Type;

@AbstractC4850a
/* loaded from: classes3.dex */
public class TokenBufferSerializer extends StdSerializer<C5122t> {
    public TokenBufferSerializer() {
        super(C5122t.class);
    }

    public void serialize(C5122t tVar, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        tVar.m52646a(jsonGenerator);
    }

    public final void serializeWithType(C5122t tVar, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(tVar, JsonToken.VALUE_EMBEDDED_OBJECT));
        serialize(tVar, jsonGenerator, lVar);
        eVar.mo52896b(jsonGenerator, a);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
        return createSchemaNode("any", true);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        fVar.mo53267h(javaType);
    }
}
