package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.util.C5122t;
import java.io.IOException;

@AbstractC4850a
/* loaded from: classes3.dex */
public class TokenBufferDeserializer extends StdScalarDeserializer<C5122t> {
    private static final long serialVersionUID = 1;

    public TokenBufferDeserializer() {
        super(C5122t.class);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public C5122t deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return createBufferInstance(jsonParser).m52644a(jsonParser, deserializationContext);
    }

    protected C5122t createBufferInstance(JsonParser jsonParser) {
        return new C5122t(jsonParser);
    }
}
