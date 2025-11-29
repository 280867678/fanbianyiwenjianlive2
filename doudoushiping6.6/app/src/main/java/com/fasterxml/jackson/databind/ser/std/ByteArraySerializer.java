package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4977b;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.one.cucumber.p292ui.main.ChannelActivity;
import java.io.IOException;
import java.lang.reflect.Type;

@AbstractC4850a
/* loaded from: classes4.dex */
public class ByteArraySerializer extends StdSerializer<byte[]> {
    private static final long serialVersionUID = 1;

    public ByteArraySerializer() {
        super(byte[].class);
    }

    public boolean isEmpty(AbstractC5020l lVar, byte[] bArr) {
        return bArr.length == 0;
    }

    public void serialize(byte[] bArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52648a(lVar.getConfig().getBase64Variant(), bArr, 0, bArr.length);
    }

    public void serializeWithType(byte[] bArr, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(bArr, JsonToken.VALUE_EMBEDDED_OBJECT));
        jsonGenerator.mo52648a(lVar.getConfig().getBase64Variant(), bArr, 0, bArr.length);
        eVar.mo52896b(jsonGenerator, a);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
        return createSchemaNode("array", true).m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("byte"));
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        AbstractC4977b b = fVar.mo53273b(javaType);
        if (b != null) {
            b.mo53275a(JsonFormatTypes.INTEGER);
        }
    }
}
