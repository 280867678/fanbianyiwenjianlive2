package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4878d;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

@AbstractC4850a
/* loaded from: classes3.dex */
public class MapEntryDeserializer extends ContainerDeserializerBase<Map.Entry<Object, Object>> implements AbstractC4877c {
    private static final long serialVersionUID = 1;
    protected final AbstractC4928h _keyDeserializer;
    protected final AbstractC4869d<Object> _valueDeserializer;
    protected final AbstractC5000b _valueTypeDeserializer;

    public MapEntryDeserializer(JavaType javaType, AbstractC4928h hVar, AbstractC4869d<Object> dVar, AbstractC5000b bVar) {
        super(javaType);
        if (javaType.containedTypeCount() == 2) {
            this._keyDeserializer = hVar;
            this._valueDeserializer = dVar;
            this._valueTypeDeserializer = bVar;
            return;
        }
        throw new IllegalArgumentException("Missing generic type information for " + javaType);
    }

    protected MapEntryDeserializer(MapEntryDeserializer mapEntryDeserializer) {
        super(mapEntryDeserializer);
        this._keyDeserializer = mapEntryDeserializer._keyDeserializer;
        this._valueDeserializer = mapEntryDeserializer._valueDeserializer;
        this._valueTypeDeserializer = mapEntryDeserializer._valueTypeDeserializer;
    }

    protected MapEntryDeserializer(MapEntryDeserializer mapEntryDeserializer, AbstractC4928h hVar, AbstractC4869d<Object> dVar, AbstractC5000b bVar) {
        super(mapEntryDeserializer);
        this._keyDeserializer = hVar;
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
    }

    protected MapEntryDeserializer withResolved(AbstractC4928h hVar, AbstractC5000b bVar, AbstractC4869d<?> dVar) {
        return (this._keyDeserializer == hVar && this._valueDeserializer == dVar && this._valueTypeDeserializer == bVar) ? this : new MapEntryDeserializer(this, hVar, dVar, bVar);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AbstractC4928h hVar = this._keyDeserializer;
        if (hVar == null) {
            hVar = deserializationContext.findKeyDeserializer(this._containerType.containedType(0), beanProperty);
        } else if (hVar instanceof AbstractC4878d) {
            hVar = ((AbstractC4878d) hVar).m53739a(deserializationContext, beanProperty);
        }
        AbstractC4869d<?> findConvertingContentDeserializer = findConvertingContentDeserializer(deserializationContext, beanProperty, this._valueDeserializer);
        JavaType containedType = this._containerType.containedType(1);
        if (findConvertingContentDeserializer == null) {
            dVar = deserializationContext.findContextualValueDeserializer(containedType, beanProperty);
        } else {
            dVar = deserializationContext.handleSecondaryContextualization(findConvertingContentDeserializer, beanProperty, containedType);
        }
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (bVar != null) {
            bVar = bVar.forProperty(beanProperty);
        }
        return withResolved(hVar, bVar, dVar);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public JavaType getContentType() {
        return this._containerType.containedType(1);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public AbstractC4869d<Object> getContentDeserializer() {
        return this._valueDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Map.Entry<Object, Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        JsonToken w = jsonParser.mo53940w();
        if (w != JsonToken.START_OBJECT && w != JsonToken.FIELD_NAME && w != JsonToken.END_OBJECT) {
            return _deserializeFromEmpty(jsonParser, deserializationContext);
        }
        if (w == JsonToken.START_OBJECT) {
            w = jsonParser.mo52548n();
        }
        if (w == JsonToken.FIELD_NAME) {
            AbstractC4928h hVar = this._keyDeserializer;
            AbstractC4869d<Object> dVar = this._valueDeserializer;
            AbstractC5000b bVar = this._valueTypeDeserializer;
            String E = jsonParser.mo52585E();
            Object deserializeKey = hVar.deserializeKey(E, deserializationContext);
            try {
                if (jsonParser.mo52548n() == JsonToken.VALUE_NULL) {
                    obj = dVar.getNullValue(deserializationContext);
                } else if (bVar == null) {
                    obj = dVar.deserialize(jsonParser, deserializationContext);
                } else {
                    obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                }
            } catch (Exception e) {
                wrapAndThrow(e, Map.Entry.class, E);
                obj = null;
            }
            JsonToken n = jsonParser.mo52548n();
            if (n == JsonToken.END_OBJECT) {
                return new AbstractMap.SimpleEntry(deserializeKey, obj);
            }
            if (n == JsonToken.FIELD_NAME) {
                deserializationContext.reportInputMismatch(this, "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: '%s')", jsonParser.mo52585E());
            } else {
                deserializationContext.reportInputMismatch(this, "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: " + n, new Object[0]);
            }
            return null;
        } else if (w == JsonToken.END_OBJECT) {
            return (Map.Entry) deserializationContext.reportInputMismatch(this, "Cannot deserialize a Map.Entry out of empty JSON Object", new Object[0]);
        } else {
            return (Map.Entry) deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
        }
    }

    public Map.Entry<Object, Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Map.Entry<Object, Object> entry) throws IOException {
        throw new IllegalStateException("Cannot update Map.Entry values");
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromObject(jsonParser, deserializationContext);
    }
}
