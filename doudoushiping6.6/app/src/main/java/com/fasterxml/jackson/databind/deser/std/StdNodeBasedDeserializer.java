package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.AbstractC4906k;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import java.io.IOException;

/* loaded from: classes4.dex */
public abstract class StdNodeBasedDeserializer<T> extends StdDeserializer<T> implements AbstractC4906k {
    private static final long serialVersionUID = 1;
    protected AbstractC4869d<Object> _treeDeserializer;

    public abstract T convert(AbstractC4920e eVar, DeserializationContext deserializationContext) throws IOException;

    protected StdNodeBasedDeserializer(JavaType javaType) {
        super(javaType);
    }

    protected StdNodeBasedDeserializer(Class<T> cls) {
        super((Class<?>) cls);
    }

    protected StdNodeBasedDeserializer(StdNodeBasedDeserializer<?> stdNodeBasedDeserializer) {
        super(stdNodeBasedDeserializer);
        this._treeDeserializer = stdNodeBasedDeserializer._treeDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4906k
    public void resolve(DeserializationContext deserializationContext) throws JsonMappingException {
        this._treeDeserializer = deserializationContext.findRootValueDeserializer(deserializationContext.constructType(AbstractC4920e.class));
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public T deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return convert((AbstractC4920e) this._treeDeserializer.deserialize(jsonParser, deserializationContext), deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException, JsonProcessingException {
        return convert((AbstractC4920e) this._treeDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar), deserializationContext);
    }
}
