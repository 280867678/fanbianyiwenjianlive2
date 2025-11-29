package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

@AbstractC4850a
/* loaded from: classes3.dex */
public class SerializableSerializer extends StdSerializer<AbstractC4924f> {
    public static final SerializableSerializer instance = new SerializableSerializer();

    protected SerializableSerializer() {
        super(AbstractC4924f.class);
    }

    public boolean isEmpty(AbstractC5020l lVar, AbstractC4924f fVar) {
        if (fVar instanceof AbstractC4924f.AbstractC4925a) {
            return ((AbstractC4924f.AbstractC4925a) fVar).mo53102a(lVar);
        }
        return false;
    }

    public void serialize(AbstractC4924f fVar, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        fVar.serialize(jsonGenerator, lVar);
    }

    public final void serializeWithType(AbstractC4924f fVar, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        fVar.serializeWithType(jsonGenerator, lVar, eVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        fVar.mo53267h(javaType);
    }
}
