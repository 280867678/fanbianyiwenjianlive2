package com.fasterxml.jackson.databind.ser.std;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;
import java.lang.reflect.Type;

@AbstractC4850a
/* loaded from: classes3.dex */
public class NullSerializer extends StdSerializer<Object> {
    public static final NullSerializer instance = new NullSerializer();

    private NullSerializer() {
        super(Object.class);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
    public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52591u();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serializeWithType(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        jsonGenerator.mo52591u();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) throws JsonMappingException {
        return createSchemaNode(Constants.f8361n);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        fVar.mo53268g(javaType);
    }
}
