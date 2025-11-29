package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import java.io.IOException;

@AbstractC4850a
/* loaded from: classes3.dex */
public class StringDeserializer extends StdScalarDeserializer<String> {
    public static final StringDeserializer instance = new StringDeserializer();
    private static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object getEmptyValue(DeserializationContext deserializationContext) throws JsonMappingException {
        return "";
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return true;
    }

    public StringDeserializer() {
        super(String.class);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public String deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String ac;
        if (jsonParser.mo53965a(JsonToken.VALUE_STRING)) {
            return jsonParser.mo52584G();
        }
        JsonToken w = jsonParser.mo53940w();
        if (w == JsonToken.START_ARRAY) {
            return _deserializeFromArray(jsonParser, deserializationContext);
        }
        if (w != JsonToken.VALUE_EMBEDDED_OBJECT) {
            return (!w.isScalarValue() || (ac = jsonParser.mo53959ac()) == null) ? (String) deserializationContext.handleUnexpectedToken(this._valueClass, jsonParser) : ac;
        }
        Object W = jsonParser.mo52571W();
        if (W == null) {
            return null;
        }
        if (W instanceof byte[]) {
            return deserializationContext.getBase64Variant().encode((byte[]) W, false);
        }
        return W.toString();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public String deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return deserialize(jsonParser, deserializationContext);
    }
}
