package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.C4836g;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.util.C5122t;
import java.io.IOException;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class AsArrayTypeDeserializer extends TypeDeserializerBase implements Serializable {
    private static final long serialVersionUID = 1;

    protected boolean _usesExternalId() {
        return false;
    }

    public AsArrayTypeDeserializer(JavaType javaType, AbstractC5002c cVar, String str, boolean z, JavaType javaType2) {
        super(javaType, cVar, str, z, javaType2);
    }

    public AsArrayTypeDeserializer(AsArrayTypeDeserializer asArrayTypeDeserializer, BeanProperty beanProperty) {
        super(asArrayTypeDeserializer, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase, com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public AbstractC5000b forProperty(BeanProperty beanProperty) {
        return beanProperty == this._property ? this : new AsArrayTypeDeserializer(this, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase, com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public JsonTypeInfo.EnumC4733As getTypeInclusion() {
        return JsonTypeInfo.EnumC4733As.WRAPPER_ARRAY;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public Object deserializeTypedFromArray(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public Object deserializeTypedFromObject(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public Object deserializeTypedFromScalar(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public Object deserializeTypedFromAny(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    protected Object _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object ag;
        if (jsonParser.mo52563ae() && (ag = jsonParser.mo52561ag()) != null) {
            return _deserializeWithNativeTypeId(jsonParser, deserializationContext, ag);
        }
        boolean z = jsonParser.mo53937z();
        String _locateTypeId = _locateTypeId(jsonParser, deserializationContext);
        AbstractC4869d<Object> _findDeserializer = _findDeserializer(deserializationContext, _locateTypeId);
        if (this._typeIdVisible && !_usesExternalId() && jsonParser.mo53940w() == JsonToken.START_OBJECT) {
            C5122t tVar = new C5122t((AbstractC4811g) null, false);
            tVar.mo52593s();
            tVar.mo52637a(this._typePropertyName);
            tVar.mo52619b(_locateTypeId);
            jsonParser.mo53976C();
            jsonParser = C4836g.m53934a(false, tVar.m52607d(jsonParser), jsonParser);
            jsonParser.mo52548n();
        }
        Object deserialize = _findDeserializer.deserialize(jsonParser, deserializationContext);
        if (z && jsonParser.mo52548n() != JsonToken.END_ARRAY) {
            deserializationContext.reportWrongTokenException(baseType(), JsonToken.END_ARRAY, "expected closing END_ARRAY after type information and deserialized value", new Object[0]);
        }
        return deserialize;
    }

    protected String _locateTypeId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (!jsonParser.mo53937z()) {
            if (this._defaultImpl != null) {
                return this._idResolver.mo53231a();
            }
            JavaType baseType = baseType();
            JsonToken jsonToken = JsonToken.START_ARRAY;
            deserializationContext.reportWrongTokenException(baseType, jsonToken, "need JSON Array to contain As.WRAPPER_ARRAY type information for class " + baseTypeName(), new Object[0]);
            return null;
        } else if (jsonParser.mo52548n() == JsonToken.VALUE_STRING) {
            String G = jsonParser.mo52584G();
            jsonParser.mo52548n();
            return G;
        } else if (this._defaultImpl != null) {
            return this._idResolver.mo53231a();
        } else {
            deserializationContext.reportWrongTokenException(baseType(), JsonToken.VALUE_STRING, "need JSON String that contains type id (for subtype of %s)", baseTypeName());
            return null;
        }
    }
}
