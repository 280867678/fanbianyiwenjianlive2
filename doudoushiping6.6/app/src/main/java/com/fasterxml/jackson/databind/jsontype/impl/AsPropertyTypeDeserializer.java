package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.C4836g;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.util.C5122t;
import java.io.IOException;

/* loaded from: classes4.dex */
public class AsPropertyTypeDeserializer extends AsArrayTypeDeserializer {
    private static final long serialVersionUID = 1;
    protected final JsonTypeInfo.EnumC4733As _inclusion;

    public AsPropertyTypeDeserializer(JavaType javaType, AbstractC5002c cVar, String str, boolean z, JavaType javaType2) {
        this(javaType, cVar, str, z, javaType2, JsonTypeInfo.EnumC4733As.PROPERTY);
    }

    public AsPropertyTypeDeserializer(JavaType javaType, AbstractC5002c cVar, String str, boolean z, JavaType javaType2, JsonTypeInfo.EnumC4733As as) {
        super(javaType, cVar, str, z, javaType2);
        this._inclusion = as;
    }

    public AsPropertyTypeDeserializer(AsPropertyTypeDeserializer asPropertyTypeDeserializer, BeanProperty beanProperty) {
        super(asPropertyTypeDeserializer, beanProperty);
        this._inclusion = asPropertyTypeDeserializer._inclusion;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase, com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public AbstractC5000b forProperty(BeanProperty beanProperty) {
        return beanProperty == this._property ? this : new AsPropertyTypeDeserializer(this, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase, com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public JsonTypeInfo.EnumC4733As getTypeInclusion() {
        return this._inclusion;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public Object deserializeTypedFromObject(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object ag;
        if (jsonParser.mo52563ae() && (ag = jsonParser.mo52561ag()) != null) {
            return _deserializeWithNativeTypeId(jsonParser, deserializationContext, ag);
        }
        JsonToken w = jsonParser.mo53940w();
        C5122t tVar = null;
        if (w == JsonToken.START_OBJECT) {
            w = jsonParser.mo52548n();
        } else if (w != JsonToken.FIELD_NAME) {
            return _deserializeTypedUsingDefaultImpl(jsonParser, deserializationContext, null);
        }
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            if (E.equals(this._typePropertyName)) {
                return _deserializeTypedForId(jsonParser, deserializationContext, tVar);
            }
            if (tVar == null) {
                tVar = new C5122t(jsonParser, deserializationContext);
            }
            tVar.mo52637a(E);
            tVar.mo52625b(jsonParser);
            w = jsonParser.mo52548n();
        }
        return _deserializeTypedUsingDefaultImpl(jsonParser, deserializationContext, tVar);
    }

    protected Object _deserializeTypedForId(JsonParser jsonParser, DeserializationContext deserializationContext, C5122t tVar) throws IOException {
        String G = jsonParser.mo52584G();
        AbstractC4869d<Object> _findDeserializer = _findDeserializer(deserializationContext, G);
        if (this._typeIdVisible) {
            if (tVar == null) {
                tVar = new C5122t(jsonParser, deserializationContext);
            }
            tVar.mo52637a(jsonParser.mo52585E());
            tVar.mo52619b(G);
        }
        if (tVar != null) {
            jsonParser.mo53976C();
            jsonParser = C4836g.m53934a(false, tVar.m52607d(jsonParser), jsonParser);
        }
        jsonParser.mo52548n();
        return _findDeserializer.deserialize(jsonParser, deserializationContext);
    }

    protected Object _deserializeTypedUsingDefaultImpl(JsonParser jsonParser, DeserializationContext deserializationContext, C5122t tVar) throws IOException {
        AbstractC4869d<Object> _findDefaultImplDeserializer = _findDefaultImplDeserializer(deserializationContext);
        if (_findDefaultImplDeserializer == null) {
            Object deserializeIfNatural = AbstractC5000b.deserializeIfNatural(jsonParser, deserializationContext, this._baseType);
            if (deserializeIfNatural != null) {
                return deserializeIfNatural;
            }
            if (jsonParser.mo53937z()) {
                return super.deserializeTypedFromAny(jsonParser, deserializationContext);
            }
            if (jsonParser.mo53965a(JsonToken.VALUE_STRING) && deserializationContext.isEnabled(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && jsonParser.mo52584G().trim().isEmpty()) {
                return null;
            }
            String format = String.format("missing type id property '%s'", this._typePropertyName);
            if (this._property != null) {
                format = String.format("%s (for POJO property '%s')", format, this._property.getName());
            }
            JavaType _handleMissingTypeId = _handleMissingTypeId(deserializationContext, format);
            if (_handleMissingTypeId == null) {
                return null;
            }
            _findDefaultImplDeserializer = deserializationContext.findContextualValueDeserializer(_handleMissingTypeId, this._property);
        }
        if (tVar != null) {
            tVar.mo52592t();
            jsonParser = tVar.m52607d(jsonParser);
            jsonParser.mo52548n();
        }
        return _findDefaultImplDeserializer.deserialize(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public Object deserializeTypedFromAny(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.mo53940w() == JsonToken.START_ARRAY) {
            return super.deserializeTypedFromArray(jsonParser, deserializationContext);
        }
        return deserializeTypedFromObject(jsonParser, deserializationContext);
    }
}
